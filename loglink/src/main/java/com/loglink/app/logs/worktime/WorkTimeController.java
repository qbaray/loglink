package com.loglink.app.logs.worktime;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.joda.time.DateTime;

import com.common.beans.TimeHHMMSS;
import com.common.service.UtilService;
import com.loglink.app.beans.WorkTimeBean;
import com.loglink.app.beans.WorkTimeDetailBean;
import com.loglink.app.logs.LogForm;
import com.loglink.enums.WorkTimeOption;
import com.loglink.repositories.LogRepository;
import com.loglink.repositories.WorkLogRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.jpa.WorkLog;

/**
 * Controller class for Work Time class functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class WorkTimeController {

	@Inject
	private WorkTimeDataTable workTimeDataTable;
	
	@Inject
	private WorkTimeForm workTimeForm;
	
	@Inject
	private WorkLogRepository workLogRepository;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private LogRepository logRepository;
	
	@Inject
	private AppSession appSession;
	
	@Inject
	private EditWorkTimeForm editWorkTimeForm;
	
	@Inject
	private RequestService requestService;
	
	/**
	 * Refresh data based on option selected
	 */
	public void refresh(){
		try{
			if(workTimeForm.getSelectedWorkTimeOption().equals(WorkTimeOption.ALL)){
				workTimeDataTable.setValues(processData(workLogRepository.findAllWithRunning(logForm.getSelectedLog())));
			}else{
				workTimeDataTable.setValues(processData(workLogRepository.findAllOpenWithRunning(logForm.getSelectedLog())));
			}
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Process the retrieved data to group by dates
	 * @param listWorkLog
	 * @return
	 * @throws ParseException 
	 */
	private List<WorkTimeBean> processData(List<WorkLog> listWorkLog) throws ParseException{
		workTimeForm.setTotalHours(0);
		workTimeForm.setTotalMinutes(0);
		workTimeForm.setTotalSeconds(0);
		
		List<WorkTimeBean> listData = new ArrayList<>();
		
		Date prevDate = null;
		
		for(WorkLog workLog: listWorkLog){
			
			DateTime startDate = new DateTime(workLog.getStartTime());
			
			if(prevDate==null || prevDate.compareTo(startDate.toLocalDate().toDate())!=0){
				prevDate = startDate.toLocalDate().toDate();	
				WorkTimeBean workTimeBean = new WorkTimeBean(startDate.toLocalDate().toDate(), 0L);
				listData.add(workTimeBean);
			}
			
			Date stopTime = workLog.getStopTime();
			
			if(stopTime==null){
				stopTime = appSession.getClientDateTime().toDate();
			}
			
			listData.get(listData.size()-1).setMilliseconds(listData.get(listData.size()-1).getMilliseconds() + (stopTime.getTime() - workLog.getStartTime().getTime()));			
			
			listData.get(listData.size()-1).getListDetail().add(new WorkTimeDetailBean(workLog.getId(), workLog.getStartTime(), 
																	workLog.getStopTime(),
																	stopTime.getTime() - workLog.getStartTime().getTime(), workLog.getWorkReason(),
																	workLog.isClosed()));
		}
		
		for(WorkTimeBean workTimeBean: listData){
			workTimeForm.setPartialHours(0);
			workTimeForm.setPartialMinutes(0);
			workTimeForm.setPartialSeconds(0);
			
			boolean hasOpenTime = false;
			UtilService utilService = new UtilService();
			for(WorkTimeDetailBean workTimeDetailBean: workTimeBean.getListDetail()){
				TimeHHMMSS timeHHMMSS = utilService.getHHMMSS(workTimeDetailBean.getMilliseconds());
				workTimeForm.setPartialHours(workTimeForm.getPartialHours() + timeHHMMSS.getHh());
				workTimeForm.setPartialMinutes(workTimeForm.getPartialMinutes() + timeHHMMSS.getMm());
				workTimeForm.setPartialSeconds(workTimeForm.getPartialSeconds() + timeHHMMSS.getSs());
				workTimeDetailBean.setTimeWorked(timeHHMMSS.getFormattedTime());
				if(!workTimeDetailBean.isClosed() && workTimeDetailBean.getToTime()!=null){
					hasOpenTime = true;
				}
			}
							
			workTimeBean.setHasOpenTime(hasOpenTime);
			
			workTimeBean.setTimeWorked(utilService.calculateTotalTime(workTimeForm.getPartialHours(), 
					workTimeForm.getPartialMinutes(), 
					workTimeForm.getPartialSeconds()));
			
			workTimeForm.setTotalHours(workTimeForm.getTotalHours() + workTimeForm.getPartialHours());
			workTimeForm.setTotalMinutes(workTimeForm.getTotalMinutes() + workTimeForm.getPartialMinutes());
			workTimeForm.setTotalSeconds(workTimeForm.getTotalSeconds() + workTimeForm.getPartialSeconds());			
		}		
		UtilService utilService = new UtilService();
		workTimeForm.setTotalHHMMTime(utilService.calculateTotalTime(workTimeForm.getTotalHours(), 
				workTimeForm.getTotalMinutes(), 
				workTimeForm.getTotalSeconds()));
		
		return listData;
	}	
		
	/**
	 * Close all work time for the passed in date
	 * @param date
	 */
	public void closeByDate(Date date){
		try{
			List<WorkLog> listWorkLog = workLogRepository.findAllOpenNotRunningForDate(logForm.getSelectedLog(), date);
			
			if(listWorkLog!=null){
				for(WorkLog workLog: listWorkLog){
					if(!workLog.isClosed()){
						workLog.setClosed(true);
						workLogRepository.update(workLog);
					}
				}								
				
				logRepository.update(logForm.getSelectedLog());
				
				refresh();
			}
			
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Close all open open time
	 */
	public void onCloseWorkTime(){
		List<WorkLog> listWorkLog = null;
		try{
			if(workTimeForm.getSelectedWorkTimeOption().equals(WorkTimeOption.ALL)){
				listWorkLog= workLogRepository.findAllNotRunning(logForm.getSelectedLog());
			}else{
				listWorkLog = workLogRepository.findAllOpenNotRunning(logForm.getSelectedLog());
			}
			
			if(listWorkLog!=null){
				for(WorkLog workLog: listWorkLog){
					if(!workLog.isClosed()){
						workLog.setClosed(true);
						workLogRepository.update(workLog);
					}
				}								
				
				logRepository.update(logForm.getSelectedLog());
				
				logForm.getSelectedLog().setOpenTimeHHMMSS(null);
				
				refresh();
			}
			
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Close specific time
	 * @param id
	 */
	public void onCloseById(String id){
		try{
			WorkLog workLog = workLogRepository.findById(id);
			workLog.setClosed(true);
			workLogRepository.update(workLog);			
			refresh();
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Invoked right before opening Edit Work Reason dialog
	 */
	public void onEditWorkReason(String id){
		editWorkTimeForm.setEditingWorkLogId(id);
		editWorkTimeForm.setSelectedReason(null);
		editWorkTimeForm.setDistinctReasons(workLogRepository.getDistinctWorkReasons(logForm.getSelectedLog()));		
	}
	
	/**
	 * Edit Work Log Reason
	 */
	public void editWorkLogReason(){
		try{
			if(editWorkTimeForm.getSelectedReason()==null || editWorkTimeForm.getSelectedReason().isEmpty()){
				throw new Exception("Reason is required");
			}
			WorkLog workLog = workLogRepository.findById(editWorkTimeForm.getEditingWorkLogId());
			workLog.setWorkReason(editWorkTimeForm.getSelectedReason());
			workLogRepository.update(workLog);
			refresh();
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}		
	}
}

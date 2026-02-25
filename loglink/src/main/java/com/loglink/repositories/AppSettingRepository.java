package com.loglink.repositories;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.loglinkJpa.model.enums.AppSettings;
import com.loglinkJpa.model.jpa.AppSetting;

/**
 * Repository for AppSetting JPA class
 * @author Ray
 *
 */
@Stateless
public class AppSettingRepository extends AbstractRepository<AppSetting, AppSettings>{

	/**
	 * Get all application settings
	 * @return
	 */
	public Map<AppSettings, String> findAll(){
		Map<AppSettings, String> mSettings = null;
		
		TypedQuery<AppSetting> query = entityManager.createNamedQuery(AppSetting.QUERY_FIND_ALL, AppSetting.class);
		
		List<AppSetting> listSettings = query.getResultList(); 
		
		mSettings = new HashMap<>();
		
		for(AppSetting appSetting: listSettings){
			mSettings.put(appSetting.getId(), appSetting.getValue());
		}
		
		return mSettings;
	}
}

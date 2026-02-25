package com.test.ws;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

//@RequestScoped
@Path("/logs")
public class LoglinkWS { //implements LogWSService{
	
	@GET
	@Path("/hello/{msg}")
	public String sayHello(@PathParam(value="msg") String msg) throws Exception{		
		return "Hello "+msg;
	}

	/*@Override
	@GET
	@Path("/{userId}/getall")
	public List<Log> getLogs(@PathParam("userId")String userId) {
		List<Log> logs = new ArrayList<>();	
		return logs;
	}

	@Override
	@POST
	@Path("/add")
	public String createLog(Log log, String userId) {
		return null;
	}*/	
}

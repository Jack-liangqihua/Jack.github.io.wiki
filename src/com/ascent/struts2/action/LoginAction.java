package com.ascent.struts2.action;

import javax.jws.soap.SOAPBinding.Use;

import com.ascent.po.Usr;

public class LoginAction extends BaseAction{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String username;
	private String password;
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
		}
			public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
		this.username = username;
		}
		
		  
		
		
		public String execute(){
			/**  没有spring时代码
			if(getUsername().equals("liang")&& getPassword().equals("liang")){
					return "success";
			}
			return "error";*/
			
			/**
			 * 有了spring后 直接使用注入的usrService
			 */
			Usr u = this.usrService.checkUsr(username, password);
			
			
			
			if(u!=null){ 
				return SUCCESS;
			} 
			return 	ERROR;
		}

}

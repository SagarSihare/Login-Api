package com.example.RegisterLogin.response;

public class LoginResponse {
	String mesage;
	Boolean status;
	public LoginResponse(String mesage, Boolean status) {
		super();
		this.mesage = mesage;
		this.status = status;
	}
	public LoginResponse() {
		super();
	}
	public String getMesage() {
		return mesage;
	}
	public void setMesage(String mesage) {
		this.mesage = mesage;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "LoginResponse [mesage=" + mesage + ", status=" + status + "]";
	}
	
	
	
	

}

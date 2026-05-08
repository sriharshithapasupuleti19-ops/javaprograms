package com.oops;

public class Password {
	private String UserName;
	private String Password;

	public void setUserName(String UserName) {
		this.UserName = UserName;

	}

	public String getUserName() {
		return UserName;
	}

	public void setPassword(String Password) {

		if (Password.length() > 6) {
			System.out.println("strong Password");
			this.Password = Password;
		} else {
			System.out.println("weak Password");
		}

	}

	public String getPassword() {
		return Password;
	}

}

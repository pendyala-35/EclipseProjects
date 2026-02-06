package com;

public enum StatusCodes {
	
	SUCCESS(200), NOTFOUND(404), BADREQUEST(400), INTERNALSERVERERROR(500);

	
	int code;
	StatusCodes(int code) {
		this.code=code;
	}
	
	public int getCode() {
		return code;
	}

}

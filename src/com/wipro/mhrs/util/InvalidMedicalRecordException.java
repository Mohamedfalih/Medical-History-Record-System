package com.wipro.mhrs.util;

public class InvalidMedicalRecordException extends Exception{
	public InvalidMedicalRecordException(String message) {
		super(message);
	}
	/*public String toString() {
		return "The Entered Medical information is Invalid";
	}*/
}

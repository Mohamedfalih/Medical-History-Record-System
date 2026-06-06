package com.wipro.mhrs.entity;

public class MedicalRecord {

	private String recordID;
	private String patientId;
	private String date;
	private String diagnosis;
	private String treatment;
	private String doctorNotes;
	
	
	public MedicalRecord(String recordID, String patientId, String date, String diagnosis, String treatment,
			String doctorNotes) {
		super();
		this.recordID = recordID;
		this.patientId = patientId;
		this.date = date;
		this.diagnosis = diagnosis;
		this.treatment = treatment;
		this.doctorNotes = doctorNotes;
	}


	public String getRecordID() {
		return recordID;
	}


	public void setRecordID(String recordID) {
		this.recordID = recordID;
	}


	public String getPatientId() {
		return patientId;
	}


	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}


	public String getDate() {
		return date;
	}


	public void setDate(String date) {
		this.date = date;
	}


	public String getDiagnosis() {
		return diagnosis;
	}


	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}


	public String getTreatment() {
		return treatment;
	}


	public void setTreatment(String treatment) {
		this.treatment = treatment;
	}


	public String getDoctorNotes() {
		return doctorNotes;
	}


	public void setDoctorNotes(String doctorNotes) {
		this.doctorNotes = doctorNotes;
	}


	@Override
	public String toString() {
		return "MedicalRecord [recordID=" + recordID + ", patientId=" + patientId + ", date=" + date + ", diagnosis="
				+ diagnosis + ", treatment=" + treatment + ", doctorNotes=" + doctorNotes + "]";
	}
	
	
}

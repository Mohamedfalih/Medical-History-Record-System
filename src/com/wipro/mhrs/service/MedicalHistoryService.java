package com.wipro.mhrs.service;

import java.util.ArrayList;

import com.wipro.mhrs.entity.AllergyRecord;
import com.wipro.mhrs.entity.MedicalRecord;
import com.wipro.mhrs.entity.Patient;
import com.wipro.mhrs.util.InvalidMedicalRecordException;
import com.wipro.mhrs.util.PatientNotFoundException;
import com.wipro.mhrs.util.RecordNotFoundException;

public class MedicalHistoryService {

	private ArrayList<Patient> patients;
	private ArrayList<MedicalRecord> medRecords;
	private ArrayList<AllergyRecord> allergyRecords;
	
	public MedicalHistoryService(ArrayList<Patient> patients, ArrayList<MedicalRecord> medRecords,
			ArrayList<AllergyRecord> allergyRecords) {
		
		this.patients = patients;
		this.medRecords = medRecords;
		this.allergyRecords = allergyRecords;
	}
	
	public void addPatient(Patient p) throws InvalidMedicalRecordException {
		
		for(Patient check : patients){
			if(check.getPatientId().equalsIgnoreCase(p.getPatientId()))
			{
				throw new InvalidMedicalRecordException("The patient ID is already exist!");
			}
		}
		patients.add(p);
	}
	
	public Patient findPatient(String patientId) throws PatientNotFoundException {
		for(Patient find : patients){
			if(find.getPatientId().equalsIgnoreCase(patientId))
			{
				return find;
			}
		}
		throw new PatientNotFoundException("The patient ID is not Found, Enter valid patient ID!");
	}
	
	public void addMedicalRecord(MedicalRecord medr) throws PatientNotFoundException, InvalidMedicalRecordException {
		
		findPatient(medr.getPatientId()); 
		
		if(medr.getDiagnosis().isEmpty())
		{
			throw new InvalidMedicalRecordException("The diagnosis record is not meaningful");
		}	 
		medRecords.add(medr);
	}
	
	public void updateMedicalRecord(String recordId, String newDiagnosis, String newTreatment, String newNotes) throws RecordNotFoundException, InvalidMedicalRecordException{
		
		for (MedicalRecord update : medRecords) {
			if(update.getRecordID().equalsIgnoreCase(recordId))
			{
				if(newDiagnosis.isEmpty()){
					throw new InvalidMedicalRecordException("The diagnosis record is not meaningful");
				}
				
				else if(newTreatment.isEmpty()){
					throw new InvalidMedicalRecordException("The diagnosis record is not meaningful");
				}
				
				else if(newNotes.isEmpty()) {
					throw new InvalidMedicalRecordException("The diagnosis record is not meaningful");
				}
				
				else {
					update.setDiagnosis(newDiagnosis);
					update.setTreatment(newTreatment);
					update.setDoctorNotes(newNotes);
					return;
				}
			}
		}
		throw new RecordNotFoundException("The record ID is invalid!");
	}
	
	public void addAllergyRecord(AllergyRecord allr) throws PatientNotFoundException, InvalidMedicalRecordException {
		
		findPatient(allr.getPatientId());
		
		if(allr.getAllergyName().isEmpty() && allr.getSeverity().isEmpty())
		{
			throw new InvalidMedicalRecordException("The allergy record is invalid! ");
		}
		
		allergyRecords.add(allr);
	}
	
	public ArrayList<MedicalRecord> getMedicalHistory(String patientId) throws PatientNotFoundException {
		
		findPatient(patientId);
		
		ArrayList<MedicalRecord> mh = new ArrayList<>();
		
		for (MedicalRecord medr : medRecords)
		{
			if(medr.getPatientId().equalsIgnoreCase(patientId)) {
				mh.add(medr);
				
			}
		}
		return mh;
	}
	
	public ArrayList<AllergyRecord> getAllergies(String patientId) throws PatientNotFoundException
	{
		findPatient(patientId);
		
		ArrayList<AllergyRecord> allr = new ArrayList<>();
		
		for (AllergyRecord a : allergyRecords)
		{
			if(a.getPatientId().equalsIgnoreCase(patientId)) {
				allr.add(a);
			}
		}
		return allr;
	}
	
/*	private Patient p;
	private AllergyRecord ar;
	private MedicalRecord mr;
	*/
	public String generateMedicalSummary(String patientId) {
		
		for(Patient p : patients) {
			if(p.getPatientId().equalsIgnoreCase(patientId)) {
				System.out.println("---------------------------------------------------------");
				System.out.println("           MEDICAL HISTORY RECORD SUMMARY");
				System.out.println("---------------------------------------------------------\n");
				System.out.println("PATIENT PROFILE \n");
				System.out.println("Patient name   : "+p.getName());
				System.out.println("Patient Id     : "+p.getPatientId());
				System.out.println("Patient Age    : "+p.getAge());
				System.out.println("Patient Gender : "+p.getGender());
				System.out.println("----------------------------------------------------------");
			}
		}
		for (AllergyRecord ar : allergyRecords) {
			if(ar.getPatientId().equalsIgnoreCase(patientId)) {
				System.out.println("ALLERGIES \n");
				System.out.println("Allergy name   : "+ar.getAllergyName());
				System.out.println("Allergy Id     : "+ar.getAllergyId());
				System.out.println("Severity       : "+ar.getSeverity());
				System.out.println("----------------------------------------------------------");
			}
		}
		for(MedicalRecord mr : medRecords) {
			if(mr.getPatientId().equalsIgnoreCase(patientId))
			{
				System.out.println("MEDICAL RECORD\n");
				System.out.println("Record Id      : "+mr.getRecordID());
				System.out.println("Patient Id     : "+mr.getPatientId());
				System.out.println("Date           : "+mr.getDate());
				System.out.println("Diagnosis      : "+mr.getDiagnosis());
				System.out.println("Treatment      : "+mr.getTreatment());
				System.out.println("Doctor notes   : "+mr.getDoctorNotes());
				System.out.println("----------------------------------------------------------");
			}
		}
		int count=0;
		for(MedicalRecord medr : medRecords)
		{
			count++;
		}
		
		System.out.println("Total Medical History Records : "+count);
		
		return "";
		
	}
}
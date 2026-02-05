package org.openmrs.module.ips.api;

public interface InternationalPatientSummaryService {
	
	/**
	 * Get IPS for a patient by UUID
	 * 
	 * @param patientUuid Patient UUID
	 * @param identifierTypeUuid Optional identifier type UUID (uses configured default if null)
	 * @return IPS as string (JSON/XML)
	 */
	String getIPS(String patientUuid, String identifierTypeUuid) throws Exception;
	
	/**
	 * Get IPS by external identifier
	 * 
	 * @param identifier External identifier value
	 * @param identifierTypeUuid Optional identifier type UUID (uses configured default if null)
	 * @return IPS as string (JSON/XML)
	 */
	String getIPSByIdentifier(String identifier, String identifierTypeUuid) throws Exception;
	
	/**
	 * Update/Create IPS for a patient
	 * 
	 * @param patientUuid Patient UUID
	 * @param ipsData IPS data (JSON/XML)
	 * @param identifierTypeUuid Optional identifier type UUID (uses configured default if null)
	 * @return Updated IPS as string
	 */
	String updateIPS(String patientUuid, String ipsData, String identifierTypeUuid) throws Exception;
	
	/**
	 * Get the configured identifier type UUID
	 * 
	 * @return Identifier type UUID from global properties
	 */
	String getConfiguredIdentifierTypeUuid();
}

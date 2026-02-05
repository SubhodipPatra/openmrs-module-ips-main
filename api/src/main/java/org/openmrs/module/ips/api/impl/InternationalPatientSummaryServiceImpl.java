package org.openmrs.module.ips.api.impl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openmrs.api.context.Context;
import org.openmrs.api.impl.BaseOpenmrsService;
import org.openmrs.module.ips.api.InternationalPatientSummaryService;
import org.openmrs.module.ips.util.IPSHttpClient;
import org.springframework.beans.factory.annotation.Autowired;

public class InternationalPatientSummaryServiceImpl extends BaseOpenmrsService implements InternationalPatientSummaryService {
	
	protected final Log log = LogFactory.getLog(getClass());
	
	@Autowired
	private IPSHttpClient ipsHttpClient;
	
	private static final String IPS_CONCEPT_UUID = "ips.concept";
	
	private static final String IPS_URL = "ips.url";
	
	private static final String IPS_IDENTIFIER_TYPE_UUID = "ips.identifiertype.uuid";
	
	@Override
	public String getIPS(String patientUuid, String identifierTypeUuid) throws Exception {
		// Get patient by UUID
		// Find identifier using configured type or provided type
		// Query external IPS service
		String identifierType = identifierTypeUuid != null ? identifierTypeUuid : getConfiguredIdentifierTypeUuid();
		log.debug("Getting IPS for patient: " + patientUuid + " with identifier type: " + identifierType);
		
		// Implementation details...
		return ipsHttpClient.fetchIPS(patientUuid, identifierType);
	}
	
	@Override
	public String getIPSByIdentifier(String identifier, String identifierTypeUuid) throws Exception {
		String identifierType = identifierTypeUuid != null ? identifierTypeUuid : getConfiguredIdentifierTypeUuid();
		log.debug("Getting IPS for identifier: " + identifier + " with type: " + identifierType);
		
		// Query external service directly with identifier
		return ipsHttpClient.fetchIPSByIdentifier(identifier, identifierType);
	}
	
	@Override
	public String updateIPS(String patientUuid, String ipsData, String identifierTypeUuid) throws Exception {
		String identifierType = identifierTypeUuid != null ? identifierTypeUuid : getConfiguredIdentifierTypeUuid();
		log.debug("Updating IPS for patient: " + patientUuid + " with identifier type: " + identifierType);
		
		// Send update to external IPS service
		return ipsHttpClient.updateIPS(patientUuid, ipsData, identifierType);
	}
	
	@Override
	public String getConfiguredIdentifierTypeUuid() {
		return Context.getAdministrationService().getGlobalProperty(IPS_IDENTIFIER_TYPE_UUID);
	}
	
	// Helper method to get configured URL
	public String getConfiguredUrl() {
		return Context.getAdministrationService().getGlobalProperty(IPS_URL);
	}
}

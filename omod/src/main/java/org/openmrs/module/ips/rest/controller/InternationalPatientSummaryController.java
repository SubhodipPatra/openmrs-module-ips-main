package org.openmrs.module.ips.rest.controller;

import javax.servlet.http.HttpServletResponse;

import org.openmrs.module.ips.api.InternationalPatientSummaryService;
import org.openmrs.module.webservices.rest.web.RestConstants;
import org.openmrs.module.webservices.rest.web.v1_0.controller.BaseRestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "/rest/" + RestConstants.VERSION_1 + "/internationalpatientsummary")
public class InternationalPatientSummaryController extends BaseRestController {

	@Autowired
	InternationalPatientSummaryService internationalPatientSummaryService;

	/**
	 * GET endpoint to retrieve a single IPS for a patient
	 * Uses patient UUID and configured identifier type
	 */
	@RequestMapping(value = "/patient/{patientUuid}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<String> getPatientSummary(
			@PathVariable("patientUuid") String patientUuid,
			@RequestParam(value = "identifierTypeUuid", required = false) String identifierTypeUuid,
			HttpServletResponse response) throws Exception {

		try {
			String ips = internationalPatientSummaryService.getIPS(patientUuid, identifierTypeUuid);
			return new ResponseEntity<>(ips, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("Error retrieving IPS: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	/**
	 * PUT endpoint to update/create IPS for a patient
	 * Uses patient UUID and the IPS data in request body
	 */
	@RequestMapping(value = "/patient/{patientUuid}", method = RequestMethod.PUT)
	@ResponseBody
	public ResponseEntity<String> updatePatientSummary(
			@PathVariable("patientUuid") String patientUuid,
			@RequestBody String ipsData,
			@RequestParam(value = "identifierTypeUuid", required = false) String identifierTypeUuid) throws Exception {

		try {
			String updatedIps = internationalPatientSummaryService.updateIPS(patientUuid, ipsData, identifierTypeUuid);
			return new ResponseEntity<>(updatedIps, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("Error updating IPS: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	/**
	 * GET endpoint to retrieve IPS by external identifier
	 * Uses the configured identifier type
	 */
	@RequestMapping(value = "/identifier/{identifier}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<String> getPatientSummaryByIdentifier(
			@PathVariable("identifier") String identifier,
			@RequestParam(value = "identifierTypeUuid", required = false) String identifierTypeUuid) throws Exception {

		try {
			String ips = internationalPatientSummaryService.getIPSByIdentifier(identifier, identifierTypeUuid);
			return new ResponseEntity<>(ips, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>("Error retrieving IPS: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
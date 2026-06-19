package com.test1;

public class MandatoryDocumentIndicators {
	private String docCategoryCode;
	private String docCategoryName;
	private String parameters;
	private String dailyUpdates;
	private String reportStatus;
	private String emailReport;
	private String bypassCount;
	private Integer clientCert;
	private String azureConn;
	private String validDataSample;
	private String entityState;

	public MandatoryDocumentIndicators() {

	}

	public MandatoryDocumentIndicators(String docCategoryCode, String docCategoryName, String parameters,
			String dailyUpdates, String reportStatus, String emailReport, String bypassCount, Integer clientCert,
			String azureConn, String validDataSample, String entityState) {
		super();
		this.docCategoryCode = docCategoryCode;
		this.docCategoryName = docCategoryName;
		this.parameters = parameters;
		this.dailyUpdates = dailyUpdates;
		this.reportStatus = reportStatus;
		this.emailReport = emailReport;
		this.bypassCount = bypassCount;
		this.clientCert = clientCert;
		this.azureConn = azureConn;
		this.validDataSample = validDataSample;
		this.entityState = entityState;
	}

	public String getDocCategoryCode() {
		return docCategoryCode;
	}

	public void setDocCategoryCode(String docCategoryCode) {
		this.docCategoryCode = docCategoryCode;
	}

	public String getDocCategoryName() {
		return docCategoryName;
	}

	public void setDocCategoryName(String docCategoryName) {
		this.docCategoryName = docCategoryName;
	}

	public String getParameters() {
		return parameters;
	}

	public void setParameters(String parameters) {
		this.parameters = parameters;
	}

	public String getDailyUpdates() {
		return dailyUpdates;
	}

	public void setDailyUpdates(String dailyUpdates) {
		this.dailyUpdates = dailyUpdates;
	}

	public String getReportStatus() {
		return reportStatus;
	}

	public void setReportStatus(String reportStatus) {
		this.reportStatus = reportStatus;
	}

	public String getEmailReport() {
		return emailReport;
	}

	public void setEmailReport(String emailReport) {
		this.emailReport = emailReport;
	}

	public String getBypassCount() {
		return bypassCount;
	}

	public void setBypassCount(String bypassCount) {
		this.bypassCount = bypassCount;
	}

	public Integer getClientCert() {
		return clientCert;
	}

	public void setClientCert(Integer clientCert) {
		this.clientCert = clientCert;
	}

	public String getAzureConn() {
		return azureConn;
	}

	public void setAzureConn(String azureConn) {
		this.azureConn = azureConn;
	}

	public String getValidDataSample() {
		return validDataSample;
	}

	public void setValidDataSample(String validDataSample) {
		this.validDataSample = validDataSample;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}

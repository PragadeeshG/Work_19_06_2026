package com.test1;

public class MandatoryDocumentVersions {
	private Integer metricDocCategory;
	private String versionCode;
	private boolean versionHeader;
	private Integer versionConfigId;
	private String versioningSysName;
	private String metadataCount;
	private Integer htmlOutputId;
	private Integer authScope;
	private String abstarctionContent;
	private Integer keyHeader;
	private String footerAvaialable;
	private String defaultSort;
	private String defaultSearch;

	public MandatoryDocumentVersions() {

	}

	public MandatoryDocumentVersions(Integer metricDocCategory, String versionCode, boolean versionHeader,
			Integer versionConfigId, String versioningSysName, String metadataCount, Integer htmlOutputId,
			Integer authScope, String abstarctionContent, Integer keyHeader, String footerAvaialable,
			String defaultSort, String defaultSearch) {
		super();
		this.metricDocCategory = metricDocCategory;
		this.versionCode = versionCode;
		this.versionHeader = versionHeader;
		this.versionConfigId = versionConfigId;
		this.versioningSysName = versioningSysName;
		this.metadataCount = metadataCount;
		this.htmlOutputId = htmlOutputId;
		this.authScope = authScope;
		this.abstarctionContent = abstarctionContent;
		this.keyHeader = keyHeader;
		this.footerAvaialable = footerAvaialable;
		this.defaultSort = defaultSort;
		this.defaultSearch = defaultSearch;
	}

	public Integer getMetricDocCategory() {
		return metricDocCategory;
	}

	public void setMetricDocCategory(Integer metricDocCategory) {
		this.metricDocCategory = metricDocCategory;
	}

	public String getVersionCode() {
		return versionCode;
	}

	public void setVersionCode(String versionCode) {
		this.versionCode = versionCode;
	}

	public boolean isVersionHeader() {
		return versionHeader;
	}

	public void setVersionHeader(boolean versionHeader) {
		this.versionHeader = versionHeader;
	}

	public Integer getVersionConfigId() {
		return versionConfigId;
	}

	public void setVersionConfigId(Integer versionConfigId) {
		this.versionConfigId = versionConfigId;
	}

	public String getVersioningSysName() {
		return versioningSysName;
	}

	public void setVersioningSysName(String versioningSysName) {
		this.versioningSysName = versioningSysName;
	}

	public String getMetadataCount() {
		return metadataCount;
	}

	public void setMetadataCount(String metadataCount) {
		this.metadataCount = metadataCount;
	}

	public Integer getHtmlOutputId() {
		return htmlOutputId;
	}

	public void setHtmlOutputId(Integer htmlOutputId) {
		this.htmlOutputId = htmlOutputId;
	}

	public Integer getAuthScope() {
		return authScope;
	}

	public void setAuthScope(Integer authScope) {
		this.authScope = authScope;
	}

	public String getAbstarctionContent() {
		return abstarctionContent;
	}

	public void setAbstarctionContent(String abstarctionContent) {
		this.abstarctionContent = abstarctionContent;
	}

	public Integer getKeyHeader() {
		return keyHeader;
	}

	public void setKeyHeader(Integer keyHeader) {
		this.keyHeader = keyHeader;
	}

	public String getFooterAvaialable() {
		return footerAvaialable;
	}

	public void setFooterAvaialable(String footerAvaialable) {
		this.footerAvaialable = footerAvaialable;
	}

	public String getDefaultSort() {
		return defaultSort;
	}

	public void setDefaultSort(String defaultSort) {
		this.defaultSort = defaultSort;
	}

	public String getDefaultSearch() {
		return defaultSearch;
	}

	public void setDefaultSearch(String defaultSearch) {
		this.defaultSearch = defaultSearch;
	}

}

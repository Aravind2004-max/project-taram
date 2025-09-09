package com.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MailResponses {
	
	@JsonProperty
	private String sts;

	public MailResponses(String sts) {
		super();
		this.sts = sts;
	}

	public String getSts() {
		return sts;
	}

	public void setSts(String sts) {
		this.sts = sts;
	}
	
	
}

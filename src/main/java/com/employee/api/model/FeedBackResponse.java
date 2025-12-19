package com.employee.api.model;

public class FeedBackResponse {
	String status;
	Data data;
	String submittedAt;

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return the data
	 */
	public Data getData() {
		return data;
	}

	/**
	 * @param data the data to set
	 */
	public void setData(Data data) {
		this.data = data;
	}

	/**
	 * @return the submittedAt
	 */
	public String getSubmittedAt() {
		return submittedAt;
	}

	/**
	 * @param submittedAt the submittedAt to set
	 */
	public void setSubmittedAt(String submittedAt) {
		this.submittedAt = submittedAt;
	}
}

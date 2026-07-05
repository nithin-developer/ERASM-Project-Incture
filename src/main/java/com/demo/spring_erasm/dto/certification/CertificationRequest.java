package com.demo.spring_erasm.dto.certification;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public class CertificationRequest {

	@NotBlank(message = "Certification name is required.")
	private String certificationName;

	@NotBlank(message = "Issued by is required.")
	private String issuedBy;

	private LocalDate issueDate;

	private LocalDate expiryDate;

	public String getCertificationName() {
		return certificationName;
	}

	public void setCertificationName(String certificationName) {
		this.certificationName = certificationName;
	}

	public String getIssuedBy() {
		return issuedBy;
	}

	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

}

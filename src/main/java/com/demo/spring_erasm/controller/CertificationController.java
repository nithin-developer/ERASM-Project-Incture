package com.demo.spring_erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring_erasm.dto.certification.CertificationRequest;
import com.demo.spring_erasm.dto.certification.CertificationResponse;
import com.demo.spring_erasm.service.CertificationService;
import com.demo.spring_erasm.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/certifications")
public class CertificationController {

	@Autowired
	private CertificationService certificationService;

	@PostMapping
	public ResponseEntity<ApiResponse<CertificationResponse>> addCertification(
			@Valid @RequestBody CertificationRequest request) {

		CertificationResponse response = certificationService.addCertification(request);
		ApiResponse<CertificationResponse> apiResponse = new ApiResponse<>(true, "Certification added successfully.",
				response);

		return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<CertificationResponse>>> getMyCertifications() {

		List<CertificationResponse> response = certificationService.getMyCertifications();
		ApiResponse<List<CertificationResponse>> apiResponse = new ApiResponse<>(true,
				"Certifications fetched successfully.", response);

		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<CertificationResponse>> getCertificationById(@PathVariable Long id) {

		CertificationResponse response = certificationService.getCertificationById(id);
		ApiResponse<CertificationResponse> apiResponse = new ApiResponse<>(true, "Certification fetched successfully.",
				response);

		return ResponseEntity.ok(apiResponse);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<CertificationResponse>> updateCertification(@PathVariable Long id,
			@Valid @RequestBody CertificationRequest request) {

		CertificationResponse response = certificationService.updateCertification(id, request);
		ApiResponse<CertificationResponse> apiResponse = new ApiResponse<>(true, "Certification updated successfully.",
				response);

		return ResponseEntity.ok(apiResponse);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteCertification(@PathVariable Long id) {

		certificationService.deleteCertification(id);
		ApiResponse<Object> apiResponse = new ApiResponse<>(true, "Certification deleted successfully.", null);

		return ResponseEntity.ok(apiResponse);
	}
}

package com.demo.spring_erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.spring_erasm.dto.certification.CertificationRequest;
import com.demo.spring_erasm.dto.certification.CertificationResponse;
import com.demo.spring_erasm.entity.Certification;
import com.demo.spring_erasm.entity.Employee;
import com.demo.spring_erasm.exception.CertificationNotFoundException;
import com.demo.spring_erasm.exception.EmployeeNotFoundException;
import com.demo.spring_erasm.repository.CertificationRepository;
import com.demo.spring_erasm.repository.EmployeeRepository;
import com.demo.spring_erasm.utils.SecurityUtils;

@Service
public class CertificationService {

	@Autowired
	private CertificationRepository certificationRepository;
	@Autowired
	private EmployeeRepository employeeRepository;

	public static CertificationResponse mapToResponse(Certification certification) {

		CertificationResponse response = new CertificationResponse();
		response.setCertificationId(certification.getCertificationId());
		response.setCertificationName(certification.getName());
		response.setIssuedBy(certification.getIssuedBy());
		response.setIssueDate(certification.getIssueDate());
		response.setExpiryDate(certification.getExpiryDate());

		return response;
	}

	public CertificationResponse addCertification(CertificationRequest request) {

		String email = SecurityUtils.getLoggedInUserEmail();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		Certification certification = new Certification();

		certification.setName(request.getCertificationName());
		certification.setIssuedBy(request.getIssuedBy());
		certification.setIssueDate(request.getIssueDate());
		certification.setExpiryDate(request.getExpiryDate());
		certification.setEmployee(employee);

		certificationRepository.save(certification);

		return mapToResponse(certification);

	}

	public List<CertificationResponse> getMyCertifications() {

		String email = SecurityUtils.getLoggedInUserEmail();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		return certificationRepository.findByEmployee(employee).stream().map(CertificationService::mapToResponse)
				.toList();

	}

	public CertificationResponse getCertificationById(Long id) {

		String email = SecurityUtils.getLoggedInUserEmail();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		Certification certification = certificationRepository.findByCertificationIdAndEmployee(id, employee)
				.orElseThrow(() -> new CertificationNotFoundException("Certification not found."));

		return mapToResponse(certification);

	}

	public CertificationResponse updateCertification(Long id, CertificationRequest request) {

		String email = SecurityUtils.getLoggedInUserEmail();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		Certification certification = certificationRepository.findByCertificationIdAndEmployee(id, employee)
				.orElseThrow(() -> new CertificationNotFoundException("Certification not found."));

		certification.setName(request.getCertificationName());
		certification.setIssuedBy(request.getIssuedBy());
		certification.setIssueDate(request.getIssueDate());
		certification.setExpiryDate(request.getExpiryDate());

		certificationRepository.save(certification);

		return mapToResponse(certification);

	}

	public void deleteCertification(Long id) {

		String email = SecurityUtils.getLoggedInUserEmail();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found."));

		Certification certification = certificationRepository.findByCertificationIdAndEmployee(id, employee)
				.orElseThrow(() -> new CertificationNotFoundException("Certification not found."));

		certificationRepository.delete(certification);

	}

}

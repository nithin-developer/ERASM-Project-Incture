package com.demo.spring_erasm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.ResourceRequest;
import com.demo.spring_erasm.entity.ResourceRequestDetail;

@Repository
public interface ResourceRequestDetailRepository extends JpaRepository<ResourceRequestDetail, Long> {

	List<ResourceRequestDetail> findByResourceRequest(ResourceRequest resourceRequest);
	
	Optional<ResourceRequestDetail> findByRequestId(Long id);
}

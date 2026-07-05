package com.demo.spring_erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.spring_erasm.entity.ResourceRequestDetail;

@Repository
public interface ResourceRequestDetailRepository extends JpaRepository<ResourceRequestDetail, Long> {

}

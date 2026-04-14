package com.Hibernate.HibernateCode.repository;

import com.Hibernate.HibernateCode.entity.Applicant;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PageSortRepo extends PagingAndSortingRepository<Applicant,Integer> {
}

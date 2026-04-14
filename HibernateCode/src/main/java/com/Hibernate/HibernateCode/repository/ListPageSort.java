package com.Hibernate.HibernateCode.repository;

import com.Hibernate.HibernateCode.entity.Applicant;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface ListPageSort extends ListPagingAndSortingRepository<Applicant,Integer> {
}

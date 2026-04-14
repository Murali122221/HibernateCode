package com.Hibernate.HibernateCode.repository;

import com.Hibernate.HibernateCode.entity.Applicant;
import org.springframework.data.repository.CrudRepository;

public interface CrudRepo extends CrudRepository<Applicant,Integer> {
}

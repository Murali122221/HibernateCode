package com.Hibernate.HibernateCode.repository;

import com.Hibernate.HibernateCode.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JpaRepo extends JpaRepository<Applicant,Integer> {

    List<Applicant> findByName(String name);

    @Query("select a from Applicant a")
    List<Applicant> findByCustomQuery();
}

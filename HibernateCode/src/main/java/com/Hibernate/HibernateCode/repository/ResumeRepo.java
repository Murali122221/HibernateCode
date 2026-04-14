package com.Hibernate.HibernateCode.repository;

import com.Hibernate.HibernateCode.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepo extends JpaRepository<Resume,Integer> {
}

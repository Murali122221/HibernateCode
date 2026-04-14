package com.Hibernate.HibernateCode.service;

import com.Hibernate.HibernateCode.entity.Applicant;
import com.Hibernate.HibernateCode.entity.Resume;
import com.Hibernate.HibernateCode.repository.*;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicantService {

    @Autowired
    private CrudRepo crudRepo;

    @Autowired
    private PageSortRepo pageSortRepo;

    @Autowired
    private ListPageSort listPageSortRepo;

    @Autowired
    private JpaRepo jpaRepo;

    @Autowired
    private ResumeRepo resumeRepo;


    public Applicant saveApplicantUsingCrud(Applicant applicant){
        crudRepo.save(applicant);
        return applicant;
    }

    public List<Applicant> getAllApplicantsUsingCrud() {
        Iterable<Applicant> iterable= crudRepo.findAll();
        List<Applicant> list=new ArrayList<>();
        iterable.forEach(list::add);
        return list;
    }

    public List<Applicant> getAllApplicantsUsingPageSort(int page,int size) {
        Iterable<Applicant> iterable= pageSortRepo.findAll(PageRequest.of(page,size));
        List<Applicant> list=new ArrayList<>();
        iterable.forEach(list::add);
        return list;
    }

    public List<Applicant> getAllApplicantsUsingListPageSort() {
        return listPageSortRepo.findAll(Sort.by("name"));
    }

    public Applicant saveApplicantUsingJpa(Applicant applicant) {
        Resume resume=applicant.getResume();
        if(resume!=null)
            resume.setApplicant(applicant);
        jpaRepo.save(applicant);
        return applicant;
    }

    public List<Applicant> getAllApplicantsUsingJpaByName(String name) {
        return jpaRepo.findByName(name);
    }

    public List<Applicant> getApplicantCustomQuery() {
        return jpaRepo.findByCustomQuery();
    }

    public Resume saveResume(int applicantId, Resume resume) {
        Optional<Applicant> applicant=jpaRepo.findById(applicantId);
        if(applicant.isPresent()){
            resume.setApplicant(applicant.get());
        }
        return resumeRepo.save(resume);
    }
}

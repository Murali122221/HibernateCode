package com.Hibernate.HibernateCode.controller;

import com.Hibernate.HibernateCode.entity.Applicant;
import com.Hibernate.HibernateCode.entity.Resume;
import com.Hibernate.HibernateCode.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ApiController {

    @Autowired
    private ApplicantService applicantService;

    //using crud repo normal operation
    @PostMapping("/saveApplicantCrud")
    public ResponseEntity<Applicant> saveApplicantCrud(@RequestBody Applicant applicant) {
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantService.saveApplicantUsingCrud(applicant));
    }

    //using crud repo normal operation
    @GetMapping("/getApplicantsCrud")
    public ResponseEntity<List<Applicant>> getApplicantsUsingCrud() {
        List<Applicant> applicantList = applicantService.getAllApplicantsUsingCrud();
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantList);
    }

    //using pagingsorting repo which has return type of Iterable
    @GetMapping("/getApplicantsPageSort")
    public ResponseEntity<List<Applicant>> getApplicantsUsingPageSort(@RequestParam("page") int page, @RequestParam("size") int size) {
        List<Applicant> applicantList = applicantService.getAllApplicantsUsingPageSort(page, size);
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantList);
    }

    //using listpagingsorting repo we can directly return which doesn't have crud repo
    @GetMapping("/getApplicantsListPageSort")
    public ResponseEntity<List<Applicant>> getApplicantsUsingListPageSort() {
        List<Applicant> applicantList = applicantService.getAllApplicantsUsingListPageSort();
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantList);
    }

    //using jpa repo includes all
    //used to save bi directional 1 to 1 mapping
    @PostMapping("/saveApplicantJpa")
    public ResponseEntity<Applicant> saveApplicantJpa(@RequestBody Applicant applicant) {
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantService.saveApplicantUsingJpa(applicant));
    }

    //using jpa repo
    @GetMapping("/getApplicantsJpaByName")
    public ResponseEntity<List<Applicant>> getApplicantsUsingJpaByName(@RequestParam String name) {
        List<Applicant> applicantList = applicantService.getAllApplicantsUsingJpaByName(name);
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantList);
    }

    @GetMapping("/getApplicantCustomQuery")
    public ResponseEntity<List<Applicant>> getApplicantCustom() {
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(applicantService.getApplicantCustomQuery());
    }

    //one to one mapping saving uni directional
    @PostMapping("/{applicantId}/resume")
    public ResponseEntity<Resume> saveResume(@PathVariable("applicantId") int applicantId, @RequestBody Resume resume) {
        Resume resumeEntity=applicantService.saveResume(applicantId,resume);
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(resumeEntity);
    }
}

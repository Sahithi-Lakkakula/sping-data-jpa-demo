package com.JPA.hospitalManagement.service;

import com.JPA.hospitalManagement.entity.Patient;
import com.JPA.hospitalManagement.repository.patientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final patientRepository patientRepo;


    public Patient getPatient(Long id)
    {
        Patient p1 = patientRepo.findById(id).orElseThrow();
        Patient p2 = patientRepo.findById(id).orElseThrow();

        //as we are not using @Transactional we get 2 seperate trasactions one for each query and
        //1st transaction is committed at the 13 line and new transaction starts at line 14

        return p1;
    }

//    in test the output is
//    Hibernate:
//    select
//    p1_0.id,
//    p1_0.dob,
//    p1_0.email,
//    p1_0.gender,
//    p1_0.name
//            from
//    patient p1_0
//    where
//    p1_0.id=?
//    Hibernate:
//    select
//    p1_0.id,
//    p1_0.dob,
//    p1_0.email,
//    p1_0.gender,
//    p1_0.name
//            from
//    patient p1_0
//    where
//    p1_0.id=?
//    Patient(id=0, name=doremon, dob=2002-10-31T10:56, email=doremon.gmail.com, gender=male)

    //the transaction i.e sql query for find is generated twice with 2 seperate instances

    @Transactional
    public Patient getPatientUsingTransactional(Long id)
    {
        Patient p1 = patientRepo.findById(id).orElseThrow();
        Patient p2 = patientRepo.findById(id).orElseThrow();

        //considered as single transaction and a single sql query will be generated

        return p1;
    }// output has a single query

    @Transactional
    public Patient getPatientWithUpdateUsingTransactional(Long id)
    {
        Patient p1 = patientRepo.findById(id).orElseThrow();
        p1.setName("nobitha");

        //no need to call save, as the persistence context is still alive the dirty checking happens

        return p1;
    }

}

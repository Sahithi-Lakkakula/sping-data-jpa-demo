package com.JPA.hospitalManagement;

import com.JPA.hospitalManagement.entity.Patient;
import com.JPA.hospitalManagement.entity.enumSupport.BloodGroup;
import com.JPA.hospitalManagement.repository.patientRepository;
import com.JPA.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
public class patientTest {
    @Autowired
    private patientRepository patientRepo;

    @Autowired
    private PatientService patientService;

    @Test
    public void testingPatientRepo()
    {
        LocalDateTime dob = LocalDateTime.of(2002,10,31,10,56) ;
        Patient patient = Patient.builder()
                .name("doremon")
                .dob(dob)
                .email("doremon.gmail.com")
                .gender("male")
                .build();

        patientRepo.save(patient);
    }

    @Test
    public void getPatientData()
    {
        List<Patient> all = patientRepo.findAll();
        for(Patient ele:all){
            System.out.println(ele);
        }
    }

    @Test
    public void testWithTransactional()
    {
        Patient patient = patientService.getPatient(0L);
        System.out.println(patient);
    }

    @Test
    public void testTransactional()
    {
        Patient patient = patientService.getPatientUsingTransactional(0L);
        System.out.println(patient);
    }
    @Test
    public void testTransactional2()
    {
        Patient patient = patientService.getPatientWithUpdateUsingTransactional(0L);
        System.out.println(patient);
    }
    @Test
    public void queryExamples1()
    {
        List<Patient> patient = patientRepo.findByBloodGroup(BloodGroup.A_POSITIVE);
        for(Patient ele:patient)
            System.out.println(ele);
    }
    @Test
    public void queryExample2()
    {
        List<Patient> patientByNameOrEmail = patientRepo.findByNameOrEmail("Aarav Sharma", "neha.iyer@example.com");
        for(Patient ele:patientByNameOrEmail)
            System.out.println(ele);
    }
    @Test
    public void queryExample3()
    {
        List<Patient> patientsWhoseNameHasDi = patientRepo.findByNameContaining("Di");
        for(Patient ele:patientsWhoseNameHasDi)
            System.out.println(ele);
    }
    @Test
    public void queryExample4()
    {
        List<Patient> patientsWhoseNameHasDi = patientRepo.findByNameContainingOrderByIdDesc("Di");
        for(Patient ele:patientsWhoseNameHasDi)
            System.out.println(ele);
    }
    @Test
    public void customQuery()
    {
        List<Patient> patientWithBloodGroup = patientRepo.findPatientsByBloodGroup(BloodGroup.A_POSITIVE);
        for(Patient ele:patientWithBloodGroup)
            System.out.println(ele);
    }
    @Test
    public void customQuery2()
    {
        List<Patient> femalePatientWithBloodGroup = patientRepo.findPatientsByBloodGroupWhoseIsAFemale(BloodGroup.A_POSITIVE,"FEMALE");
        for(Patient ele:femalePatientWithBloodGroup)
            System.out.println(ele);
    }
    @Test
    public void customQuery3()
    {
        List<Patient> patientsBasedOnDOB = patientRepo.findPatientsBasedOnDOB(LocalDateTime.of(1990,1,31,12,56));
        for(Patient ele:patientsBasedOnDOB)
            System.out.println(ele);
    }
    @Test
    public void groupByExample()
    {
        List<Object[]> groupByobj = patientRepo.groupByQuery();
        for(Object[] ele:groupByobj)
            System.out.println(ele[0]+","+ele[1]);
    }
    @Test
    public void navtiveQueryExample()
    {
        List<Patient> nativeQueryObj = patientRepo.getPatientNativeQuery();
        for(Patient ele:nativeQueryObj)
            System.out.println(ele);
    }
    @Test
    public void updateQuery()
    {
       int rowsAffected = patientRepo.updatePatientInfo("nobitha","nobitha@gmail.com",1l);
        System.out.println(rowsAffected);
    }
    @Test
    public void paginatedQuery()
    {
        Page<Patient> paginatedData= patientRepo.getPaginatedData(PageRequest.of(2,2, Sort.by("name")));
        for(Patient ele:paginatedData)
            System.out.println(ele);
    }
}

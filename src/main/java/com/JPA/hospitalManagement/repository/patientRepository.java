package com.JPA.hospitalManagement.repository;

import com.JPA.hospitalManagement.entity.Patient;
import com.JPA.hospitalManagement.entity.enumSupport.BloodGroup;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface patientRepository extends JpaRepository<Patient,Long> {
    List<Patient> findByBloodGroup(BloodGroup bloodGroup);
    List<Patient> findByNameOrEmail(String name, String email);
    //either by name or by email which ever matches that records are fetched


    List<Patient> findByNameContaining(String substring);

    List<Patient> findByNameContainingOrderByIdDesc(String substring); // along with order by

//    https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html   --> more like this

    //custom Query

    @Query("select p from Patient p where p.bloodGroup=?1")  //here the names of either entity or field must be taken from JPA perspective not DB perspective
    List<Patient> findPatientsByBloodGroup(@Param("bloodGroup") BloodGroup bloodGroup);

    @Query("select p from Patient p where p.bloodGroup=?1 and p.gender=?2")
    List<Patient> findPatientsByBloodGroupWhoseIsAFemale(@Param("bloodGroup") BloodGroup bloodGroup,@Param("gender") String gender);

    @Query("select p from Patient p where p.dob > :dob")
    List<Patient> findPatientsBasedOnDOB(@Param("dob")LocalDateTime dob);

    @Query("select p.bloodGroup, count(p) from Patient p group by bloodGroup" )
    List<Object[]> groupByQuery();

    @Query(value = "select * from patient",nativeQuery = true)
    List<Patient>  getPatientNativeQuery();

    //update Query
    @Transactional
    @Modifying
    @Query("update Patient p set p.name= :name,p.email=:email where p.id=:id")
    int updatePatientInfo(@Param("name") String name,@Param("email") String email,@Param("id") Long id);

    @Query(value="select * from patient",nativeQuery = true) // no specific query we return the data based on pagination
    Page<Patient> getPaginatedData(Pageable pageable);
}

package com.liveProduction.repositories;

//import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.StudentEntity;
import com.liveProduction.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

}

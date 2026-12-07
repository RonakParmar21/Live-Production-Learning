package com.liveProduction.repositories;

//import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.DepartmentEntity;
import com.liveProduction.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
}

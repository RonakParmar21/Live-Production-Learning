package com.liveProduction.repositories;

//import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.StoreEntity;
import com.liveProduction.entities.StoreEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<StoreEntity, Long> {
}

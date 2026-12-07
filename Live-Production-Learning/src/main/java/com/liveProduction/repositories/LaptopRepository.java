package com.liveProduction.repositories;

//import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.LaptopEntity;
import com.liveProduction.entities.LaptopEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepository extends JpaRepository<LaptopEntity, Long> {
}

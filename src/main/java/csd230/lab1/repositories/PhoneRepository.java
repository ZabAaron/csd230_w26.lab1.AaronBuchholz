package csd230.lab1.repositories;

import csd230.lab1.entities.LaptopEntity;
import csd230.lab1.entities.PhoneEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PhoneRepository extends JpaRepository<PhoneEntity, Long> {

    List<PhoneEntity> findByScreenSize(double screenSize);

    List<PhoneEntity> findByBrand(String brand);

    List<PhoneEntity> findByBrandContaining(String keyword);
}
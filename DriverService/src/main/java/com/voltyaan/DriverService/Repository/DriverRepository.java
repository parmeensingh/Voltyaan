package com.voltyaan.DriverService.Repository;

import com.voltyaan.DriverService.Entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver,Long> {
}

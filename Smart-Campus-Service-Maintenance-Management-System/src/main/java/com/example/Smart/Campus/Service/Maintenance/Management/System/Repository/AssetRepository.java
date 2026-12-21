
package com.example.Smart.Campus.Service.Maintenance.Management.System.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByDepartment_Id(Long departmentId);
}

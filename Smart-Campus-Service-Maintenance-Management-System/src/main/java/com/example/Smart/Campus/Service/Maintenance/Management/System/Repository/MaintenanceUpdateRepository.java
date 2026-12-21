
package com.example.Smart.Campus.Service.Maintenance.Management.System.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.MaintenanceUpdate;

@Repository
public interface MaintenanceUpdateRepository
        extends JpaRepository<MaintenanceUpdate, Long> {

    List<MaintenanceUpdate> findByUpdatedStatus(String updatedStatus);

}


package com.example.Smart.Campus.Service.Maintenance.Management.System.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.ServiceRequest;

@Repository
public interface ServiceRequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByStatus(String status);

    List<ServiceRequest> findByPriority(String priority);
}

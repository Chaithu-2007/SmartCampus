
package com.example.Smart.Campus.Service.Maintenance.Management.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.Department;

@Repository
public interface DepartmentRepository
        extends JpaRepository<Department, Long> {
}

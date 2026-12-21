package com.example.Smart.Campus.Service.Maintenance.Management.System.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Smart.Campus.Service.Maintenance.Management.System.DTO.AssetRequest;
import com.example.Smart.Campus.Service.Maintenance.Management.System.DTO.DepartmentRequest;
import com.example.Smart.Campus.Service.Maintenance.Management.System.DTO.UserRequest;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.Asset;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.Department;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.User;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Service.CampusService;

@RestController
@RequestMapping("/api/campus")
@CrossOrigin(origins = "*")
public class CampusController {

    private final CampusService campusService;

    public CampusController(CampusService campusService) {
        this.campusService = campusService;
    }

    // DEPARTMENT

    @GetMapping("/departments")
    public List<Department> getDepartments() {
        return campusService.getDepartments();
    }

    @GetMapping("/departments/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return campusService.getDepartmentById(id);
    }

    @PostMapping("/departments")
    public Department addDepartment(@RequestBody DepartmentRequest request) {
        return campusService.addDepartment(request);
    }

    @PutMapping("/departments/{id}")
    public Department updateDepartment(
            @PathVariable Long id,
            @RequestBody DepartmentRequest request) {

        return campusService.updateDepartment(id, request);
    }

    @DeleteMapping("/departments/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        campusService.deleteDepartment(id);
        return "Department deleted successfully";
    }

    // USER

    @GetMapping("/users")
    public List<User> getUsers() {
        return campusService.getUsers();
    }

    @PostMapping("/users")
    public User addUser(@RequestBody UserRequest request) {
        return campusService.addUser(request);
    }

    @PutMapping("/users/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody UserRequest request) {

        return campusService.updateUser(id, request);
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        campusService.deleteUser(id);
        return "User deleted successfully";
    }

    // ASSET

    @GetMapping("/assets")
    public List<Asset> getAssets() {
        return campusService.getAssets();
    }

    @GetMapping("/assets/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return campusService.getAssetById(id);
    }

    @GetMapping("/assets/department/{departmentId}")
    public List<Asset> getAssetsByDepartment(
            @PathVariable Long departmentId) {
        return campusService.getAssetsByDepartmentId(departmentId);
    }

    @PostMapping("/assets")
    public Asset addAsset(@RequestBody AssetRequest request) {
        return campusService.addAsset(request);
    }

    @PutMapping("/assets/{id}")
    public Asset updateAsset(
            @PathVariable Long id,
            @RequestBody AssetRequest request) {
        return campusService.updateAsset(id, request);
    }

    @DeleteMapping("/assets/{id}")
    public String deleteAsset(@PathVariable Long id) {
        campusService.deleteAsset(id);
        return "Asset deleted successfully";
    }
}

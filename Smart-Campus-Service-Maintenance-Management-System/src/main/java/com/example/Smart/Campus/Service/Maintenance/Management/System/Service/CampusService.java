package com.example.Smart.Campus.Service.Maintenance.Management.System.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Smart.Campus.Service.Maintenance.Management.System.DTO.AssetRequest;
import com.example.Smart.Campus.Service.Maintenance.Management.System.DTO.DepartmentRequest;
import com.example.Smart.Campus.Service.Maintenance.Management.System.DTO.UserRequest;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Exception.ResourceNotFoundException;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.Asset;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.Department;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Model.User;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Repository.AssetRepository;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Repository.DepartmentRepository;
import com.example.Smart.Campus.Service.Maintenance.Management.System.Repository.UserRepository;

@Service
@Transactional
public class CampusService {

    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;

    public CampusService(
            DepartmentRepository departmentRepository,
            UserRepository userRepository,
            AssetRepository assetRepository) {
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
        this.assetRepository = assetRepository;
    }

    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));
    }

    public Department addDepartment(DepartmentRequest request) {
        Department department = new Department();
        department.setDepartmentName(request.getDepartmentName());
        department.setBuilding(request.getBuilding());
        department.setFloor(request.getFloor());
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, DepartmentRequest request) {
        Department department = getDepartmentById(id);
        department.setDepartmentName(request.getDepartmentName());
        department.setBuilding(request.getBuilding());
        department.setFloor(request.getFloor());
        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        departmentRepository.delete(getDepartmentById(id));
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User addUser(UserRequest request) {
        User user = new User();
        applyUserRequest(user, request);
        return userRepository.save(user);
    }

    public User updateUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        if (request.getPassword() != null
                && !request.getPassword().isBlank()) {
            user.setPassword(request.getPassword());
        }
        setUserDepartment(user, request.getDepartmentId());
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));
        userRepository.delete(user);
    }

    public List<Asset> getAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Asset not found with ID: " + id));
    }

    public List<Asset> getAssetsByDepartmentId(Long departmentId) {
        getDepartmentById(departmentId);
        return assetRepository.findByDepartment_Id(departmentId);
    }

    public Asset addAsset(AssetRequest request) {
        Asset asset = new Asset();
        applyAssetRequest(asset, request);
        if (asset.getAssetStatus() == null
                || asset.getAssetStatus().isBlank()) {
            asset.setAssetStatus("AVAILABLE");
        }
        return assetRepository.save(asset);
    }

    public Asset updateAsset(Long id, AssetRequest request) {
        Asset asset = getAssetById(id);
        applyAssetRequest(asset, request);
        return assetRepository.save(asset);
    }

    public void deleteAsset(Long id) {
        assetRepository.delete(getAssetById(id));
    }

    private void applyUserRequest(User user, UserRequest request) {
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        setUserDepartment(user, request.getDepartmentId());
    }

    private void setUserDepartment(User user, Long departmentId) {
        user.setDepartment(departmentId == null
                ? null
                : getDepartmentById(departmentId));
    }

    private void applyAssetRequest(Asset asset, AssetRequest request) {
        asset.setAssetName(request.getAssetName());
        asset.setAssetCode(request.getAssetCode());
        asset.setAssetType(request.getAssetType());
        asset.setLocation(request.getLocation());
        asset.setPurchaseDate(request.getPurchaseDate());
        asset.setAssetStatus(request.getAssetStatus());
        asset.setDepartment(request.getDepartmentId() == null
                ? null
                : getDepartmentById(request.getDepartmentId()));
    }
}

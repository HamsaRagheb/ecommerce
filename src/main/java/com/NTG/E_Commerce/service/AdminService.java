package com.NTG.E_Commerce.service;

import com.NTG.E_Commerce.model.Admin;
import com.NTG.E_Commerce.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;

    //add admin
    public void addAdmin(Admin admin){
        adminRepository.save(admin);
    }

    //get all admins
    public List<Admin> getAllAdmins(){
        return adminRepository.findAll();
    }



}

package com.CampusKit.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CampusKit.models.LoginAssests;
import com.CampusKit.repositories.LoginAssetsRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LoginAssetsServices {

    @Autowired
    private LoginAssetsRepository uRepo;

    // GET ALL ACCOUNTS
    public List<LoginAssests> getAll() {
        return uRepo.findAll();
    }

    // CREATE NEW ACCOUNT
    public LoginAssests createUser(LoginAssests newUser) {
        return uRepo.save(newUser);
    }

    // LOGIN PROCESS
    public LoginAssests findByEmployeeId(int employeeId) {
        return uRepo.findByEmployeeId(employeeId);
    }

    public LoginAssests findByEmployeeIdAndPassword(int employeeId, String password) {
        return uRepo.findByEmployeeIdAndPassword(employeeId, password);
    }
    
    // VALIDATIONS

    
    

 // FAILED ATTEMPTS HANDLERS
    public void increaseFailedAttempts(LoginAssests user) {
        user.setFailedAttempts(user.getFailedAttempts() + 1);
        uRepo.save(user);
    }

    public void resetFailedAttempts(LoginAssests user) {
        user.setFailedAttempts(0);
        uRepo.save(user);
    }

    public void disableAccount(LoginAssests user) {
        user.setStatus("disabled");
        user.setDisabledAt(LocalDateTime.now());
        uRepo.save(user);
    }

    public void reactivateIfTimePassed(LoginAssests user) {
        if (user.getStatus().equals("disabled") && user.getDisabledAt() != null) {
            LocalDateTime now = LocalDateTime.now();
            if (user.getDisabledAt().plusMinutes(1).isBefore(now)) {
                user.setStatus("active");
                user.setFailedAttempts(0);
                user.setDisabledAt(null);
                uRepo.save(user);
            }
        }
    }

     
    
    // DELETE ACCOUNT
    public void deleteUser(Long id) {
        uRepo.deleteById(id);
    }

    // UPDATE ACCOUNT
    public LoginAssests findUserToUpdate(Long id) {
        return uRepo.findById(id).orElse(null);
    }

    public void update(LoginAssests users) {
        uRepo.save(users);
    }
}

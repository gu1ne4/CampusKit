package com.CampusKit.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.CampusKit.models.LoginAssests;
import java.util.List;

@Repository
public interface LoginAssetsRepository extends CrudRepository<LoginAssests, Long> {

    List<LoginAssests> findAll();

    
    LoginAssests findByEmployeeId(int employeeId);
    LoginAssests findByEmployeeIdAndPassword(int employeeId, String password);
    LoginAssests findByFirstNameAndLastName(String firstName, String lastName);
    LoginAssests findByFirstName(String firstName);
    LoginAssests findByLastName(String lastName);
}

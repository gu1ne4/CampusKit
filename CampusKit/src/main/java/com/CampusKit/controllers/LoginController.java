package com.CampusKit.controllers;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.CampusKit.models.Assets;
import com.CampusKit.models.LoginAssests;
import com.CampusKit.services.LoginAssetsServices;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	
	@Autowired
	private LoginAssetsServices uService;
	
	
    @GetMapping("/RegisterForm")
    public String registerForm() {
        return "RegisterForm.jsp";
    }

    @GetMapping("/LoginForm")
    public String loginForm() {
        return "LoginForm.jsp";
    }

    @GetMapping("/Dashboard")
    public String Menu(HttpSession session, Model mv) {
        Integer employee_id = (Integer) session.getAttribute("employee_id");
        String password = (String) session.getAttribute("password");

        if (employee_id == null || password == null) {
            return "redirect:/LoginForm";
        }

        mv.addAttribute("employee_id", employee_id);
        mv.addAttribute("firstName", session.getAttribute("firstName"));
        mv.addAttribute("lastName", session.getAttribute("lastName"));
        mv.addAttribute("password", password);
        
        

        return "Dashboard.jsp";
    }

    @GetMapping("/Logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/LoginForm";
    }

    public ArrayList<Assets> allUsers = new ArrayList<Assets>();



    @PostMapping("/RegisterProcess")
    public String registerProcess(Model mv,
    								@RequestParam int employeeId,
    								@RequestParam String firstName,
    								@RequestParam String lastName,
    								@RequestParam String password,
    								@RequestParam String status) {
    	
        // Check if same first and last name already exists
    	LoginAssests existingUser = uService.findByEmployeeId(employeeId);
        if (existingUser != null) {
            mv.addAttribute("error", "Employee ID is already registered.");
            return "RegisterForm.jsp";
        }

 


        LoginAssests newUser = new LoginAssests(employeeId, firstName, lastName, password, status);
        uService.createUser(newUser);

        return "redirect:/LoginForm";
    }
	
	
	
    @PostMapping("/LoginProcess")
    public String loginProcess(Model mv, HttpSession session,
                               @RequestParam int lid,
                               @RequestParam String lpassword) {

    	LoginAssests user = uService.findByEmployeeId(lid);

        if (user == null) {
            mv.addAttribute("error", "Employee ID not found.");
            return "LoginForm.jsp";
        }

        // Reactivate user if 1 minute has passed
        uService.reactivateIfTimePassed(user);

        if (user.getStatus().equals("disabled")) {
            mv.addAttribute("error", "Account is disabled. Please wait 1 minute before trying again.");
            return "LoginForm.jsp";
        }

        // Validate password
        if (user.getPassword().equals(lpassword)) {
            // Reset failed attempts
            uService.resetFailedAttempts(user);

            session.setAttribute("firstName", user.getFirstName());
            session.setAttribute("lastName", user.getLastName());
            session.setAttribute("employee_id", user.getEmployeeId());
            session.setAttribute("password", user.getPassword());
            
            session.setMaxInactiveInterval(3);
            
            return "redirect:/Dashboard";
            
        } else {
            // Increase failed attempts
            uService.increaseFailedAttempts(user);

            if (user.getFailedAttempts() >= 3) {
                uService.disableAccount(user);
                mv.addAttribute("error", "Account disabled due to 3 failed attempts. Please wait 1 minute.");
            } else {
                mv.addAttribute("error", "Incorrect password. Attempt " + user.getFailedAttempts() + " of 3.");
            }

            return "LoginForm.jsp";
        }
    }

	
	
	
	
	//ANOTHER ROUTINGS
	
	@GetMapping("/Show/All")
	public String display(Model mv) {
		mv.addAttribute("allUsers",uService.getAll());
		
		return "ShowAll.jsp";
	}
	
	//DELETE USER
	@PostMapping("/User/Delete/{id}")
	public String delete(@PathVariable Long id) {
		uService.deleteUser(id);
		return "redirect:/Show/All";
	}
	
	
	//UPDATE USER
	@GetMapping("/User/Update/{id}")
	public String updatedUser(Model mv, @PathVariable Long id) {
		LoginAssests user = uService.findUserToUpdate(id);
	    mv.addAttribute("user", user);
	    return "UpdateForm.jsp";
	}
	
	@PostMapping("/User/Update")
	public String updatingUser	(@RequestParam Long id,
					            @RequestParam String firstName,
					            @RequestParam String lastName,
					            @RequestParam String password) {
		LoginAssests user = uService.findUserToUpdate(id);
	    
	    if (user != null) {
	        user.setFirstName(firstName);
	        user.setLastName(lastName);
	        user.setPassword(password);
	        uService.update(user);
	    }
	    return "redirect:/Show/All";
	}
	
}

package com.CampusKit.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Accounts")
public class LoginAssests {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long pk;

    // ✅ Employee ID (unique 6-digit random code)
    @Column(name = "employee_id", unique = true)
    private int employeeId;

    private String firstName;
    private String lastName;
    private String password;
    private String status;

    // ✅ For login attempt tracking
    @Column(name = "failed_attempts")
    private Integer failedAttempts = 0;

    // ✅ When the account was disabled
    @Column(name = "disabled_at")
    private LocalDateTime disabledAt;

    // 🧩 Constructors
    public LoginAssests() {}

    public LoginAssests(int employeeId, String firstName, String lastName, String password, String status) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.status = status;
    }

    // 🧩 Getters and Setters
    public long getPk() {
        return pk;
    }

    public void setPk(long pk) {
        this.pk = pk;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(Integer failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public void setDisabledAt(LocalDateTime disabledAt) {
        this.disabledAt = disabledAt;
    }
}

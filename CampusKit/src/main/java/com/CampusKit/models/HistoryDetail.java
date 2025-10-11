package com.CampusKit.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "history_detail_tbl")
public class HistoryDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String date_borrowed;
    private String return_date;
    private String penalties;
    private String reason;

    @Column(name = "history_id")
    private long historyId; // ✅ camelCase field name

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getHistoryId() { return historyId; }  // ✅ matches field
    public void setHistoryId(long historyId) { this.historyId = historyId; }

    public String getDate_borrowed() { return date_borrowed; }
    public void setDate_borrowed(String date_borrowed) { this.date_borrowed = date_borrowed; }

    public String getReturn_date() { return return_date; }
    public void setReturn_date(String return_date) { this.return_date = return_date; }

    public String getPenalties() { return penalties; }
    public void setPenalties(String penalties) { this.penalties = penalties; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}

package com.CampusKit.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.CampusKit.models.HistoryDetail;
import com.CampusKit.repositories.HistoryDetailRepository;

@Service
public class HistoryDetailServices {

    @Autowired
    private HistoryDetailRepository hdRepo;

    public void addHistoryDetail(HistoryDetail historyDetail) {
        hdRepo.save(historyDetail);
    }

    public List<HistoryDetail> getAllHistoryDetails() {
        return hdRepo.findAll();
    }

    public HistoryDetail getHistoryDetailById(long id) {
        return hdRepo.findById(id).orElse(null);
    }

    // ✅ consistent method name
    public HistoryDetail getHistoryDetailByHistoryId(long historyId) {
        return hdRepo.findByHistoryId(historyId);
    }

    public void deleteHistoryDetail(long id) {
        hdRepo.deleteById(id);
    }
}


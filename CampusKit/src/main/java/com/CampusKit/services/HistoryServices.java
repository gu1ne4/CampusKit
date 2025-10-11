package com.CampusKit.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.CampusKit.models.History;
import com.CampusKit.repositories.HistoryRepository;

@Service
public class HistoryServices {

    @Autowired
    private HistoryRepository hRepo;

    public void addHistory(History history) {
        hRepo.save(history);
    }

    public List<History> getAllHistory() {
        return hRepo.findAll();
    }

    public History getHistoryById(long id) {
        return hRepo.findById(id).orElse(null);
    }

    public void deleteHistory(long id) {
        hRepo.deleteById(id);
    }
}

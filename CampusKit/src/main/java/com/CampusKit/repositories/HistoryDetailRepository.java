package com.CampusKit.repositories;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.CampusKit.models.HistoryDetail;

@Repository
public interface HistoryDetailRepository extends CrudRepository<HistoryDetail, Long> {
    List<HistoryDetail> findAll();

    // keep only ONE version
    HistoryDetail findByHistoryId(long historyId);
}


package com.toshiba.campaign.repository;

import com.toshiba.campaign.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    // Bilinçli olarak çakışma kontrolü metodu eksik
    List<Campaign> findByStatus(String status);
}

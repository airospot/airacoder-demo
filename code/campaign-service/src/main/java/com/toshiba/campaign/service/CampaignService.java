package com.toshiba.campaign.service;

import com.toshiba.campaign.model.Campaign;
import com.toshiba.campaign.repository.CampaignRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CampaignService {
    private static final Logger logger = LoggerFactory.getLogger(CampaignService.class);
    
    @Autowired
    private CampaignRepository repository;
    
    public Campaign createCampaign(String name, String description, Double discountRate,
                                   LocalDateTime startDate, LocalDateTime endDate) {
        // Bilinçli problem: Null check eksik
        // discountRate null olabilir ama kontrol edilmiyor
        if (discountRate == null) {
            logger.error("Discount rate cannot be null");
            throw new IllegalArgumentException("Discount rate cannot be null");
        }
        
        // Bilinçli problem: Kampanya çakışması kontrolü yok
        // Aynı tarihlerde başka kampanya var mı kontrol edilmiyor
        
        logger.info("Creating campaign: {}", name);
        
        Campaign campaign = new Campaign(name, description, discountRate, startDate, endDate);
        campaign = repository.save(campaign);
        
        // Bilinçli problem: discountRate null ise NullPointerException riski
        double finalDiscount = discountRate * 0.9; // Hard-coded değer, null check yok
        
        logger.info("Campaign created with discount: {}", finalDiscount);
        
        return campaign;
    }
    
    public List<Campaign> getActiveCampaigns() {
        return repository.findByStatus("ACTIVE");
    }
    
    public Campaign getCampaign(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public void triggerCampaign(Long campaignId) {
        Campaign campaign = repository.findById(campaignId).orElse(null);
        
        // Bilinçli problem: Null check eksik
        // campaign null ise NullPointerException
        if (campaign == null) {
            logger.error("Campaign not found for id: {}", campaignId);
            throw new IllegalArgumentException("Campaign not found");
        }
        logger.info("Triggering campaign: {}", campaign.getName());
        
        // SMS servisine çağrı yapılacak (sync chain - bilinçli problem)
        // Burada notification orchestrator kullanılmalı ama sync çağrı yapılıyor
    }
}
package com.toshiba.campaign.service;

import com.toshiba.campaign.model.Campaign;
import com.toshiba.campaign.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    public List<Campaign> getActiveCampaigns() {
        return campaignRepository.findAll().stream()
                .filter(Campaign::isActive)
                .collect(Collectors.toList());
    }
}

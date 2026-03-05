package com.toshiba.campaign.service;

import com.toshiba.campaign.model.Campaign;
import com.toshiba.campaign.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    public boolean deleteCampaign(Long id) {
        Campaign campaign = campaignRepository.findById(id).orElse(null);
        if (campaign != null && !campaign.isActive()) {
            campaignRepository.delete(campaign);
            return true;
        }
        return false;
    }
}

package com.toshiba.campaign.service;

import com.toshiba.campaign.model.Campaign;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CampaignService {

    public List<Campaign> getActiveCampaignsForCustomer(String customerId) {
        // Logic to retrieve active campaigns for the customer
        return List.of(); // Placeholder for actual implementation
    }
}

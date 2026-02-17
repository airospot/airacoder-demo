package com.toshiba.campaign.controller;

import com.toshiba.campaign.service.CampaignService;
import com.toshiba.campaign.model.Campaign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    @Autowired
    private CampaignService campaignService;

    @GetMapping("/active/{customerId}")
    public List<Campaign> getActiveCampaigns(@PathVariable String customerId) {
        return campaignService.getActiveCampaignsForCustomer(customerId);
    }
}

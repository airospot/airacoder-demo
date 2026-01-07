package com.toshiba.campaign.controller;

import com.toshiba.common.dto.ApiResponse;
import com.toshiba.campaign.dto.CreateCampaignRequest;
import com.toshiba.campaign.model.Campaign;
import com.toshiba.campaign.service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {
    
    @Autowired
    private CampaignService campaignService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<Campaign>> createCampaign(@RequestBody CreateCampaignRequest request) {
        // Bilinçli olarak validation eksik
        Campaign campaign = campaignService.createCampaign(
            request.getName(),
            request.getDescription(),
            request.getDiscountRate(),
            request.getStartDate(),
            request.getEndDate()
        );
        return ResponseEntity.ok(ApiResponse.success("Campaign created", campaign));
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Campaign>>> getActiveCampaigns() {
        List<Campaign> campaigns = campaignService.getActiveCampaigns();
        return ResponseEntity.ok(ApiResponse.success(campaigns));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Campaign>> getCampaign(@PathVariable Long id) {
        Campaign campaign = campaignService.getCampaign(id);
        if (campaign == null) {
            return ResponseEntity.ok(ApiResponse.error("Campaign not found"));
        }
        return ResponseEntity.ok(ApiResponse.success(campaign));
    }
    
    @PostMapping("/{id}/trigger")
    public ResponseEntity<ApiResponse<String>> triggerCampaign(@PathVariable Long id) {
        campaignService.triggerCampaign(id);
        return ResponseEntity.ok(ApiResponse.success("Campaign triggered"));
    }
}

package com.toshiba.campaign;

import java.util.List;
import java.util.stream.Collectors;

public class CampaignService {
    private List<Campaign> campaigns;

    public CampaignService(List<Campaign> campaigns) {
        this.campaigns = campaigns;
    }

    public List<Campaign> getActiveCampaigns() {
        return campaigns.stream()
                        .filter(Campaign::isActive)
                        .collect(Collectors.toList());
    }
}

class Campaign {
    private boolean active;

    public Campaign(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }
}
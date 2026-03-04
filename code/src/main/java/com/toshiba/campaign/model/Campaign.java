package com.toshiba.campaign.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "campaigns")
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    private String name;
    
    @Size(max = 500)
    private String description;
    
    @Min(0)
    private Double discountRate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    
    public enum CampaignStatus {
        ACTIVE,
        INACTIVE,
        EXPIRED
    }
    
    private CampaignStatus status;
    
    public Campaign() {
    }
    
    public Campaign(String name, String description, Double discountRate, 
                    LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.description = description;
        setDiscountRate(discountRate);
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = CampaignStatus.ACTIVE;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Double getDiscountRate() {
        return discountRate;
    }
    
    public void setDiscountRate(Double discountRate) {
        if (discountRate != null && discountRate < 0) {
            throw new IllegalArgumentException("Discount rate cannot be negative");
        }
        this.discountRate = discountRate;
    }
    
    public LocalDateTime getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    
    public LocalDateTime getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    
    public CampaignStatus getStatus() {
        return status;
    }
    
    public void setStatus(CampaignStatus status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Campaign{id=" + id + ", name='" + name + '\'' + ", description='" + description + '\'' + ", discountRate=" + discountRate + ", startDate=" + startDate + ", endDate=" + endDate + ", status=" + status + '}';
    }
}
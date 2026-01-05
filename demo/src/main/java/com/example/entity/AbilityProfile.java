package com.example.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "ability_profiles")
public class AbilityProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer leadership = 0;
    private Integer coding = 0;
    private Integer communication = 0;

    public AbilityProfile() {}

    public AbilityProfile(Integer leadership, Integer coding, Integer communication) {
        this.leadership = leadership;
        this.coding = coding;
        this.communication = communication;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getLeadership() { return leadership; }
    public void setLeadership(Integer leadership) { this.leadership = leadership; }

    public Integer getCoding() { return coding; }
    public void setCoding(Integer coding) { this.coding = coding; }

    public Integer getCommunication() { return communication; }
    public void setCommunication(Integer communication) { this.communication = communication; }

    @Transient
    public Double getOverallScore() {
        double sum = (leadership == null ? 0 : leadership) + (coding == null ? 0 : coding) + (communication == null ? 0 : communication);
        return sum / 3.0;
    }
}

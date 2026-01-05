package com.example.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String major;

    @OneToOne(cascade = CascadeType.ALL)
    private AbilityProfile abilityProfile;

    public Student() {}

    public Student(String name, String email, String major) {
        this.name = name;
        this.email = email;
        this.major = major;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public AbilityProfile getAbilityProfile() { return abilityProfile; }
    public void setAbilityProfile(AbilityProfile abilityProfile) { this.abilityProfile = abilityProfile; }
}

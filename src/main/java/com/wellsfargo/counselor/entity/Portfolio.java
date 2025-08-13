package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Portfolio {

    @Id @GeneratedValue
    private int portfolioID;

    @Column(nullable = false)
    private String creation_date;



    public String getCreation_date() {
        return creation_date;
    }

    public void setCreation_date(String creation_date) {
        this.creation_date = creation_date;
    }

    public Portfolio(int portfolioID, String creation_date) {
        this.portfolioID = portfolioID;
        this.creation_date = creation_date;
    }

    @OneToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL)
    private List<Security> securityList;

    public List<Security> getSecurityList() {
        return securityList;
    }

    public void setSecurityList(List<Security> securityList) {
        this.securityList = securityList;
    }
}

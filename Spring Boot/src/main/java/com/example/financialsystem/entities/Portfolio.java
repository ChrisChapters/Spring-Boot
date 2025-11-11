package com.example.financialsystem.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", unique = true)
    private Client client;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Investment> investments = new ArrayList<>();

    public Portfolio() { }

    /**
     * All-args constructor (excluding id which is auto-generated).
     */
    public Portfolio(Client client, List<Investment> investments) {
        this.client = client;
        if (investments != null) {
            this.investments = investments;
            for (Investment inv : this.investments) {
                inv.setPortfolio(this);
            }
        }
    }

    public Long getId() { return id; }

    public Client getClient() { return client; }
    public void setClient(Client client) {
        this.client = client;
        if (client != null && client.getPortfolio() != this) {
            client.setPortfolio(this);
        }
    }

    public List<Investment> getInvestments() { return investments; }
    public void setInvestments(List<Investment> investments) {
        this.investments = investments;
        if (this.investments != null) {
            for (Investment inv : this.investments) {
                inv.setPortfolio(this);
            }
        }
    }

    public void addInvestment(Investment inv) {
        investments.add(inv);
        inv.setPortfolio(this);
    }

    public void removeInvestment(Investment inv) {
        investments.remove(inv);
        inv.setPortfolio(null);
    }
}

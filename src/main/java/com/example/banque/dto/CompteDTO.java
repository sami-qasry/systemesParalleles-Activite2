package com.example.banque.dto;

public class CompteDTO {
    private Long id;
    private String titulaire;
    private Double solde;

    public CompteDTO() {
    }

    public CompteDTO(Long id, String titulaire, Double solde) {
        this.id = id;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public Double getSolde() {
        return solde;
    }

    public void setSolde(Double solde) {
        this.solde = solde;
    }
}

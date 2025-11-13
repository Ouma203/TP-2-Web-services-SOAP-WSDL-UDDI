package metier;

import java.util.Date;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "compte")
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {
    private int id;
    private String proprietaire;
    private double solde;

    @XmlTransient // ❌ masquée dans le WSDL
    private Date dateCreation;

    // Constructeur vide
    public Compte() {}

    // Constructeur avec paramètres
    public Compte(int id, String proprietaire, double solde, Date dateCreation) {
        this.id = id;
        this.proprietaire = proprietaire;
        this.solde = solde;
        this.dateCreation = dateCreation;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(String proprietaire) {
        this.proprietaire = proprietaire;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
}

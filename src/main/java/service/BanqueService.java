package service;

import metier.Compte;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "BanqueService")
public class BanqueService {

    @WebMethod
    public double conversion(@WebParam(name = "montant") double montant) {
        //Conversion d'euros en dinars tunisiens (1 euro = 3.3 TND)
        return montant * 3.3;
    }

    @WebMethod
    public Compte getCompte(@WebParam(name = "id") int id) {
        return new Compte(id, "Client " + id, 1000 * id, new Date());
    }

    @WebMethod
    public List<Compte> getComptes() {
        List<Compte> comptes = new ArrayList<>();
        comptes.add(new Compte(1, "Mariam", 1200, new Date()));
        comptes.add(new Compte(2, "Ahmad", 900, new Date()));
        comptes.add(new Compte(3, "Salma", 3000, new Date()));
        return comptes;
    }
}

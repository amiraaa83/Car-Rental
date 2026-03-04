package org.example.lab4_map2.util.dataTypes;

import org.example.lab4_map2.domain.Inchiriere;
import org.example.lab4_map2.domain.Masina;
import org.example.lab4_map2.repository.IRepository;

import java.util.Date;

public class Validator {
    static IRepository<Inchiriere> repositoryInchiriere;
    public static boolean isAvailable(Masina masina, Date dataInceput, Date dataSfarsit) throws Exception {
        if (dataSfarsit.before(dataInceput)) {
            return false;
//            throw new Exception("data de sfarsit trebuie sa fie dupa data de inceput");
        }
        for (Inchiriere inchiriere : repositoryInchiriere.getAll()) {
            if (inchiriere.getMasina().getId() == masina.getId() &&
                    dataInceput.before(inchiriere.getDataSfarsit()) &&
                    dataSfarsit.after(inchiriere.getDataInceput())) {
                return false;
//                throw new Exception("Masina nu este disponibila");
            }
        }
        return true;
    }

}

package services;

import entities.UniteEnseignement;
import java.util.List;

public interface UEservice {

    boolean addUE(UniteEnseignement ue);
    List<UniteEnseignement> getAllUE();
    List<UniteEnseignement> getUEBySemestre(int semestre);
    UniteEnseignement getUEByCode(int code);
    boolean deleteUE(int code);
    boolean updateUE(int code, UniteEnseignement ue);
}

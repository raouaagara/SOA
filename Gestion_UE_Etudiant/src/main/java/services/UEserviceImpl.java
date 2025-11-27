package services;

import entities.UniteEnseignement;
import java.util.ArrayList;
import java.util.List;

public class UEserviceImpl implements UEservice {

    private static List<UniteEnseignement> ueList = new ArrayList<>();


    @Override
    public boolean addUE(UniteEnseignement ue) {
        return ueList.add(ue);
    }

    @Override
    public List<UniteEnseignement> getAllUE() {
        return ueList;
    }

    @Override
    public List<UniteEnseignement> getUEBySemestre(int semestre) {
        List<UniteEnseignement> result = new ArrayList<>();
        for(UniteEnseignement ue : ueList){
            if(ue.getSemestre() == semestre)
                result.add(ue);
        }
        return result;
    }

    @Override
    public UniteEnseignement getUEByCode(int code) {
        for(UniteEnseignement ue : ueList){
            if(ue.getCode() == code)
                return ue;
        }
        return null;
    }

    @Override
    public boolean deleteUE(int code) {
        UniteEnseignement ue = getUEByCode(code);
        if(ue != null){
            ueList.remove(ue);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateUE(int code, UniteEnseignement ue) {
        for(int i = 0; i < ueList.size(); i++){
            if(ueList.get(i).getCode() == code){
                ueList.set(i, ue);
                return true;
            }
        }
        return false;
    }
}

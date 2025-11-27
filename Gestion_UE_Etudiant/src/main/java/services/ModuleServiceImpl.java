package services;

import entities.Module;
import entities.UniteEnseignement;

import java.util.ArrayList;
import java.util.List;

public class ModuleServiceImpl implements ModuleService {

    private static List<Module> modules = new ArrayList<>();

    @Override
    public boolean addModule(Module m) {
        return modules.add(m);
    }

    @Override
    public boolean deleteModule(String matricule) {
        Module found = getModuleByMatricule(matricule);
        if(found != null) {
            modules.remove(found);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateModule(String matricule, Module newValues) {
        for(int i = 0; i < modules.size(); i++){
            if(modules.get(i).getMatricule().equals(matricule)){
                modules.set(i, newValues);
                return true;
            }
        }
        return false;
    }

    @Override
    public Module getModuleByMatricule(String matricule) {
        for(Module m : modules){
            if(m.getMatricule().equals(matricule))
                return m;
        }
        return null;
    }

    @Override
    public List<Module> getAllModules() {
        return modules;
    }

    @Override
    public List<Module> getModulesByUE(int codeUE) {
        List<Module> result = new ArrayList<>();
        for(Module m : modules){
            if(m.getUniteEnseignement() != null &&
                    m.getUniteEnseignement().getCode() == codeUE){
                result.add(m);
            }
        }
        return result;
    }
}

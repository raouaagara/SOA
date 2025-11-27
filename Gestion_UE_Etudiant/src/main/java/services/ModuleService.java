package services;

import entities.Module;
import java.util.List;

public interface ModuleService {
    boolean addModule(Module m);
    boolean deleteModule(String matricule);
    boolean updateModule(String matricule, Module newValues);
    Module getModuleByMatricule(String matricule);
    List<Module> getAllModules();
    List<Module> getModulesByUE(int codeUE);
}


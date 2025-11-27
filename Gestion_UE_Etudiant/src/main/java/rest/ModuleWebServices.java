package rest;

import entities.Module;
import services.ModuleService;
import services.ModuleServiceImpl;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/modules")
public class ModuleWebServices {

    private static ModuleService ms = new ModuleServiceImpl();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addModule(Module m) {
        boolean ok = ms.addModule(m);
        if(ok) return Response.status(Response.Status.CREATED).build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Module> getAllModules() {
        return ms.getAllModules();
    }

    @GET
    @Path("/{matricule}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModule(@PathParam("matricule") String matricule) {
        Module m = ms.getModuleByMatricule(matricule);
        if(m != null) return Response.ok(m).build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{matricule}")
    public Response deleteModule(@PathParam("matricule") String matricule) {
        boolean deleted = ms.deleteModule(matricule);
        if(deleted) return Response.ok().build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{matricule}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response updateModule(@PathParam("matricule") String matricule, Module m) {
        boolean updated = ms.updateModule(matricule, m);
        if(updated) return Response.ok().build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Path("/UE")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Module> getModuleByUECode(@QueryParam("codeUE") int codeUE) {
        return ms.getModulesByUE(codeUE);
    }
}

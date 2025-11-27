package rest;

import entities.UniteEnseignement;
import services.UEserviceImpl;
import services.UEservice;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;


@Path("/UE")
public class UEwebServices {

    private static UEservice ues = new UEserviceImpl();

    @POST
    @Consumes(MediaType.APPLICATION_XML)
    public Response addUE(UniteEnseignement ue) {
        if(ues.addUE(ue))
            return Response.status(Response.Status.CREATED).build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<UniteEnseignement> getAllUE() {
        return ues.getAllUE();
    }

    @GET
    @Path("/semestre/{sem}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<UniteEnseignement> getUEBySem(@PathParam("sem") int semestre) {
        return ues.getUEBySemestre(semestre);
    }

    @GET
    @Path("/code/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public UniteEnseignement getUEByCode(@PathParam("code") int code) {
        return ues.getUEByCode(code);
    }

    @DELETE
    @Path("/{code}")
    public Response deleteUE(@PathParam("code") int code) {
        if(ues.deleteUE(code))
            return Response.ok().build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{code}")
    @Consumes(MediaType.APPLICATION_XML)
    public Response updateUE(@PathParam("code") int code, UniteEnseignement ue) {
        if(ues.updateUE(code, ue))
            return Response.ok().build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}

package webservices;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/helloWs")
public class HelloWs {

    @GET
    @Path("/hey")
    @Produces(MediaType.TEXT_PLAIN)
    public Response sayHey() {
        return Response.status(200)
                .entity("Hello World")
                .build();
    }
}

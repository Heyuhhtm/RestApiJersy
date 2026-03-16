
package com.uttam.RestApi;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("alien")
public class AlienResource {

    AlienRepo repo = new AlienRepo();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Alien> getAlien() {

        System.out.println("getAlien called");
        return repo.getAliens();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Alien createAlien(Alien a1) {

        System.out.println(a1);
        repo.create(a1);
        return a1;
    }
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Alien updateAlien(Alien a1) {

        System.out.println(a1);
        if(repo.getAlien(a1.getId()).getId()==0) {
        	repo.create(a1);
        }else{
        repo.update(a1);
        }
        return a1;
    }
    @DELETE
    @Path("alien/{id}")
    public Alien deleteAlien(@PathParam("id")int id) {
    	Alien a = repo.getAlien(id);
    	if(a.getId()!=0)
    			repo.delete(id);
    	
    	return a;
    }
}
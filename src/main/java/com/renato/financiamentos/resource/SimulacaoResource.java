package com.renato.financiamentos.resource;

import com.renato.financiamentos.model.Simulacao;
import com.renato.financiamentos.service.SimulacaoService;
import com.renato.financiamentos.dto.SimulacaoRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/simulacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class SimulacaoResource {

    @Inject
    SimulacaoService service;

    @POST
    public Response criarSimulacao(SimulacaoRequest request) {
        Simulacao simulacao = service.criarSimulacao(
                request.getValorInicial(),
                request.getTaxaJurosMensal(),
                request.getPrazoMeses()
        );
        return Response.status(Response.Status.CREATED).entity(simulacao).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarSimulacao(@PathParam("id") Long id) {
        Simulacao simulacao = service.buscarPorId(id);
        if (simulacao == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(simulacao).build();
    }
}

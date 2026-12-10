package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClientService;
import java.util.List;

@RestController @RequestMapping("/api/clients") @RequiredArgsConstructor
@Tag(name="Client")
public class ClientController {
    private final IClientService service;

    @Operation(summary="Lister : Client")
    @ApiResponse(responseCode="200", description="Succès")
    @GetMapping
    public List<Client> findAll() { return service.findAll(); }

    @Operation(summary="Consulter : Client")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) { return service.findById(id); }

    @Operation(summary="Ajouter : Client")
    @ApiResponse(responseCode="201", description="Succès")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Client create(@RequestBody Client data) { return service.create(data); }

    @Operation(summary="Modifier : Client")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody Client data) { return service.update(id, data); }

    @Operation(summary="Supprimer : Client")
    @ApiResponse(responseCode="204", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @ApiResponse(responseCode="409", description="Ressource encore liée")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}

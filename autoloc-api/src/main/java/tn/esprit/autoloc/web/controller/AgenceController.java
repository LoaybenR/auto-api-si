package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;
import java.util.List;

@RestController @RequestMapping("/api/agences") @RequiredArgsConstructor
@Tag(name="Agence")
public class AgenceController {
    private final IAgenceService service;

    @Operation(summary="Lister : Agence")
    @ApiResponse(responseCode="200", description="Succès")
    @GetMapping
    public List<Agence> findAll() { return service.findAll(); }

    @Operation(summary="Consulter : Agence")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @GetMapping("/{id}")
    public Agence findById(@PathVariable Long id) { return service.findById(id); }

    @Operation(summary="Ajouter : Agence")
    @ApiResponse(responseCode="201", description="Succès")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Agence create(@RequestBody Agence data) { return service.create(data); }

    @Operation(summary="Modifier : Agence")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{id}")
    public Agence update(@PathVariable Long id, @RequestBody Agence data) { return service.update(id, data); }

    @Operation(summary="Supprimer : Agence")
    @ApiResponse(responseCode="204", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @ApiResponse(responseCode="409", description="Ressource encore liée")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}

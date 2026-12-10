package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipementService;
import java.util.List;

@RestController @RequestMapping("/api/equipements") @RequiredArgsConstructor
@Tag(name="Equipement")
public class EquipementController {
    private final IEquipementService service;

    @Operation(summary="Lister : Equipement")
    @ApiResponse(responseCode="200", description="Succès")
    @GetMapping
    public List<Equipement> findAll() { return service.findAll(); }

    @Operation(summary="Consulter : Equipement")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @GetMapping("/{id}")
    public Equipement findById(@PathVariable Long id) { return service.findById(id); }

    @Operation(summary="Ajouter : Equipement")
    @ApiResponse(responseCode="201", description="Succès")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Equipement create(@RequestBody Equipement data) { return service.create(data); }

    @Operation(summary="Modifier : Equipement")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{id}")
    public Equipement update(@PathVariable Long id, @RequestBody Equipement data) { return service.update(id, data); }

    @Operation(summary="Supprimer : Equipement")
    @ApiResponse(responseCode="204", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @ApiResponse(responseCode="409", description="Ressource encore liée")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}

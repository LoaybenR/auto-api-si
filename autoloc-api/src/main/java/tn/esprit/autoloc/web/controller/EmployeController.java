package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;
import java.util.List;

@RestController @RequestMapping("/api/employes") @RequiredArgsConstructor
@Tag(name="Employe")
public class EmployeController {
    private final IEmployeService service;

    @Operation(summary="Lister : Employe")
    @ApiResponse(responseCode="200", description="Succès")
    @GetMapping
    public List<Employe> findAll() { return service.findAll(); }

    @Operation(summary="Consulter : Employe")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @GetMapping("/{id}")
    public Employe findById(@PathVariable Long id) { return service.findById(id); }

    @Operation(summary="Ajouter : Employe")
    @ApiResponse(responseCode="201", description="Succès")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Employe create(@RequestBody Employe data) { return service.create(data); }

    @Operation(summary="Modifier : Employe")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{id}")
    public Employe update(@PathVariable Long id, @RequestBody Employe data) { return service.update(id, data); }

    @Operation(summary="Supprimer : Employe")
    @ApiResponse(responseCode="204", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @ApiResponse(responseCode="409", description="Ressource encore liée")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }

    @Operation(summary="Affecter à une agence")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @ApiResponse(responseCode="409", description="Déjà affecté")
    @PutMapping("/{idEmploye}/agence/{idAgence}")
    public Employe affecter(@PathVariable Long idEmploye, @PathVariable Long idAgence) { return service.affecterEmploye(idEmploye, idAgence); }

    @Operation(summary="Désaffecter")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @DeleteMapping("/{idEmploye}/agence")
    public Employe desaffecter(@PathVariable Long idEmploye) { return service.desaffecterEmploye(idEmploye); }
}

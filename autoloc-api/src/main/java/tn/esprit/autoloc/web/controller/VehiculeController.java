package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import java.util.List;

@RestController @RequestMapping("/api/vehicules") @RequiredArgsConstructor
@Tag(name="Vehicule")
public class VehiculeController {
    private final IVehiculeService service;

    @Operation(summary="Lister : Vehicule")
    @ApiResponse(responseCode="200", description="Succès")
    @GetMapping
    public List<Vehicule> findAll() { return service.findAll(); }

    @Operation(summary="Consulter : Vehicule")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) { return service.findById(id); }

    @Operation(summary="Ajouter : Vehicule")
    @ApiResponse(responseCode="201", description="Succès")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Vehicule create(@RequestBody Vehicule data) { return service.create(data); }

    @Operation(summary="Modifier : Vehicule")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule data) { return service.update(id, data); }

    @Operation(summary="Supprimer : Vehicule")
    @ApiResponse(responseCode="204", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @ApiResponse(responseCode="409", description="Ressource encore liée")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }

    @Operation(summary="Affecter à une agence")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) { return service.affecterVehicule(idVehicule, idAgence); }

    @Operation(summary="Ajouter un équipement")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) { return service.affecterEquipement(idVehicule, idEquipement); }

    @Operation(summary="Retirer un équipement")
    @ApiResponse(responseCode="200", description="Succès")
    @ApiResponse(responseCode="404", description="Ressource introuvable")
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) { return service.desaffecterEquipement(idVehicule, idEquipement); }
}

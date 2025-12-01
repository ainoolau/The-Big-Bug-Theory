package API.Valorant.controller;


import API.Valorant.entity.Weapon;
import API.Valorant.service.ValorantWeaponService;
import API.Valorant.dto.ErrorMessage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/valorant/weapons")
@Tag(name = "Armas", description = "Endpoints para consulta de armas do Valorant")
public class ValorantWeaponController {

    private final ValorantWeaponService valorantWeaponService;

    public ValorantWeaponController(ValorantWeaponService valorantWeaponService) {
        this.valorantWeaponService = valorantWeaponService;
    }

    //getAllWeapons
    @Operation(summary = "Buscar todas as armas", description = "Retorna uma lista de todas as armas disponíveis no Valorant.")
    @ApiResponse(responseCode = "200", description = "Lista de armas retornada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Weapon.class)))
    @GetMapping
    public List<Weapon> getAllWeapons(){
        return valorantWeaponService.getAllWeapons();
    }

    //DOCUMENTAÇÃO - BUSCAR ARMA POR UUID - task  S05T08
    @Operation(
            summary = "Buscar arma por UUID",
            description = "Retorna os detalhes de uma arma do Valorant a partir do seu UUID.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Arma encontrada com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = Weapon.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Arma não encontrada",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorMessage.class)
                            )
                    )
            }
    )

    //getWeaponByUuid
    @GetMapping("/{uuid}")
    public Weapon getWeaponByID(@PathVariable String uuid){
        return valorantWeaponService.getWeaponByUuid(uuid);
    }
}
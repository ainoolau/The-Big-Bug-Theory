package API.Valorant.controller;


import API.Valorant.entity.Weapon;
import API.Valorant.service.ValorantWeaponService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/valorant/weapons")
public class ValorantWeaponController {

    private ValorantWeaponService valorantWeaponService;

    //getAllWeapons
    @GetMapping
    public List<Weapon> getAllWeapons(){
        return valorantWeaponService.getAllWeapons();
    }

    //getWeaponByUuid
    @GetMapping("/{uuid}")
    public Weapon getWeaponByID(@PathVariable String uuid){
        return valorantWeaponService.getWeaponByUuid(uuid);
    }
}

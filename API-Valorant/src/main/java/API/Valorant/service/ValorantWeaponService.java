package API.Valorant.service;

import API.Valorant.entity.Weapon;
import API.Valorant.model.AllWeaponsDataModel;
import API.Valorant.model.WeaponDataModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ValorantWeaponService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${valorant.api.url.base}")
    private String baseUrl;

    public List<Weapon> getAllWeapons() {
        String url = baseUrl + "/weapons";
        AllWeaponsDataModel response = restTemplate.getForObject(url, AllWeaponsDataModel.class);
        return response.getData();
    }

    public Weapon getWeaponByUuid(String uuid) {
        String url = baseUrl + "/weapons/" + uuid;
        try {
            WeaponDataModel response = restTemplate.getForObject(url, WeaponDataModel.class);
            if (response != null) {
                return response.getData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }




}

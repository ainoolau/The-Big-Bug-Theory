package API.Valorant.repository;

import API.Valorant.entity.Weapon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WeaponRepository extends JpaRepository<Weapon, UUID> {
}


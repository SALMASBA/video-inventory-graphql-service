package ma.xproce.inventory_service.Repositories;

import ma.xproce.inventory_service.entities.Creator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreatorRepository extends JpaRepository<Creator, Long> {
}
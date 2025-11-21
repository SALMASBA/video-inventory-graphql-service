package ma.xproce.inventory_service.Repositories;


import ma.xproce.inventory_service.entities.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
}

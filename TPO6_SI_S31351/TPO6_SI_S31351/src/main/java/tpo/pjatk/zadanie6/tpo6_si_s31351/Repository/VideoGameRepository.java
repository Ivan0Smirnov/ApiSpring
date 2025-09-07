package tpo.pjatk.zadanie6.tpo6_si_s31351.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Model.VideoGame;

@Repository
public interface VideoGameRepository extends JpaRepository<VideoGame, Integer> {

}

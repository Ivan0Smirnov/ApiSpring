package tpo.pjatk.zadanie6.tpo6_si_s31351;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Model.VideoGame;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Repository.VideoGameRepository;

@Component
public class DataInitiliazer {

    @Autowired
    private VideoGameRepository repo;

    @PostConstruct
    public void init() {
        if (repo.count() == 0) {
            repo.save(new VideoGame("The Witcher 3", "RPG", "Completed", 10));
            repo.save(new VideoGame("Cyberpunk 2077", "RPG", "In Progress", 7));
            repo.save(new VideoGame("Minecraft", "Sandbox", "Completed", 9));
            repo.save(new VideoGame("Among Us", "Party", "Completed", 8));
            repo.save(new VideoGame("Doom Eternal", "FPS", "Completed", 9));
            repo.save(new VideoGame("Stardew Valley", "Simulation", "Completed", 9));
            repo.save(new VideoGame("Hades", "Roguelike", "Completed", 10));
            repo.save(new VideoGame("Valorant", "FPS", "Playing", 0));
            repo.save(new VideoGame("FIFA 23", "Sports", "Completed", 7));
            repo.save(new VideoGame("Celeste", "Platformer", "Completed", 9));
        }
    }
}

package tpo.pjatk.zadanie6.tpo6_si_s31351.Controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Model.VideoGame;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Services.VideoService;

import java.util.List;


@RestController
@RequestMapping("/data")
public class VideoGameController {

    @Autowired
    private VideoService videoService;

    @GetMapping("/{id}")
    public ResponseEntity<VideoGame> getById(@PathVariable int id) {
        return videoService.getVideoGameById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<VideoGame> get(@RequestParam(required = false) String sort){
        return videoService.getSortedVideoGames(sort);
    }
    @PostMapping
    public VideoGame create(@RequestBody VideoGame videoGame){
        return videoService.postVideoGame(videoGame);
    }
    @PutMapping("/{id}")
    public VideoGame update(@PathVariable int id, @RequestBody VideoGame videoGame){
        return videoService.putVideoGame(id, videoGame);

    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id){
        videoService.deleteVideoGame(id);
    }

}

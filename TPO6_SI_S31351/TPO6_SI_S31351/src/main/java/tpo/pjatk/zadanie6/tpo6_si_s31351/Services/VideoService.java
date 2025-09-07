package tpo.pjatk.zadanie6.tpo6_si_s31351.Services;


import org.springframework.stereotype.Service;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Model.VideoGame;
import tpo.pjatk.zadanie6.tpo6_si_s31351.Repository.VideoGameRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service

public class VideoService {
    VideoGameRepository repo;
    public VideoService(VideoGameRepository repo){
        this.repo = repo;
    }
    public List<VideoGame> getAllVideoGames(){
        return repo.findAll();
    }
    public VideoGame postVideoGame(VideoGame videoGame){
        return repo.save(videoGame);
    }
    public VideoGame putVideoGame(int id, VideoGame videoGame){
        videoGame.setId(id);
        return repo.save(videoGame);
    }
    public void deleteVideoGame(int id){
        repo.deleteById(id);
        System.out.println("VideoGame with id: " + id + " was deleted");

    }
    public Optional<VideoGame> getVideoGameById(int id){
        return repo.findById(id);
    }
    public List<VideoGame> getSortedVideoGames(String sort){
        List<VideoGame> getVideoGames = getAllVideoGames();
        if(sort == null || sort.isEmpty()){
            return getVideoGames;
        }
        String poCzymSortowac = sort.split(":")[0];
        String jakSortowac = sort.split(":")[1].equals("asc") ? "asc" : "desc";

        Comparator<VideoGame> comparator;
        if(poCzymSortowac.equals("id")){
            comparator = Comparator.comparing(VideoGame::getId);
        }
        else if(poCzymSortowac.equals("name")){
            comparator = Comparator.comparing(VideoGame::getName, String.CASE_INSENSITIVE_ORDER);
        }
        else if(poCzymSortowac.equals("genre")){
            comparator = Comparator.comparing(VideoGame::getGenre, String.CASE_INSENSITIVE_ORDER);
        }
        else if(poCzymSortowac.equals("status")){
            comparator = Comparator.comparing(VideoGame::getStatus, String.CASE_INSENSITIVE_ORDER);
        }
        else if(poCzymSortowac.equals("rating")){
            comparator = Comparator.comparing(VideoGame::getRating);
        }
        else{
            return getVideoGames;
        }
        if("desc".equals(jakSortowac)){
            comparator = comparator.reversed();
        }
        getVideoGames.sort(comparator);
        return getVideoGames;
    }

}


package tpo.pjatk.zadanie6.tpo6_si_s31351.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@Entity
public class VideoGame {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String genre;
    private String status; //Playing, In progress, Completed, Planned
    private int rating; //0-10

    public VideoGame( String name, String genre, String status, int rating){
        this.name = name;
        this.genre = genre;
        this.status = status;
        this.rating = rating;
    }
}

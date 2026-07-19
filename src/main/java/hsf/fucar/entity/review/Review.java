package hsf.fucar.entity.review;

import hsf.fucar.entity.rental.CarRental;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Review")
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Review{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer reviewID;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CarRenID", nullable = false)
    private CarRental carRental;

    @Column(name = "ReviewStar",  nullable = false)
    private int reviewStar;

    @Column(name = "Comment",   nullable = false, length = 500)
    private String comment;
}


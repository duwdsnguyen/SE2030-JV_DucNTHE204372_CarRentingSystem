package hsf.fucar.service;

import hsf.fucar.entity.review.Review;

import java.util.Optional;

public interface ReviewService {
    Optional<Review> findById(Integer id);

    Optional<Review> findByCarRentalId(Integer carRenId);

    Review save(Review review);

    void deleteById(Integer id);
}

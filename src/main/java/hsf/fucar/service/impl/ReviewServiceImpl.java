package hsf.fucar.service.impl;

import hsf.fucar.entity.review.Review;
import hsf.fucar.repository.ReviewRepository;
import hsf.fucar.service.ReviewService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class ReviewServiceImpl implements ReviewService {
    private final ReviewRepository reviewRepository;

    @Override
    public Optional<Review> findById(Integer id) {
        return reviewRepository.findById(id);
    }

    @Override
    public Optional<Review> findByCarRentalId(Integer carRenId) {
        return reviewRepository.findByCarRentalCarRenId(carRenId);
    }

    @Override
    public Review save(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public void deleteById(Integer id) {
        reviewRepository.deleteById(id);
    }
}

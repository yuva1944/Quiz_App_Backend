package com.nirmaan.pro.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.nirmaan.pro.Entity.QuizEntity;
@Repository
public interface QuizRepository extends JpaRepository<QuizEntity, Integer> {

}

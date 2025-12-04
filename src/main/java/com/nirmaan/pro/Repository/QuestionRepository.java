package com.nirmaan.pro.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.nirmaan.pro.Entity.QuestionEntity;
@Repository
public interface QuestionRepository extends JpaRepository<QuestionEntity, Integer> {

}

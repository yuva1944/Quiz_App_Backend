package com.nirmaan.pro.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nirmaan.pro.Entity.QuizEntity;
import com.nirmaan.pro.Repository.QuizRepository;

@Service
public class QuizService {
	@Autowired
	public QuizRepository qzr;
	
	public QuizEntity createNewQuiz(QuizEntity qz) {
		return qzr.save(qz);
	}
	public QuizEntity getExisting(int qzid) {
		return qzr.findById(qzid).get();
	}
	public List<QuizEntity>getAllQuiz(){
		return qzr.findAll();
	}
	

}

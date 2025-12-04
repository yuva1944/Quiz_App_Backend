package com.nirmaan.pro.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nirmaan.pro.Entity.QuizEntity;
import com.nirmaan.pro.Service.QuizService;

@RestController 
@RequestMapping("QuizApplication")
public class QuizController {
	@Autowired
	public QuizService qzs;

	@PostMapping("create")
	public QuizEntity postMapp(@RequestBody QuizEntity qz) {
		return qzs.createNewQuiz(qz);
	}

	@GetMapping("{qzid}")
	public QuizEntity getMapping(@PathVariable int qzid) {
		return qzs.getExisting(qzid);
	}

	@GetMapping("All")
	public List<QuizEntity> getMethodName() {
		return qzs.getAllQuiz();
	}

}

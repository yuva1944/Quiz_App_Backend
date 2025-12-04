package com.nirmaan.pro.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "tbl_Option")
@Data
public class OptionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int optionid;
	private String optiontext;
	private boolean correct;

	@ManyToOne
	@JsonBackReference
	private QuestionEntity question;

}

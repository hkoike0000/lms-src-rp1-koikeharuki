package jp.co.sss.training.q3_2_extra;

import lombok.Data;

@Data
public class Book3_2 {
	private Integer id;
	private String title;
	private String author;
	private String status; // AVAILABLE or LENT
}

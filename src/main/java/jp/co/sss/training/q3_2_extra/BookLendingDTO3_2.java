package jp.co.sss.training.q3_2_extra;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BookLendingDTO3_2 {
	private Integer id;
	private String title;
	private String author;
	private String status;
	private String borrowerName;
	private LocalDate dueDate; // 追加: JSで判定するために画面に渡す
}

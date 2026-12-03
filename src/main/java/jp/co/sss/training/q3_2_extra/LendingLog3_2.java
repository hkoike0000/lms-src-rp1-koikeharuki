package jp.co.sss.training.q3_2_extra;

import java.time.LocalDate;

import lombok.Data;

@Data
public class LendingLog3_2 {
	private Integer id;
	private Integer bookId;
	private String borrowerName;
	private LocalDate lendingDate;
	private LocalDate returnDate;
	private LocalDate dueDate; // 返却予定日
}

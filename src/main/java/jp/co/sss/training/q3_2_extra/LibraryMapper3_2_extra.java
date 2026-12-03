package jp.co.sss.training.q3_2_extra;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LibraryMapper3_2_extra {
	// 一覧取得 (本と、現在貸出中のログを結合)
	List<BookLendingDTO3_2> selectAllBooks();

	// 本のステータス更新 (貸出中 or 貸出可 に変更)
	void updateBookStatus(Integer id, String status);

	// 貸出ログの挿入 (貸出時)
	void insertLendingLog(LendingLog3_2 log);

	// 貸出ログの更新 (返却時: 返却日を入れる)
	void updateReturnDate(Integer bookId);
}

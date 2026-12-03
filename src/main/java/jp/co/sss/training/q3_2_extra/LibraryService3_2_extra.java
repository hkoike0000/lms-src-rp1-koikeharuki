package jp.co.sss.training.q3_2_extra;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LibraryService3_2_extra {

	@Autowired
	private LibraryMapper3_2_extra libraryMapper;

	public List<BookLendingDTO3_2> getBookList() {
		return libraryMapper.selectAllBooks();
	}

	@Transactional
	public void lendBook(Integer bookId, String borrowerName) {
		// 1. ステータス更新
		libraryMapper.updateBookStatus(bookId, "LENT");

		// 2. ログ登録 (返却予定日の計算)
		LendingLog3_2 log = new LendingLog3_2();
		log.setBookId(bookId);
		log.setBorrowerName(borrowerName);

		LocalDate now = LocalDate.now();
		log.setLendingDate(now);
		log.setDueDate(now.plusWeeks(1)); // 【追加】1週間後を設定

		libraryMapper.insertLendingLog(log);
	}

	@Transactional
	public void returnBook(Integer bookId) {
		libraryMapper.updateBookStatus(bookId, "AVAILABLE");
		libraryMapper.updateReturnDate(bookId);
	}
}
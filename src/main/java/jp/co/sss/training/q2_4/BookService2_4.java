package jp.co.sss.training.q2_4;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService2_4 {
	@Autowired
	private BookMapper2_4 bookMapper;

	public List<BookDisplayDTO> searchBooks(String keyword) {

		List<BookDisplayDTO> bookList = bookMapper.findByKeyword(keyword);

		return bookList;
	}
}
package jp.co.sss.training.q3_2_extra;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/q3-2-extra")
public class LibraryController3_2_extra {

	@Autowired
	private LibraryService3_2_extra libraryService;

	// 一覧画面
	@GetMapping("/index")
	public String index(Model model) {
		List<BookLendingDTO3_2> list = libraryService.getBookList();
		model.addAttribute("bookList", list);
		return "q3-2-extra/index";
	}

	// 貸出処理 (POST)
	@PostMapping("/lend")
	public String lend(Integer bookId, String borrowerName) {
		libraryService.lendBook(bookId, borrowerName);
		return "redirect:/q3-2-extra/index";
	}

	// 返却処理 (POST)
	@PostMapping("/return")
	public String returnBook(Integer bookId) {
		libraryService.returnBook(bookId);
		return "redirect:/q3-2-extra/index";
	}
}

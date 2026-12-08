package jp.co.sss.training.q2_3;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class BookSearchController {

	@Autowired
	private BookMapper2_3 bookMapper2_3;

	@RequestMapping(path = "/q2-3/index", method = RequestMethod.GET)
	public String index(
			String keyword,
			Model model) {

		List<Book2_3> list = bookMapper2_3.findByKeyword(keyword);

		model.addAttribute("bookList", list);
		model.addAttribute("keyword", keyword);

		return "q2-3/index";
	}
}
package jp.co.sss.training.q2_1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class BookController2_1 {

	@Autowired
	private BookMapper2_1 bookMapper;

	@RequestMapping(path = "/q2-1/index", method = RequestMethod.GET)
	public String index(Model model) {

		List<Book> bookList = bookMapper.findAll();

		model.addAttribute("bookList", bookList);
		model.addAttribute("bookForm", new Book());

		return "q2-1/index";
	}

	@RequestMapping(path = "/q2-1/insert", method = RequestMethod.POST)
	public String insert(@ModelAttribute Book book) {

		bookMapper.insert(book);

		return "redirect:/q2-1/index";
	}
}
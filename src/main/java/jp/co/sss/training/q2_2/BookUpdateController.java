package jp.co.sss.training.q2_2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class BookUpdateController {
	@Autowired
	private BookMapper2_2 bookMapper;

	@RequestMapping(path = "/q2-2/index", method = RequestMethod.GET)
	public String index(Model model) {

		List<Book> bookList = bookMapper.findAll();

		model.addAttribute("bookList", bookList);

		return "q2-2/index";
	}

	@RequestMapping(path = "/q2-2/edit/{id}", method = RequestMethod.GET)
	public String edit(@PathVariable("id") Integer id, Model model) {

		Book book = bookMapper.findById(id);

		model.addAttribute("bookForm", book);

		return "q2-2/edit";
	}
	
	@RequestMapping(path = "/q2-2/update", method = RequestMethod.POST)
	public String update(@ModelAttribute Book bookForm) {
		
		bookMapper.update(bookForm);
		
		return "redirect:/q2-2/index";
	}

}

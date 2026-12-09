package jp.co.sss.training.q3_1;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class BookValidationController {

	@Autowired
	private BookMapper3_1 bookMapper;

	@RequestMapping(path ="/q3-1/index",method = RequestMethod.GET)
	public String index(Model model) {
		
		List<Book3_1> bookList = bookMapper.findAll();
		model.addAttribute("bookList", bookList);

		if (!model.containsAttribute("bookForm")) {
			model.addAttribute("bookForm", new BookForm3_1());
		}

		return "q3-1/index";
	}

	@RequestMapping(path ="/q3-1/add",method = RequestMethod.POST)
	public String add(
			@Validated @ModelAttribute("bookForm") BookForm3_1 bookForm,
			BindingResult result,
			Model model) {
		
		if (result.hasErrors()) {
			List<Book3_1> bookList = bookMapper.findAll();
			model.addAttribute("bookList", bookList);

			return "q3-1/index";
		}

		Book3_1 book = new Book3_1();
		BeanUtils.copyProperties(bookForm, book); 

		bookMapper.insert(book);

		return "redirect:/q3-1/index";
	}

}
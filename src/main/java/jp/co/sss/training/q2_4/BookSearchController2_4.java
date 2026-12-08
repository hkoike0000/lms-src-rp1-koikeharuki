package jp.co.sss.training.q2_4;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class BookSearchController2_4 {
	
	@Autowired
    private BookService2_4 bookService;

    @RequestMapping(path = "/2-4/index", method = RequestMethod.GET)
    public String index(String keyword, Model model) {


        List<BookDisplayDTO> bookList = bookService.searchBooks(keyword);

        model.addAttribute("bookList", bookList);
        model.addAttribute("keyword", keyword);

        return "q2-4/index";
    }
}
}

package jp.co.sss.training.q1_2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class MethodTestController {
	@RequestMapping(path="/q1-2/index", method=RequestMethod.GET)
	public String showForm() {
		return "/q1-2/index";
	}
	
	@RequestMapping(path="q1-2/do-get", method=RequestMethod.GET)
	public String doGet(String inputText,Model model) {
		model.addAttribute("receivedValue", inputText);
		return "q1-2/result-get";
	}
	
	@RequestMapping(path="q1-2/do-post", method=RequestMethod.POST)
	public String doPost(String inputText,Model model) {
		model.addAttribute("receivedValue", inputText);
		return "q1-2/result-post";
	}
}

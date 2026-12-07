package jp.co.sss.training.q1_4;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

@Controller
public class ScopeTestController {
	@RequestMapping(path = "/q1-4/index", method = RequestMethod.GET)
	public String index() {
		return "q1-4/index";
	}

	@RequestMapping(path = "/q1-4/register", method = RequestMethod.POST)
	public String register(@RequestParam() String inputString, HttpSession session,
			RedirectAttributes redirectAttributes, Model model) {
		model.addAttribute("reqScope", inputString + " (Request)");
		redirectAttributes.addFlashAttribute("flashScope", inputString + " (Flash)");
		session.setAttribute("sesScope", inputString + " (Session)");
		return "redirect:/q1-4/result";
	}
	
	@RequestMapping(path = "/q1-4/result", method = RequestMethod.GET)
	public String result() {
		return "q1-4/result";
	}
}

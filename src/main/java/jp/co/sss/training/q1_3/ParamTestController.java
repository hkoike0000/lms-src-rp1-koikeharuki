package jp.co.sss.training.q1_3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class ParamTestController {
	@RequestMapping(path = "/q1-3/index", method = RequestMethod.GET)
	public String index() {
		return "q1-3/index";
	}

	@RequestMapping(path = "/q1-3/query-string", method = RequestMethod.GET)
	public String byQueryString(String id, Model model) {
		model.addAttribute("receivedId", id);
		return "q1-3/result-query";
	}

	@RequestMapping(path = "/q1-3/path-variable/{id}", method = RequestMethod.GET)
	public String byPathVariable(@PathVariable("id") String id, Model model) {
		model.addAttribute("receivedId", id);
		return "q1-3/result-path";
	}
	
	@RequestMapping(path = "/q1-3/form-binding", method = RequestMethod.POST)
	public String byForm(@ModelAttribute UserInfoForm form, Model model) {
		model.addAttribute("receivedId",form.getId());
		model.addAttribute("receivedMail",form.getMail());
		model.addAttribute("receivedPassword",form.getPassword());
		return "q1-3/result-form";
	}

}

package jp.co.sss.training.q1_1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ViewTransitionController {
	@RequestMapping("/q1-1/index")
	public String showIndex() {
		return "q1-1/index";
	}
}

package jp.co.sss.training.q1_4;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class ScopeTestController {
	@RequestMapping(path = "/q1-4index", method = RequestMethod.GET)
	public String index() {
		return "q1-4/index";
	}
}

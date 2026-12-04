package jp.co.sss.training.q1_3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ParamTestController {
	@RequestMapping("/q1-3/index")
	public String index() {
		return "q1-3/index";
	}

}

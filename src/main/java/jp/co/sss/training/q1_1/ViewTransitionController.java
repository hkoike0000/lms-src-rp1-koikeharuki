package jp.co.sss.training.q1_1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ViewTransitionController {
	@RequestMapping("/q1-1/index")
	public String showIndex() {
		return "q1-1/index";
	}

	@RequestMapping("/q1-1/do-forward")
	public String doForward() {
		return "forward:/q1-1/forward-dest";
	}

	@RequestMapping("/q1-1/forward-dest")
	public String showForwardDest() {
		return "q1-1/forward";
	}

	@RequestMapping("/q1-1/do-redirect")
	public String doRedirect() {
		return "redirect:/q1-1/redirect-dest";
	}

	@RequestMapping("/q1-1/redirect-dest")
	public String showRedirectDest() {
		return "q1-1/redirect";
	}
}

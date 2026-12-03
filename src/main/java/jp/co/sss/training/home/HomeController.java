package jp.co.sss.training.home;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/")
	public String home() {
		// src/main/resources/templates/home.html を表示
		return "home";
	}
}
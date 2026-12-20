package com.geomrp.web.homepage.api;

import java.time.Year;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class MainSiteController {

	private final String serverName;

	public MainSiteController(@Value("${SERVER_NAME:localhost}") String serverName) {
		this.serverName = serverName;
	}

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("liveSiteUrl", "https://live." + serverName + "/");
		return "main/index";
	}

	@GetMapping({"/about", "/about/"})
	public String about() {
		return "main/about";
	}

	@ModelAttribute("currentYear")
	public int currentYear() {
		return Year.now().getValue();
	}
}

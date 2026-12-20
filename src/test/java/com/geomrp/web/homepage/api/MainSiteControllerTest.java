package com.geomrp.web.homepage.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

class MainSiteControllerTest {

	@Test
	void aboutPageSelectsThymeleafView() {
		MainSiteController controller = new MainSiteController("example.org");

		assertEquals("main/about", controller.about());
	}

	@Test
	void viewsAndStaticStylesheetArePackagedAsResources() {
		assertNotNull(getClass().getResource("/templates/main/index.html"));
		assertNotNull(getClass().getResource("/templates/main/about.html"));
		assertNotNull(getClass().getResource("/templates/fragments/site.html"));
		assertNotNull(getClass().getResource("/static/css/main/style.css"));
	}

	@Test
	void homepageRetainsBothLiveMapLinks() throws IOException {
		String homepage;
		try (var input = getClass().getResourceAsStream("/templates/main/index.html")) {
			assertNotNull(input);
			homepage = new String(input.readAllBytes(), StandardCharsets.UTF_8);
		}

		assertEquals(2, homepage.split("View Live", -1).length - 1);
	}

	@Test
	void homepageBuildsLiveSubdomainUrlFromConfiguredServerName() {
		MainSiteController controller = new MainSiteController("example.org");
		ExtendedModelMap model = new ExtendedModelMap();

		assertEquals("main/index", controller.home(model));
		assertEquals("https://live.example.org/", model.getAttribute("liveSiteUrl"));
	}
}

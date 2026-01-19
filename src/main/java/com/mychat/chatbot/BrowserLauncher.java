package com.mychat.chatbot;
import java.awt.Desktop;
import java.net.URI;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class BrowserLauncher implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		if (Desktop.isDesktopSupported()) {
			Desktop.getDesktop().browse(new URI("http://localhost:8080/"));
		}
	}
}

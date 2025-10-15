package com.example.SpDemo.Controller;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 

@RestController
@RequestMapping("/geo")

public class ProductController {
	@GetMapping("/location")
	public Map<String,String> getCoordinates() {
		Map<String, String>loc=new HashMap<>();
		loc.putAll(Map.of( 
				  "ip", "161.185.160.93",
				  "city", "New York City",
				  "region", "New York",
				  "country", "US",
				  "loc", "40.7143,-74.0060",
				  "org", "AS22252 The City of New York",
				  "postal", "10001",
				  "timezone", "America/New_York",
				  "readme", "https://ipinfo.io/missingauth"
				));
		return null;

	}

}

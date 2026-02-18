package com.ait.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ait.controller.service.HuggingFaceService;

@RestController
@RequestMapping("/api3")
public class AIController {

	@Autowired
	private HuggingFaceService service;


    @GetMapping("/{prompt}")
    public String generate(@PathVariable String prompt) {
        return service.generate(prompt);
    }
	
}

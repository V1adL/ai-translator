package com.project.ai_translator.controller;

import com.project.ai_translator.service.TranslationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TranslationController {
    @Autowired
    private TranslationService translationService;
    @GetMapping("/")
    public String showMainPage(){
        return "index";
    }

    @PostMapping("/translate")
    public String translate(
            @RequestParam("textToTranslate") String text,
            Model model
    ) {

        if (text == null || text.trim().isEmpty()) {
            return "index";
        }

        String aiResponse = translationService.translate(text);

        model.addAttribute("translationResponse", aiResponse);

        return "index";
    }
}

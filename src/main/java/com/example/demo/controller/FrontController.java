package com.example.demo.controller;


import com.example.demo.entity.Items;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Controller
@Slf4j
public class FrontController {


    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @GetMapping("/login")
    public String login(HttpServletRequest request, HttpServletResponse response, Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
            return "login";
        }
        return showForm(request, response, model);
    }


    @GetMapping("/form")
    public String showForm(HttpServletRequest request, HttpServletResponse response, Model model) {

        Items items = new Items();
        model.addAttribute("items", items);

        List<String> listExtentions = Arrays.asList("Cooking", "Movies", "Olympics",
                "Palestine Content","Series","Short Movies","Tv Shows");
        model.addAttribute("listExtentions", listExtentions);
        return "form";
    }

    @GetMapping("/encodingProgress")
    public String encodingProgress(HttpServletRequest request, HttpServletResponse response, Model model) {

        String id = request.getParameter("id");

        return "encodingProgress";
    }

    @PostMapping("/encode")
    public String submitForm(@ModelAttribute("items") Items item , Model model, HttpServletRequest request, HttpServletResponse response) throws InterruptedException {



        model.addAttribute("items", item);
        return encodingProgress(request, response, model);

    }


    @GetMapping("/logout")
    public String logout() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        authentication.setAuthenticated(false);

        return "login";
    }

    @GetMapping("/")
    public String baseNotification(HttpServletRequest request, HttpServletResponse response, Model model) {

        return showForm(request, response, model);
    }

    @GetMapping("")
    public String dNotification(HttpServletRequest request, HttpServletResponse response, Model model) {

        return showForm(request, response, model);
    }


}

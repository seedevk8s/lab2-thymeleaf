package com.example.lab2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class Lab2Controller {
    @GetMapping("/") public String home() { return "home"; }

    // STEP1: 기본 Props = model.addAttribute → th:text
    @GetMapping("/step1")
    public String step1(Model model) {
        model.addAttribute("name", "김철수");
        model.addAttribute("email", "kim@test.com");
        model.addAttribute("role", "Frontend Developer");
        return "step1";
    }

    // STEP2: 리스트+조건부 = th:each + th:if
    @GetMapping("/step2")
    public String step2(Model model) {
        List<Map<String,Object>> users = new ArrayList<>();
        users.add(Map.of("id",1,"name","김철수","email","kim@test.com","active",true));
        users.add(Map.of("id",2,"name","이영희","email","lee@test.com","active",false));
        users.add(Map.of("id",3,"name","박민준","email","park@test.com","active",true));
        model.addAttribute("users", users);
        return "step2";
    }

    // STEP3: Children = th:fragment 재사용
    @GetMapping("/step3")
    public String step3(Model model) {
        List<Map<String,Object>> activeUsers = List.of(
                Map.of("name","김철수","email","kim@test.com","role","Frontend","active",true),
                Map.of("name","박민준","email","park@test.com","role","Full Stack","active",true)
        );
        List<Map<String,Object>> inactiveUsers = List.of(
                Map.of("name","이영희","email","lee@test.com","role","Backend","active",false)
        );
        model.addAttribute("activeUsers", activeUsers);
        model.addAttribute("inactiveUsers", inactiveUsers);
        return "step3";
    }
}

package com.aster.langchain4j.controller;

import com.aster.langchain4j.service.CareerCoach;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class CareerController {

    private final CareerCoach careerCoach;

    public CareerController(CareerCoach careerCoach) {
        this.careerCoach = careerCoach;
    }

    @GetMapping("/coach")
    public String coach(@RequestParam String question) {
        // 传入当前时间，替换提示词中的 {{current_date}} 占位符
        return careerCoach.coach(question, LocalDate.now().toString());
    }
}

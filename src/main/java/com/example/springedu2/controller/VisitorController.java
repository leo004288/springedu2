package com.example.springedu2.controller;

import com.example.springedu2.VisitorRepository;
import com.example.springedu2.entity.Visitor;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class VisitorController {

    @Autowired
    private VisitorRepository visitorRepository;

    @GetMapping("/vlist")
    public ModelAndView vlist() {

        return null;
    }

    @GetMapping("/vsearch")
    public ModelAndView vsearch() {

        return null;
    }

    // @Valid : form 에서 넘어온 자료를 @Entity에 있는
    // 설정(@ID, @NotBlank, @Column(nullable=false))과 비교해 입력
    @PostMapping("/vinsert")
    @Transactional
    public String vinsert(
            @Valid Visitor visitor, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {

        System.out.println("visitor:" + visitor);
        System.out.println("bindingResult:" + bindingResult);

        if (bindingResult.hasErrors()){
            model.addAttribute("msg", "이름과 내용을 모두 입력");
            return "visitorView";  // visitorView.html
        }

        visitorRepository.save(visitor);  // entity 객체를 사용해야함

        return "redirect:/vlist";
    }

}

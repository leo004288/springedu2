package com.example.springedu2.controller;

import com.example.springedu2.VisitorRepository;
import com.example.springedu2.entity.Visitor;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class VisitorController {

    // 1.  @Autowired 이용 생성자 주입
    // @Autowired
    // private VisitorRepository visitorRepository;

    // 2. 생성자 주입(최근 방식)
    // private VisitorRepository visitorRepository;
    // public VisitorController(VisitorRepository visitorRepository) {
    //     this.visitorRepository = visitorRepository;
    // }

    // 3. 생성자 주입 다른방법
    // @RequiredArgsConstructor 필수 : lombok 필수
    private final VisitorRepository visitorRepository;

    // 방명록 조회
    @GetMapping("/vlist")
    public ModelAndView vlist() {
        List<Visitor> visitors = visitorRepository.findAll();
        return visitorView(visitors, null);
    }

    private ModelAndView visitorView(List<Visitor> visitors, String buttonText) {
        ModelAndView mv = new ModelAndView("visitorView");
        // mv.setViewName("visitorView");  // visitorView.html(Model 사용) - thymeleaf
        if(visitors.isEmpty()){
            mv.addObject("msg", "조회된 결과가 없습니다");
        } else {
            mv.addObject("vList", visitors);
        }
        if(buttonText != null) {
            mv.addObject("buttonText", buttonText);
        }
        return mv;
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

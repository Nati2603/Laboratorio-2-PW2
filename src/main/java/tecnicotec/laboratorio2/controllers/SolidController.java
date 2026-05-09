package tecnicotec.laboratorio2.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SolidController {

    @GetMapping("/s")
    public String singleResponsability(Model model){
        model.addAttribute("principle", "s");
        return "solidTemplate";
    }

    @GetMapping("/o")
    public String openClosed(Model model){
        model.addAttribute("principle", "o");
        return "solidTemplate";
    }

    @GetMapping("/l")
    public String liskovSubstitution(Model model){
        model.addAttribute("principle", "l");
        return "solidTemplate";
    }

    @GetMapping("/i")
    public String interfaceSegretation(Model model){
        model.addAttribute("principle", "i");
        return "solidTemplate";
    }

    @GetMapping("/d")
    public String dependencyInversion(Model model){
        model.addAttribute("principle", "d");
        return "solidTemplate";
    }
}

package com.ayush;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("software-engineers")
@Component
public class SWController {
    public List<SW> getEngineers(){
        return List.of(
                new SW(
                        1,
                        "Ayush Singh",
                        "JavaScript, Java, React.js, Node.js, Python"
                ),
                new SW(
                        2,
                        "Shrey Gupta",
                        "Kotlin"
                )

        );
    }
    @Autowired
    @Qualifier("desktop")
    private Computer computer;
//    public SWController(Laptop laptop) {
//        this.laptop = laptop;
//    }

    public void printDetails(){
        computer.compile();
        List <SW> sws = getEngineers();
        System.out.println(sws.toString());
    }
}

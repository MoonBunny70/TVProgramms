
package ru.university.sidelnikov_d_a.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ru.university.sidelnikov_d_a.service.ProgramService;
import ru.university.sidelnikov_d_a.service.ChannelService;
import ru.university.sidelnikov_d_a.service.GenreService;

@Controller
public class WebController {

    private final ProgramService programService;
    private final ChannelService channelService;
    private final GenreService genreService;

    public WebController(
            ProgramService programService,
            ChannelService channelService,
            GenreService genreService
    ) {
        this.programService = programService;
        this.channelService = channelService;
        this.genreService = genreService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "programCount",
                programService.getAll().size()
        );

        model.addAttribute(
                "channelCount",
                channelService.getAll().size()
        );

        model.addAttribute(
                "genreCount",
                genreService.getAll().size()
        );

        return "index";
    }
}

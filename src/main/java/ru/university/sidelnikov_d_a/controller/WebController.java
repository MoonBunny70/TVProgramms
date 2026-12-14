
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


    @GetMapping("/programs")
    public String programs(Model model) {
        model.addAttribute("programs", programService.getAll());
        return "programs";
    }

    @GetMapping("/channels")
    public String channels(Model model) {
        model.addAttribute("channels", channelService.getAll());
        return "channels";
    }

    @GetMapping("/genres")
    public String genres(Model model) {
        model.addAttribute("genres", genreService.getAll());
        return "genres";
    }
}


package ru.university.sidelnikov_d_a.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ru.university.sidelnikov_d_a.service.ProgramService;
import ru.university.sidelnikov_d_a.service.ChannelService;
import ru.university.sidelnikov_d_a.service.GenreService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.DayOfWeek;
import java.time.LocalTime;

import ru.university.sidelnikov_d_a.model.Channel;
import ru.university.sidelnikov_d_a.model.Genre;
import ru.university.sidelnikov_d_a.model.Program;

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

    // ПРОГРАММЫ
    @GetMapping("/programs")
    public String programs(Model model) {
        model.addAttribute("programs", programService.getAll());
        model.addAttribute("channels", channelService.getAll());
        model.addAttribute("genres", genreService.getAll());

        return "programs";
    }


    @PostMapping("/programs")
    public String addProgram(
            @RequestParam String name,
            @RequestParam Long channelId,
            @RequestParam Long genreId,
            @RequestParam String dayOfWeek,
            @RequestParam String startTime,
            RedirectAttributes redirectAttributes
    ) {
        try {
            Channel channel = channelService.getById(channelId);
            Genre genre = genreService.getById(genreId);

            Program program = new Program(
                    name,
                    channel,
                    genre,
                    DayOfWeek.valueOf(dayOfWeek),
                    LocalTime.parse(startTime)
            );

            programService.add(program);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Телепрограмма успешно добавлена"
            );

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/programs";
    }


    // КАНАЛЫ
    @GetMapping("/channels")
    public String channels(Model model) {
        model.addAttribute("channels", channelService.getAll());
        return "channels";
    }

    @PostMapping("/channels")
    public String addChannel(
            @RequestParam String name,
            RedirectAttributes redirectAttributes
    ) {
        try {
            channelService.add(new Channel(name));

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Телеканал успешно добавлен"
            );

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/channels";
    }

    // ЖАНРЫ
    @GetMapping("/genres")
    public String genres(Model model) {
        model.addAttribute("genres", genreService.getAll());
        return "genres";
    }


    @PostMapping("/genres")
    public String addGenre(
            @RequestParam String name,
            RedirectAttributes redirectAttributes
    ) {
        try {
            genreService.add(new Genre(name));

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Жанр успешно добавлен"
            );

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/genres";
    }
}

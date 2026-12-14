
package ru.university.sidelnikov_d_a.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ru.university.sidelnikov_d_a.exception.ChannelNotFoundException;
import ru.university.sidelnikov_d_a.exception.ProgramNotFoundException;
import ru.university.sidelnikov_d_a.exception.GenreNotFoundException;

import ru.university.sidelnikov_d_a.service.ProgramService;
import ru.university.sidelnikov_d_a.service.ChannelService;
import ru.university.sidelnikov_d_a.service.GenreService;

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

    public WebController(ProgramService programService, ChannelService channelService, GenreService genreService) {
        this.programService = programService;
        this.channelService = channelService;
        this.genreService = genreService;
    }

    // ДОМАШНЯЯ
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

    @GetMapping("/programs/{id}/edit")
    public String editProgram(
            @PathVariable Long id,
            Model model
    ) {
        Program program = programService.getById(id);

        model.addAttribute("program", program);
        model.addAttribute("channels", channelService.getAll());
        model.addAttribute("genres", genreService.getAll());

        return "program-edit";
    }

    @PostMapping("/programs/update")
    public String updateProgram(
            @RequestParam Long id,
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
                    id,
                    name,
                    channel,
                    genre,
                    DayOfWeek.valueOf(dayOfWeek),
                    LocalTime.parse(startTime)
            );

            programService.update(program);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Телепрограмма успешно обновлена"
            );

        } catch (
                IllegalArgumentException |
                ProgramNotFoundException |
                ChannelNotFoundException |
                GenreNotFoundException e
        ) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/programs";
    }

    @PostMapping("/programs/delete")
    public String deleteProgram(
            @RequestParam Long id,
            RedirectAttributes redirectAttributes
    ) {
        try {
            programService.delete(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Телепрограмма успешно удалена"
            );

        } catch (ProgramNotFoundException e) {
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


    @PostMapping("/channels/update")
    public String updateChannel(
            @RequestParam Long id,
            @RequestParam String name,
            RedirectAttributes redirectAttributes
    ) {
        try {
            channelService.update(new Channel(id, name));

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Телеканал успешно обновлён"
            );

        } catch (IllegalArgumentException | ChannelNotFoundException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/channels";
    }

    @PostMapping("/channels/delete")
    public String deleteChannel(
            @RequestParam Long id,
            RedirectAttributes redirectAttributes
    ) {
        try {
            channelService.delete(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Телеканал успешно удалён"
            );

        } catch (IllegalStateException | ChannelNotFoundException e) {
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

    @PostMapping("/genres/update")
    public String updateGenre(
            @RequestParam Long id,
            @RequestParam String name,
            RedirectAttributes redirectAttributes
    ) {
        try {
            genreService.update(new Genre(id, name));

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Жанр успешно обновлён"
            );

        } catch (IllegalArgumentException | GenreNotFoundException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/genres";
    }

    @PostMapping("/genres/delete")
    public String deleteGenre(
            @RequestParam Long id,
            RedirectAttributes redirectAttributes
    ) {
        try {
            genreService.delete(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Жанр успешно удалён"
            );

        } catch (IllegalStateException | GenreNotFoundException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/genres";
    }
}

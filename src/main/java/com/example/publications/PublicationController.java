package com.example.publications;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/publications")
public class PublicationController {

    private final PublicationRepository repository;

    public PublicationController(PublicationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("publications", repository.findAll());
        model.addAttribute("publication", new Publication());
        return "publications";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("publication") Publication publication,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("publications", repository.findAll());
            return "publications";
        }
        repository.save(publication);
        ra.addFlashAttribute("msg", "Publication created");
        return "redirect:/publications";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model) {
        Publication p = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid id: " + id));
        model.addAttribute("publication", p);
        model.addAttribute("publications", repository.findAll());
        model.addAttribute("editMode", true);
        return "publications";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable("id") Long id,
                         @Valid @ModelAttribute("publication") Publication publication,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("publications", repository.findAll());
            model.addAttribute("editMode", true);
            return "publications";
        }
        publication.setId(id);
        repository.save(publication);
        ra.addFlashAttribute("msg", "Publication updated");
        return "redirect:/publications";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, RedirectAttributes ra) {
        try {
            if (!repository.existsById(id)) {

                ra.addFlashAttribute("msg", "Запись #" + id + " уже удалена или не найдена");
                return "redirect:/publications";
            }
            repository.deleteById(id);
            ra.addFlashAttribute("msg", "Запись #" + id + " удалена");
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            ra.addFlashAttribute("msg", "Нельзя удалить запись #" + id + ": есть связанные данные");
        } catch (Exception e) {
            ra.addFlashAttribute("msg", "Ошибка при удалении #" + id + ": " + e.getClass().getSimpleName());
        }
        return "redirect:/publications";
    }
}

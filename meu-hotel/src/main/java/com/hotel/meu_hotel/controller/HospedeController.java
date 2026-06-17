package com.hotel.meu_hotel.controller;

import com.hotel.meu_hotel.model.Hospede;
import com.hotel.meu_hotel.service.HospedeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hospedes")
public class HospedeController {

    @Autowired
    private HospedeService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("hospedes", service.listarAtivos());
        return "hospedes/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("hospede", new Hospede());
        return "hospedes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("hospede", service.buscarPorId(id));
        return "hospedes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Hospede hospede) {
        service.salvar(hospede);
        return "redirect:/hospedes";
    }

    @GetMapping("/inativar/{id}")
    public String inativar(@PathVariable Long id) {
        service.inativar(id);
        return "redirect:/hospedes";
    }
}
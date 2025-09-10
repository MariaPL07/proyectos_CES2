package org.example.ces21.controllers;

import org.example.ces21.models.Doctor;
import org.example.ces21.models.Paciente;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.example.ces21.repositories.PacienteRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Comparator;

@Controller
public class PacienteController {

    @GetMapping("peticion1")
    public String peticion1(Model model) {

        // Lista de nombres de pacientes
        String salida = PacienteRepository.lista.stream()
                .map(paciente -> paciente.getNombre())
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", salida);
        return "nombre";
    }

    @GetMapping("peticion2")
    public String peticion2(Model model) {

        List<Paciente> pacientes = PacienteRepository.lista;

        long totalPacientes = pacientes.size();


        long totalAsignaciones = pacientes.stream()
                .mapToLong(p -> p.getDoctores().size())
                .sum();


        long totalDoctoresDistintos = pacientes.stream()
                .flatMap(p -> p.getDoctores().stream())
                .distinct()
                .count();


        Paciente pacienteMasAtendido = pacientes.stream()
                .max(Comparator.comparingInt(p -> p.getDoctores().size()))
                .orElse(null);


        Paciente pacienteMenosAtendido = pacientes.stream()
                .min(Comparator.comparingInt(p -> p.getDoctores().size()))
                .orElse(null);


        model.addAttribute("totalPacientes", totalPacientes);
        model.addAttribute("totalAsignaciones", totalAsignaciones);
        model.addAttribute("totalDoctoresDistintos", totalDoctoresDistintos);
        model.addAttribute("pacienteMasAtendido", pacienteMasAtendido);
        model.addAttribute("pacienteMenosAtendido", pacienteMenosAtendido);

        return "resumen";
    }


    @GetMapping("peticion3")
    public String peticion3(Model model) {

        // Lista de todos los doctores asociados a los pacientes
        List<Doctor> doctores = PacienteRepository.lista.stream()
                .flatMap(paciente -> paciente.getDoctores().stream())
                .toList();

        List<String> nombresDoctores = doctores.stream()
                .map(Doctor::getNombre)
                .toList();

        model.addAttribute("doctores", doctores);
        model.addAttribute("nombreDoctores", nombresDoctores);

        return "doctores";
    }

    @GetMapping("peticion4")
    public String peticion4(Model model) {

        // Consulta 1: ¿Hay pacientes que no tienen doctores?
        Boolean sinDoctores = PacienteRepository.lista.stream()
                .anyMatch(paciente -> paciente.getDoctores().isEmpty());

        // Consulta 2: ¿Hay pacientes que tienen más de un doctor?
        Boolean masDeUnDoctor = PacienteRepository.lista.stream()
                .anyMatch(paciente -> paciente.getDoctores().size() > 1);

        // Consulta 3: ¿Ningún paciente tiene 3 o más doctores?
        Boolean ningunoMasDeTres = PacienteRepository.lista.stream()
                .noneMatch(paciente -> paciente.getDoctores().size() >= 3);

        model.addAttribute("sinDoctores", sinDoctores);
        model.addAttribute("masDeUnDoctor", masDeUnDoctor);
        model.addAttribute("ningunoMasDeTres", ningunoMasDeTres);

        return "consulta";
    }

    @GetMapping("peticion5")
    public String peticion5(Model model) {

        // Lista de doctores
        List<Doctor> doctores = PacienteRepository.lista.stream()
                .flatMap(paciente -> paciente.getDoctores().stream())
                .toList();

        // Ejemplo: encontrar alfabéticamente el "último doctor" por nombre
        Optional<Doctor> ultimoDoctor = doctores.stream()
                .max(Comparator.comparing(Doctor::getNombre));

        ultimoDoctor.ifPresent(doctor -> model.addAttribute("ultimoDoctor", doctor));

        return "ultimo";
    }
}






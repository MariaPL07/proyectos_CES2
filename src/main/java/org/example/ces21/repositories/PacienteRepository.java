package org.example.ces21.repositories;

import org.example.ces21.models.Doctor;
import org.example.ces21.models.Paciente;

import java.util.Arrays;
import java.util.List;

public class PacienteRepository {

    public final static List<Paciente> lista = Arrays.asList(
            new Paciente("Esteban Rojas", 45, "Hipertensión", 1200,
                    Arrays.asList(
                            new Doctor("Dr. Valenzuela", "Cardiología", "Consultorio 101"),
                            new Doctor("Dr. Medina", "Nutrición", "Consultorio 102")
                    )
            ),
            new Paciente("Laura Martínez", 32, "Asma", 900,
                    Arrays.asList(
                            new Doctor("Dra. Salazar", "Neumología", "Consultorio 201")
                    )
            ),
            new Paciente("Héctor Jiménez", 60, "Diabetes", 1500,
                    Arrays.asList(
                            new Doctor("Dr. Torres", "Endocrinología", "Consultorio 301"),
                            new Doctor("Dra. Paredes", "Oftalmología", "Consultorio 302")
                    )
            ),
            new Paciente("Valeria Peña", 27, "Gripe", 200,
                    List.of() // paciente sin doctores asignados aún
            ),
            new Paciente("Santiago Cárdenas", 50, "Artritis", 1100,
                    Arrays.asList(
                            new Doctor("Dr. Villalobos", "Reumatología", "Consultorio 401")
                    )
            ),
            new Paciente("Isabella Molina", 38, "Migraña", 800,
                    Arrays.asList(
                            new Doctor("Dra. Quintana", "Neurología", "Consultorio 402"),
                            new Doctor("Dr. Fuentes", "Medicina Interna", "Consultorio 403")
                    )
            ),
            new Paciente("Tomás Delgado", 29, "Fractura", 1300,
                    Arrays.asList(
                            new Doctor("Dr. Camacho", "Ortopedia", "Consultorio 501")
                    )
            ),
            new Paciente("Natalia Orozco", 41, "Cáncer de mama", 2500,
                    Arrays.asList(
                            new Doctor("Dra. Villanueva", "Oncología", "Consultorio 601"),
                            new Doctor("Dr. Bravo", "Radiología", "Consultorio 602")
                    )
            ),
            new Paciente("Gabriel Salcedo", 35, "Insuficiencia renal", 2000,
                    Arrays.asList(
                            new Doctor("Dr. Herrera", "Nefrología", "Consultorio 701"),
                            new Doctor("Dra. Espinosa", "Medicina Interna", "Consultorio 702")
                    )
            ),
            new Paciente("Mariana Cifuentes", 30, "Depresión", 1000,
                    Arrays.asList(
                            new Doctor("Dra. Moreno", "Psiquiatría", "Consultorio 801")
                    )
            ),
            new Paciente("Diego Fajardo", 55, "Problemas de visión", 900,
                    Arrays.asList(
                            new Doctor("Dr. Carrillo", "Oftalmología", "Consultorio 901"),
                            new Doctor("Dra. Salinas", "Neurología", "Consultorio 902")
                    )
            ),
            new Paciente("Camila Rincón", 23, "Alergias", 400,
                    List.of() // sin doctores todavía
            ),
            new Paciente("Andrés Beltrán", 48, "Problemas cardíacos", 1700,
                    Arrays.asList(
                            new Doctor("Dr. Maldonado", "Cardiología", "Consultorio 1001")
                    )
            ),
            new Paciente("Sofía Hurtado", 36, "Obesidad", 1200,
                    Arrays.asList(
                            new Doctor("Dra. Cabrera", "Endocrinología", "Consultorio 1101"),
                            new Doctor("Dr. Rojas", "Nutrición", "Consultorio 1102")
                    )
            ),
            new Paciente("Fernando Londoño", 62, "Enfermedad pulmonar", 1800,
                    Arrays.asList(
                            new Doctor("Dr. Peña", "Neumología", "Consultorio 1201")
                    )
            )
    );
}






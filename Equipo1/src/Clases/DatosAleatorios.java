/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.Random;

/**
 *
 * @author orteg
 */
public class DatosAleatorios 
{
    public final Random azar = new Random ();
    
    public int idMembresia()
    {
        return azar.nextInt(0001, 0100);
    }
    
    public int idSucursal()
    {
        return azar.nextInt(0101, 0200);
    }
    
    public int idMaquina()
    {
        return azar.nextInt(0201, 0300);
    }
    
    public int idClase()
    {
        return azar.nextInt(0301, 0400);
    }
    
    public int idCertificacion()
    {
        return azar.nextInt(0401, 0500);
    }
    
    public int idHistorial()
    {
        return azar.nextInt(0501, 0600);
    }
    
    public int idVisita()
    {
        return azar.nextInt(0601, 0700);
    } 
    
    public int numSala()
    {
        return azar.nextInt(1301, 1400);
    }
    
    public int idReservacion()
    {
        return azar.nextInt(1401, 1500);
    }
    
    public int idMtto()
    {
        return azar.nextInt(1501, 1600);
    }
    
    public int idPlaylist()
    {
        return azar.nextInt(1601, 1700);
    }
    
    public int idSesion()
    {
        return azar.nextInt(1701, 1800);
    }
    
    public int idInstructor()
    {
        return azar.nextInt(1000, 1100);
    }
    
    public int idRecepcionista()
    {
        return azar.nextInt(1101, 1200);
    }
    
    public int idCliente()
    {
        return azar.nextInt(1201, 1300);
    }
    
    
    public String nombresPropios()
    {
        String [] nombres = {"Sofía", "Camila", "Valentina", "Isabella", "Valeria", "Mariana", 
            "Gabriela", "Lucía", "Victoria", "Martina", "Daniela", "Natalia", "Paula", "Elena",
            "Sara", "Carla", "Claudia", "Andrea", "Ana", "María", "Laura", "Marta", "Luciana", 
            "Jimena", "Renata", "Regina", "Ximena", "Fernanda", "Mónica", "Verónica", "Patricia",
            "Silvia", "Beatriz", "Teresa", "Rosa", "Julia", "Alicia", "Raquel", "Irene", "Cristina",
            "Nuria", "Lorena", "Miriam", "Sandra", "Sonia", "Susana", "Yolanda", "Esther", "Eva",
            "Rocío", "Pilar", "Inés", "Celia", "Blanca", "Lidia", "Diana", "Carolina", "Adriana", 
            "Alejandra", "Paola", "Fabiola", "Rebeca", "Elisa", "Clara", "Aitana", "Alma", "Noa", 
            "Chloe", "Emma", "Mía", "Zoe", "Lola", "Vega", "Abril", "Julieta", "Mateo", "Santiago",
            "Sebastián", "Leonardo", "Matías", "Emiliano", "Diego", "Daniel", "Alejandro", "Carlos",
            "Luis", "Javier", "Miguel", "José", "Juan", "David", "Gabriel", "Adrián", "Lucas", "Hugo",
            "Martín", "Álvaro", "Pablo", "Nicolás", "Samuel"};
        return nombres[azar.nextInt(100)];
    }
    
    public String apellidosPatMat()
    {
        String [] apellidos = {"García", "Rodríguez", "Martínez", "Hernández", "López", "González",
            "Pérez", "Sánchez", "Ramírez", "Torres", "Flores", "Rivera", "Gómez", "Díaz", "Reyes",
            "Morales", "Cruz", "Ortiz", "Gutiérrez", "Chávez", "Ramos", "Vargas", "Castillo", "Jiménez",
            "Moreno", "Romero", "Herrera", "Medina", "Aguilar", "Garza", "Castro", "Vázquez", "Méndez",
            "Salazar", "Guzmán", "Ruiz", "Fernández", "Álvarez", "Muñoz", "Rojas", "Navarro", "Domínguez",
            "Gil", "Serrano", "Blanco", "Molina", "Suárez", "Ortega", "Delgado", "Rubio", "Marín", "Sanz",
            "Iglesias", "Nuñez", "Cortés", "Garrido", "Santos", "Lozano", "Guerrero", "Cano", "Prieto",
            "Méndez", "Calvo", "Gallego", "Vidal", "León", "Márquez", "Peña", "Cabrera", "Campos", "Vega",
            "Fuentes", "Carrasco", "Diez", "Caballero", "Nieto", "Aguirre", "Pascual", "Herrero", "Santana",
            "Montero", "Hidalgo", "Giménez", "Ibáñez", "Ferrer", "Duran", "Santiago", "Benítez", "Mora", 
            "Vicente", "Arias", "Carmona", "Crespo", "Román", "Pastor", "Soto", "Sáez", "Velasco", "Moya",
            "Soler"};
        return apellidos[azar.nextInt(100)];
    }
    
    public String fechaNacimiento()
    {
        // Año aleatorio entre 1970 y 2012
        int year = azar.nextInt(2012 - 1970 + 1) + 1970;

        // Mes aleatorio entre 1 y 12
        int month = azar.nextInt(12) + 1;

        // Día aleatorio válido según el mes y si el año es bisiesto
        int maxDias;
        switch (month) {
            case 2:
                boolean esBisiesto = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                maxDias = esBisiesto ? 29 : 28;
                break;
            case 4: case 6: case 9: case 11:
                maxDias = 30;
                break;
            default:
                maxDias = 31;
                break;
        }
         int day = azar.nextInt(maxDias) + 1;
         return String.format("%04d-%02d-%02d", year, month, day);
    }
    
    public double costoMensual()
    {
        // Costo aleatorio de 200 a 4500
        double costoM = 200 + (4500 - 200) * azar.nextDouble();
        
        // Rondea a dos decimales
        return Math.round(costoM * 100.0) / 100.0;
    }
    
    public String nombreSucursal()
    {
        String [] nombreSuc = {"Aura Pilates Studio", "Core & Balance", "Alma Reformer", "Zenith Pilates", 
            "Equilibrio Vital", "Studio Flow", "Armonía Pilates", "Núcleo Studio", "Serenity Reformer", 
            "Pure Motion Pilates", "Estudio Esencia", "Vida y Postura", "Atelier Pilates", "Kinesis Studio",
            "Forma y Fuerza", "Solstice Pilates", "Breathe & Move", "Pura Vida Pilates", "Eje Central Studio",
            "Luz y Movimiento", "Vértice Pilates", "Calma Reformer", "Impulso Pilates", "Senda Studio",
            "Raíz Pilates"};
        return nombreSuc[azar.nextInt(25)];
    }
    
    public String calles()
    {
        String [] calle = {"Av. Reforma", "Calle Morelos", "Blvd. Independencia", "Av. Juárez", "Calle Hidalgo",
            "Calzada Colón", "Av. Insurgentes", "Calle Zaragoza", "Blvd. Constitución", "Av. Paseo de la Rosita",
            "Calle Allende", "Av. Universidad", "Calle Matamoros", "Blvd. Revolución", "Av. Chapultepec", 
            "Calle Guerrero", "Av. Las Palmas", "Calle Victoria", "Blvd. Rodríguez Triana", "Av. Tecnológico", 
            "Calle Abasolo", "Av. Madero", "Calle Ocampo", "Blvd. El Tajito", "Av. Valle Oriente", "Calle Aldama",
            "Av. Lázaro Cárdenas", "Calle Bravo", "Blvd. Pedro Figueroa", "Av. Eugenio Garza Sada"};
        return calle[azar.nextInt(30)];
    }
    
    public String colonias()
    {
        String [] colonia = {"Centro", "Campestre La Rosita", "Las Villas", "El Fresno", "Residencial Los Viñedos",
            "Jardines del Valle", "Polanco", "Del Valle", "Roma Norte", "Condesa", "Providencia", "Santa Fe",
            "San Pedro Garza García", "Cumbres", "Lomas de Chapultepec", "Navarro", "Torreón Jardín", "Los Ángeles",
            "Ampliación Los Ángeles", "San Isidro", "Senderos", "Villa Florida", "Nueva Los Ángeles", "Estrella",
            "Vista Hermosa", "Anzures", "Narvarte", "Bosques de las Lomas", "Chapalita", "Americana"};
        return colonia[azar.nextInt(30)];
    }
    
    public String ciudades()
    {
        String [] ciudad = {"Torreón", "Monterrey", "Ciudad de México", "Guadalajara", "Saltillo", "Gómez Palacio",
            "Lerdo", "Querétaro", "Puebla", "Mérida", "San Luis Potosí", "Chihuahua", "León", "Aguascalientes",
            "Tijuana", "Cancún", "Hermosillo", "Culiacán", "Morelia", "Toluca"};
        return ciudad[azar.nextInt(20)];
    }
    
    public String numExterior()
    {
        // El número puede ser del 1 al 999
        int numero = azar.nextInt(999) + 1;
        
        String[] sufijos = {"A", "B", "C", "-A", "-B", " Bis"};
        
        // 70% de probabilidad de que sea solo número, 30% de que lleve letra/sufijo
        if (azar.nextInt(10) < 7) 
            return String.valueOf(numero);
        else 
        {
            String sufijo = sufijos[azar.nextInt(sufijos.length)];
            return numero + sufijo;
        }
    }
    
    public String codigoPostal()
    {
        String [] cp = {"27000", "27100", "27250", "27260", "27018", "27140", "64000", "64610", "66220", "64989",
            "06700", "06140", "11560", "03100", "01219", "44100", "44630", "45040", "25000", "25240", "35000", 
            "35150", "76000", "72000", "97000", "78000", "31000", "37000", "20000", "22000"};
        return cp[azar.nextInt(30)];
    }
    
    public String marcaMaquina()
    {
        String [] marca = {"Balanced Body", "Merrithew", "Peak Pilates", "Gratz", "Elina Pilates", "BASI Systems",
            "Stamina", "Align-Pilates", "Faittd", "PersonalHour", "Your Reformer", "Frame Fitness", "Reformer RX"};
        return marca[azar.nextInt(13)];
    }
    
    public String modeloMaquina()
    {
        String [] modelo = {"Allegro 2", "Allegro Reformer", "Studio Reformer", "Clinical Reformer", "Rialto", 
            "Metro IQ", "Trapeze Table", "Combo Chair", "EXO Chair", "Ladder Barrel", "SPX Max", "SPX Max Plus", 
            "V2 Max", "V2 Max Plus", "Rehab V2 Max", "At Home SPX", "Split-Pedal Stability Chair", 
            "Cadillac Trapeze Table", "Arc Barrel", "MVe Reformer", "Casa Reformer", "Fit Reformer", 
            "Premier Reformer", "Classic Reformer", "MVe Chair", "Artistry Cadillac", "Universal Reformer", 
            "Cadillac", "Wunda Chair", "High Chair", "Spine Corrector", "Master Instructor", "Elite Wood", "Nubium",
            "Lignum", "Combo Chair", "Reformer with Tower", "Arm Chair", "AeroPilates Pro XP 556", 
            "AeroPilates Premier 700", "AeroPilates Precision Series", "Studio Tower", "C8-Pro", "A8-Pro", "M8-Pro",
            "H1 Home", "F3 Folding", "Combo Chair III", "Folding Pilates Reformer", "Nano Pro", "Janet 2.0", "Original",
            "Studio", "Folding", "Fitness Reformer", "RX"};
        return modelo[azar.nextInt(50)];
    }
    
    public String nombreClase()
    {
        String [] nombreClas = {"Pilates Reformer Básico", "Pilates Reformer Intermedio", "Pilates Reformer Avanzado", 
            "Pilates Mat", "Pilates con Accesorios", "Power Pilates", "Pilates Sculpt", "Pilates Flow", "Cardio Jumpboard",
            "Pilates Core & Glúteos", "Pilates Tower", "Pilates Cadillac", "Pilates Chair", "Pilates Barrel", 
            "Pilates Prenatal", "Pilates Postnatal", "Pilates Terapéutico", "Pilates para Principiantes", "Pilates Express 45",
            "Stretch & Tone Pilates", "Pilates Barre", "Pilates Funcional", "Pilates Espalda Sana", "Pilates Senior", 
            "Pilates Atlético", "Control & Equilibrio", "Pilates Full Body", "Pilates Hiit", "Pilates Restaurativo", 
            "Pilates Postural"};
        return nombreClas[azar.nextInt(30)];
    }
    
    public String horario()
    {
        int horaInicio = azar.nextInt(20 - 6 + 1) + 6;
        
        // Minutos: 00 o 30 (50% de probabilidad cada uno)
        int minuto = azar.nextBoolean() ? 0 : 30;
        
        // La clase dura 2 horas
        int horaFin = horaInicio + 2;

        // Formatear para que en ambas partes solo sean dos números = ##:##-##:##
        return String.format("%02d:%02d-%02d:%02d", horaInicio, minuto, horaFin, minuto);
    }
    
    public String horaInicio()
    {
        int horaInicio = azar.nextInt(20 - 6 + 1) + 6;
        
        // Minutos: 00 o 30 (50% de probabilidad cada uno)
        int minuto = azar.nextBoolean() ? 0 : 30;
        
        // Formatear para que en ambas partes solo sean dos números = ##:##-##:##
        return String.format("%02d:%02d", horaInicio, minuto);
    }
    
    public String horaFin()
    {
        int horaInicio = azar.nextInt(20 - 6 + 1) + 6;
        
        // Minutos: 00 o 30 (50% de probabilidad cada uno)
        int minuto = azar.nextBoolean() ? 0 : 30;
        
        // La clase dura 2 horas
        int horaFin = horaInicio + 2;

        // Formatear para que en ambas partes solo sean dos números = ##:##-##:##
        return String.format("%02d:%02d",horaFin, minuto);
    }
    
    public String nombreCertificado()
    {
        String [] nombreCer = {"Integral en Pilates Mat y Aparatos", "STOTT PILATES Matwork", "STOTT PILATES Reformer", 
            "Balanced Body Comprehensive", "Balanced Body Reformer", "BASI Pilates Comprehensive", "Peak Pilates Nivel I",
            "Peak Pilates Nivel II", "Peak Pilates Nivel III", "Polestar Pilates Studio", "Polestar Pilates Rehabilitación",
            "Romana's Pilates", "Fletcher Pilates", "PMA (Pilates Method Alliance)", "Pilates Prenatal y Postnatal", 
            "Pilates Terapéutico y Clínico", "Pilates Barre", "Pilates Suspensión y TRX", "Anatomía Aplicada al Pilates", 
            "Pilates para Adulto Mayor", "Pilates Cadillac y Chair", "Pilates con Accesorios", "Biomecánica del Movimiento", 
            "Pilates Deportivo", "Pilates Aéreo"};
        return nombreCer[azar.nextInt(25)];
    }
    
    public String clasificacionCertificado()
    {
        String [] clasiCer = {"Mat (Suelo)", "Reformer", "Comprehensive (Integral)", "Aparatos (Cadillac, Chair, Barrel)",
            "Rehabilitación y Clínico", "Poblaciones Especiales (Prenatal / Senior)", "Básico / Nivel I", "Intermedio / Nivel II",
            "Avanzado / Nivel III", "Fusión (Barre / Suspensión / Aéreo)", "Anatomía y Biomecánica", "Internacional (PMA / NCPT)",
            "Deportivo y Alto Rendimiento", "Accesorios y Props", "Postural y Espalda Sana"};
        return clasiCer[azar.nextInt(15)];
    }
    
    //Fecha de Certificacion, de Registro, de Adquisicion, de Contrato
    public String fechaC_FechaR_FechaA()
    {
        // Año aleatorio entre 2026 y 2016
        int year = azar.nextInt(2026 - 2016 + 1) + 2016;

        // Mes aleatorio entre 1 y 12
        int month = azar.nextInt(12) + 1;

        // Día aleatorio válido según el mes y si el año es bisiesto
        int maxDias;
        switch (month) {
            case 2:
                boolean esBisiesto = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                maxDias = esBisiesto ? 29 : 28;
                break;
            case 4: case 6: case 9: case 11:
                maxDias = 30;
                break;
            default:
                maxDias = 31;
                break;
        }
         int day = azar.nextInt(maxDias) + 1;
         return String.format("%04d-%02d-%02d", year, month, day);
    }
    
    public int validez_duracio()
    {
        int vali_dur = azar.nextInt(1, 15);
        return vali_dur;
    }
    
    public String telefono()
    {
        long resto = 1000000000L + (long)(azar.nextDouble() * 8999999999L);
        return "+521" + resto;
    }
    
    public String servicioCorreo(String nombre, String apellido)
    {
        String [] dominios = {"gmail.com", "hotmail.com", "outlook.com", "pilatesstudio.mx"};
        String limpio = (nombre + "." + apellido).toLowerCase()
                .replace("á", "a").replace("é", "e").replace("í", "i")
                .replace("ó", "o").replace("ú", "u").replace("ñ", "n").replace(" ", "");
        int num = azar.nextInt(999) + 1;
        return limpio + num + "@" + dominios[azar.nextInt(dominios.length)];
    }
    
    public String horarioTrab()
    {
        return azar.nextBoolean() ? "06:00-14:00" : "14:00-22:00";
    }
    
    public String descripcion()
    {
        String [] desc = {"Sin antecedentes relevantes", "Lesión lumbar leve hace 2 años", "Cirugía de rodilla derecha",
            "Escoliosis dorsal moderada", "Hipertensión arterial controlada", "Embarazo segundo trimestre", 
            "Hernia discal L4-L5", "Tendinitis en hombro izquierdo", "Asma leve inducida por ejercicio", 
            "Rehabilitación postparto", "Dolor cervical crónico por postura", "Esguince de tobillo en recuperación", 
            "Osteopenia leve", "Operación de menisco hace 1 año", "Sin restricciones físicas"};
        return desc[azar.nextInt(15)];
    }
    
    public String fechaReciente() 
    {
        int anio = azar.nextInt(3) + 2024;
        int mes = azar.nextInt(12) + 1;
        int dia = azar.nextInt(28) + 1;
        return String.format("%04d-%02d-%02d", anio, mes, dia);
    }
    
    public String estadoSala()
    {
        String [] estadoS = {"Disponible", "Ocupada", "En Mantenimiento", "Limpieza", "Reservada", "Fuera de Servicio"};
        return estadoS[azar.nextInt(6)];
    }
    
    public double duracionVisita() {
        double[] horas = {0.75, 1.0, 1.25, 1.5, 2.0};
        return horas[azar.nextInt(horas.length)];
    }

    public int cantidadCanciones() {
        return azar.nextInt(41) + 15; // Entre 15 y 55 canciones
    }
    
    public String nombrePlaylist()
    {
        String [] nombreP = {"Pilates Flow Chill", "Morning Reformer", "Core & Energy Beats", "Sunset Stretch", 
            "Deep Focus Pilates", "Pure Balance Lounge", "Power Pilates Mix", "Acoustic Studio Vibes", "Zen & Breathe",
            "Cardio Jump Hits", "Slow Burn Instrumental", "Vitality Morning", "Soft Beats Reformer", "Mindful Movement",
            "Evening Relax"};
        return nombreP[azar.nextInt(15)];
    }
    
     public int numAsistentes() {
        return azar.nextInt(12) + 1; // Entre 1 y 12 asistentes
    }
     
    public String hospitalM()
    {
        String [] hospital = {"Hospital Ángeles Torreón", "Sanatorio Español", "Hospital Los Ángeles", "Clínica 16 IMSS", 
            "Hospital Universitario", "Star Médica", "Hospital Muguerza", "Centro Médico Nacional", "Hospital San José",
            "Clínica del Magisterio", "Hospital General", "Médica Sur", "Hospital ABC", "Hospital Zambrano Hellion", 
            "Clínica Santa María"};
        return hospital[azar.nextInt(15)];
    }
}

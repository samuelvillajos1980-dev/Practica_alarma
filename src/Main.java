import model.Alarm;
import model.Category;
import model.SoundProfile;
import service.AlarmManager;
import service.SnoozeHandler;

import java.time.DayOfWeek;
import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE ALARMAS BACKEND ===");
        AlarmManager manager = new AlarmManager();

        // 1. Creación de Perfiles de Sonido (Normal vs Circadiano)
        SoundProfile sonidoTrabajo = new SoundProfile("Melodía Corporativa", 70, false);
        SoundProfile sonidoDespertarNaturaleza = new SoundProfile("Canto de Aves Forestales", 80, true);

        // 2. Crear Alarmas Basicas y añadir al manager
        System.out.println("\n--- Creando Alarmas Básicas ---");
        Alarm alarma1 = new Alarm(7, 0, Arrays.asList(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY), "Gimnasio", Category.SPORT, sonidoTrabajo);
        manager.addAlarm(alarma1);

        Alarm alarma2 = new Alarm(8, 0, Arrays.asList(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY), "Despertar Finde", Category.LEISURE, sonidoDespertarNaturaleza);
        manager.addAlarm(alarma2);

        // 3. Demostración de Funcionalidad Avanzada: Alarma Inteligente (Conflicto < 10 mins)
        System.out.println("\n--- Intentando crear alarma conflictiva (8:05 AM en Fin de Semana) ---");
        Alarm alarmaConflictiva = new Alarm(8, 5, Arrays.asList(DayOfWeek.SUNDAY), "Estudiar un poco", Category.STUDY, sonidoTrabajo);
        manager.addAlarm(alarmaConflictiva); // Debería disparar la advertencia por consola

        // 4. Listar Próximas Alarmas Activas
        System.out.println("\n--- Consultar Próximas Alarmas Activas ---");
        for (Alarm a : manager.getActiveAlarms()) {
            System.out.println(a);
        }

        // 5. Simulación del ciclo de vida de disparo de una alarma
        System.out.println("\n--- Simulación: Se alcanza la hora de la Alarma 2 (Circadiana) ---");
        // Despierta de manera progresiva
        alarma2.getSoundProfile().triggerSoundSimulation();

        // El usuario decide posponerla (Snooze) dos veces
        System.out.println("\n--- Acción del Usuario: Posponer Alarma ---");
        SnoozeHandler.snooze(alarma2, manager.getSleepTracker());
        SnoozeHandler.snooze(alarma2, manager.getSleepTracker());

        // Finalmente, el usuario se despierta y la apaga
        System.out.println("\n--- Acción del Usuario: Detener Alarma ---");
        SnoozeHandler.dismiss(alarma2, manager.getSleepTracker());

        // 6. Desactivar temporalmente una alarma
        System.out.println("\n--- Desactivar Alarma de Gimnasio ---");
        manager.setAlarmState(alarma1.getId(), false);

        // 7. Imprimir Reporte de Perfil de Sueño
        manager.getSleepTracker().printGlobalReport();
        Alarm alarmaTrabajo = new Alarm(8, 30, new java.util.ArrayList<>(), "Estudiar", Category.STUDY, sonidoTrabajo);

        // Cumpliendo el requisito de repetición flexible con un solo método:
        alarmaTrabajo.setRepeatWeekends(); 
        manager.addAlarm(alarmaTrabajo);
    }
}
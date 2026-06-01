package service;

import model.Alarm;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AlarmManager {
    private List<Alarm> alarms = new ArrayList<>();
    private SleepTracker sleepTracker = new SleepTracker();

    public void addAlarm(Alarm newAlarm) {
        // Ejecución de la Funcionalidad Avanzada: Detección de Conflictos
        if (detectConflict(newAlarm)) {
            System.out.println("[ALERTA INTELIGENTE] Conflicto detectado: Ya existe una alarma programada en un rango menor a 10 minutos para los mismos días.");
        }
        alarms.add(newAlarm);
        System.out.println("[SISTEMA] Alarma agregada con éxito.");
    }

    public boolean deleteAlarm(String id) {
        return alarms.removeIf(alarm -> alarm.getId().equals(id));
    }

    public void setAlarmState(String id, boolean active) {
        for (Alarm alarm : alarms) {
            if (alarm.getId().equals(id)) {
                alarm.setActive(active);
                System.out.println("[SISTEMA] Alarma " + id + " modificada. Activa = " + active);
                return;
            }
        }
        System.out.println("[ERROR] Alarma no encontrada.");
    }

    /**
     * Funcionalidad Avanzada 3: Detectar conflictos entre alarmas muy cercanas (< 10 minutos)
     */
    private boolean detectConflict(Alarm newAlarm) {
        for (Alarm existing : alarms) {
            if (!existing.isActive()) continue;

            // Verificar si coinciden en algún día de la semana
            boolean sharesDay = newAlarm.getDaysOfWeek().stream()
                    .anyMatch(day -> existing.getDaysOfWeek().contains(day)) 
                    || newAlarm.getDaysOfWeek().isEmpty() || existing.getDaysOfWeek().isEmpty();

            if (sharesDay) {
                int diff = Math.abs(newAlarm.getAbsoluteMinutes() - existing.getAbsoluteMinutes());
                // Consideramos conflicto si la diferencia es menor a 10 minutos
                if (diff < 10) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<Alarm> getActiveAlarms() {
        return alarms.stream().filter(Alarm::isActive).collect(Collectors.toList());
    }

    public List<Alarm> getAllAlarms() {
        return alarms;
    }

    public SleepTracker getSleepTracker() {
        return sleepTracker;
    }
}
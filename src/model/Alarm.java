package model;

import java.time.DayOfWeek;
import java.util.List;
import java.util.UUID;

public class Alarm {
    private final String id;
    private int hour;
    private int minute;
    private List<DayOfWeek> daysOfWeek; // Si está vacía, es una alarma de un solo uso
    private String label;
    private boolean active;
    private Category category;
    private SoundProfile soundProfile;

    public Alarm(int hour, int minute, List<DayOfWeek> daysOfWeek, String label, Category category, SoundProfile soundProfile) {
        this.id = UUID.randomUUID().toString().substring(0, 8); // ID único corto
        setTimes(hour, minute);
        this.daysOfWeek = daysOfWeek;
        this.label = label;
        this.category = category;
        this.soundProfile = soundProfile;
        this.active = true; // Por defecto nace activa
    }

    public void setTimes(int hour, int minute) {
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Hora o minutos inválidos.");
        }
        this.hour = hour;
        this.minute = minute;
    }

    // Getters y modificadores de estado
    public String getId() { return id; }
    public int getHour() { return hour; }
    public int getMinute() { return minute; }
    public int getAbsoluteMinutes() { return (hour * 60) + minute; }
    public List<DayOfWeek> getDaysOfWeek() { return daysOfWeek; }
    public String getLabel() { return label; }
    public boolean isActive() { return active; }
    public Category getCategory() { return category; }
    public SoundProfile getSoundProfile() { return soundProfile; }

    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        String days = daysOfWeek.isEmpty() ? "Hoy/Mañana" : daysOfWeek.toString();
        return String.format("[%s] %02d:%02d | %s | Etiqueta: %s | Cat: %s | Activa: %b", 
                id, hour, minute, days, label, category, active);
    }
    // === NUEVOS MÉTODOS PARA REPETICIÓN SEMANAL (Añadir en Alarm.java) ===

/**
 * Configura la alarma para que se repita absolutamente todos los días de la semana
 */
public void setRepeatEveryday() {
    this.daysOfWeek = java.util.Arrays.asList(java.time.DayOfWeek.values());
}

/**
 * Configura la alarma para sonar solo de Lunes a Viernes (Días de semana)
 */
public void setRepeatWeekdays() {
    this.daysOfWeek = java.util.Arrays.asList(
        java.time.DayOfWeek.MONDAY, 
        java.time.DayOfWeek.TUESDAY, 
        java.time.DayOfWeek.WEDNESDAY, 
        java.time.DayOfWeek.THURSDAY, 
        java.time.DayOfWeek.FRIDAY
    );
}

/**
 * Configura la alarma para sonar solo los Sábados y Domingos (Fines de semana)
 */
public void setRepeatWeekends() {
    this.daysOfWeek = java.util.Arrays.asList(
        java.time.DayOfWeek.SATURDAY, 
        java.time.DayOfWeek.SUNDAY
    );
}
}
package service;

import model.Alarm;

public class SnoozeHandler {
    private static final int SNOOZE_TIME_MINUTES = 5;

    public static void snooze(Alarm alarm, SleepTracker tracker) {
        System.out.println("[SNOOZE] Alarma '" + alarm.getLabel() + "' pospuesta por " + SNOOZE_TIME_MINUTES + " minutos.");
        
        int currentMinutes = alarm.getMinute();
        int newMinute = (currentMinutes + SNOOZE_TIME_MINUTES) % 60;
        int hourOffset = (currentMinutes + SNOOZE_TIME_MINUTES) / 60;
        int newHour = (alarm.getHour() + hourOffset) % 24;

        // Registramos el evento en las estadísticas
        tracker.logSnooze(alarm.getId());
        
        System.out.printf("         Volverá a sonar a las %02d:%02d\n", newHour, newMinute);
    }

    public static void dismiss(Alarm alarm, SleepTracker tracker) {
        System.out.println("[APAGAR] Alarma '" + alarm.getLabel() + "' detenida.");
        tracker.logDismiss(alarm.getId());
    }
}
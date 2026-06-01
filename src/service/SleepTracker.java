package service;

import java.util.HashMap;
import java.util.Map;

public class SleepTracker {
    private Map<String, Integer> snoozeCounts = new HashMap<>();
    private int totalDismissals = 0;
    private int totalSnoozes = 0;

    public void logSnooze(String alarmId) {
        snoozeCounts.put(alarmId, snoozeCounts.getOrDefault(alarmId, 0) + 1);
        totalSnoozes++;
        System.out.println("[ESTADÍSTICAS] Registro: Alarma " + alarmId + " fue pospuesta.");
    }

    public void logDismiss(String alarmId) {
        totalDismissals++;
        int snoozesBeforeAndroid = snoozeCounts.getOrDefault(alarmId, 0);
        System.out.println("[ESTADÍSTICAS] Registro: Alarma " + alarmId + " detenida permanentemente.");
        System.out.println("               Puntualidad: Se pospuso " + snoozesBeforeAndroid + " veces antes de levantarse.");
        // Reseteamos el contador de esa alarma específica para el próximo ciclo
        snoozeCounts.put(alarmId, 0);
    }

    public void printGlobalReport() {
        System.out.println("\n===== REPORTE GLOBAL DE PERFIL DE SUEÑO =====");
        System.out.println("Total de veces que te has levantado (Detener): " + totalDismissals);
        System.out.println("Total de veces que has ganado tiempo (Snooze): " + totalSnoozes);
        double ratio = totalDismissals == 0 ? 0 : (double) totalSnoozes / totalDismissals;
        System.out.printf("Índice de Pereza: %.2f posposiciones por cada despertada.\n", ratio);
        System.out.println("============================================");
    }
}
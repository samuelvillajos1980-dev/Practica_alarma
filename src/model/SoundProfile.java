package model;

public class SoundProfile {
    private String soundName;
    private int targetVolume; // Volumen máximo deseado (0-100)
    private boolean isCircadianMode;

    public SoundProfile(String soundName, int targetVolume, boolean isCircadianMode) {
        this.soundName = soundName;
        this.targetVolume = Math.min(100, Math.max(0, targetVolume));
        this.isCircadianMode = isCircadianMode;
    }

    // Getters y Setters
    public String getSoundName() { return soundName; }
    public int getTargetVolume() { return targetVolume; }
    public boolean isCircadianMode() { return isCircadianMode; }

    /**
     * Simula el comportamiento del Despertar Circadiano (Funcionalidad Avanzada 1)
     */
    public void triggerSoundSimulation() {
        if (isCircadianMode) {
            System.out.println("[CIRCADIANO] Iniciando estimulación lumínica simulada y sonido de naturaleza: " + soundName);
            for (int vol = 10; vol <= targetVolume; vol += 20) {
                System.out.println(" >> [Volumen Gradual]: " + vol + "% - Reproduciendo suavemente...");
            }
            System.out.println(" >> [Volumen Alcanzado]: " + targetVolume + "% - Alarma en tono normal.");
        } else {
            System.out.println("[ALARMA] Sonando inmediatamente al " + targetVolume + "%: " + soundName);
        }
    }
}
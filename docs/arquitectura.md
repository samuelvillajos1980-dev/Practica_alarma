# 📘 Documentación Técnica de Arquitectura y Diseño

Este documento contiene la especificación completa del diseño orientado a objetos, diagramas UML, casos de uso detallados y las reflexiones técnicas del Sistema Avanzado de Gestión de Alarmas.

---

## 1. Diseño Orientado a Objetos (Clases, Responsabilidades y Relaciones)

El sistema ha sido estructurado bajo un diseño desacoplado dividiendo el dominio en entidades puras de datos (`model`) y componentes lógicos de control (`service`).

### Responsabilidades por Clase:
* **`Alarm` (Entidad):** Encapsula el estado de una alarma individual (id, hora, minutos, días de repetición, categoría). Valida que la entrada horaria sea matemáticamente correcta (0-23 y 0-59) aplicando **encapsulación dura**.
* **`SoundProfile` (Entidad):** Contiene los parámetros del sonido y gestiona de forma autónoma la lógica de la funcionalidad avanzada de **Despertar Circadiano**.
* **`Category` (Enumerado):** Clasifica las alarmas (`WORK, STUDY, SPORT, MEDICINE, LEISURE`) para permitir un control semántico estructurado.
* **`AlarmManager` (Servicio):** Orquesta la colección de alarmas en memoria. Controla el ciclo de vida (crear, borrar, cambiar estado) y ejecuta la lógica de la funcionalidad avanzada de **Alarmas Inteligentes** interceptando conflictos.
* **`SnoozeHandler` (Servicio):** Centraliza las reglas de negocio de modificación temporal cuando una alarma es pospuesta o detenida. No guarda estados, procesa transiciones.
* **`SleepTracker` (Servicio):** Recopila eventos de comportamiento del usuario. Computa métricas de puntualidad histórica generando la funcionalidad avanzada de **Perfil de Sueño**.

### Justificación de Relaciones y Visibilidad:
* **Composición Estricta:** Un `Alarm` tiene una relación de composición con un `SoundProfile`. El perfil de sonido no tiene sentido de existencia independiente fuera del contexto de una alarma específica.
* **Visibilidad (Modificadores de Acceso):** Todos los atributos se declaran `private`. Los servicios interactúan exclusivamente mediante contratos públicos (`public`), impidiendo que efectos secundarios externos alteren de forma corrupta los minutos o estados del sistema.

---

## 2. Diagrama de Clases UML (Mermaid)

```mermaid
classDiagram
    class Alarm {
        - String id
        - int hour
        - int minute
        - List~DayOfWeek~ daysOfWeek
        - String label
        - boolean active
        - Category category
        - SoundProfile soundProfile
        + setTimes(int hour, int minute) void
        + getAbsoluteMinutes() int
    }
    class SoundProfile {
        - String soundName
        - int targetVolume
        - boolean isCircadianMode
        + triggerSoundSimulation() void
    }
    class AlarmManager {
        - List~Alarm~ alarms
        - SleepTracker sleepTracker
        + addAlarm(Alarm newAlarm) void
        + deleteAlarm(String id) boolean
        + setAlarmState(String id, boolean active) void
        - detectConflict(Alarm newAlarm) boolean
    }
    class SnoozeHandler {
        + snooze(Alarm alarm, SleepTracker tracker) void
        + dismiss(Alarm alarm, SleepTracker tracker) void
    }
    class SleepTracker {
        - Map~String, Integer~ snoozeCounts
        - int totalDismissals
        - int totalSnoozes
        + logSnooze(String alarmId) void
        + logDismiss(String alarmId) void
        + printGlobalReport() void
    }
    class Category {
        <<enumeration>>
        WORK
        STUDY
        SPORT
        MEDICINE
        LEISURE
    }
    AlarmManager "1" *-- "many" Alarm
    Alarm "1" *-- "1" SoundProfile
    Alarm "1" --> "1" Category
    AlarmManager "1" --> "1" SleepTracker
    SnoozeHandler ..> Alarm : modifica
    SnoozeHandler ..> SleepTracker : notifica
    ---

## 7. Criterios de Autoevaluación

Basándome en los requisitos estipulados en la rúbrica de la práctica, evalúo los entregables de la siguiente manera:

* **Modularización y Claridad (Excelente):** El código se encuentra estrictamente segmentado en paquetes limpios (`model` y `service`). No existen métodos masivos y los nombres reflejan exactamente su intención de negocio.
* **Encapsulación y Coherencia (Excelente):** Se han protegido todos los atributos críticos como privados. La coherencia horaria se valida mediante excepciones en los mutadores, impidiendo estados corruptos en los objetos.
* **Cumplimiento de Funcionalidades (Excelente):** Se cubren todos los requisitos obligatorios (crear, borrar, activar, desactivar, repetición flexible y snooze) y se han integrado de forma nativa 3 funcionalidades avanzadas (Alarmas Inteligentes, Despertar Circadiano y Perfil de Sueño).
* **Uso de Git y Estructura (Excelente):** El repositorio cuenta con el árbol de GitFlow completo (`main`, `develop` y ramas `feature/`), utilizando un historial de commits descriptivos bajo el estándar internacional de Conventional Commits.
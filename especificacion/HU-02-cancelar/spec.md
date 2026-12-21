# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar mis reservas de laboratorio **para** liberar el espacio cuando no lo necesite.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva activa, cuando la cancela con al menos una hora de anticipación antes del inicio, entonces el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?] Con al menos una hora antes del inicio
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?] El laboratorio queda libre en ese horario, la reserva deja de contar para el límite del estudiante
  
- **CA-07 · Cancelación tardía.**  - **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva activa, cuando intenta cancelarla con menos de una hora de anticipación antes del inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
  [NECESITA ACLARACIÓN: ¿cuál es el mensaje exacto cuando la cancelación es tardía?] El mensaje es: "Solo se puede cancelar con al menos 1 hora de anticipación"

  
- **CA-08 · Reserva de otra persona.** Dado que existe una reserva a nombre de otro estudiante, cuando un estudiante distinto intenta cancelarla, entonces el sistema rechaza la operación con el mensaje «Solo quien hizo la reserva puede cancelarla».
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?] No puede, el mensaje es "Solo quien hizo la reserva puede cancelarla"

  
- **CA-09 · Reserva inexistente.** Dado que no existe una reserva con el identificador indicado, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la operación con el mensaje «La reserva no existe».
 [NECESITA ACLARACIÓN: ¿cuál es el mensaje exacto que debe mostrar el sistema cuando la reserva no existe?] El mensaje debe ser: "La reserva no existe"

## Fuera de alcance

- [COMPLETAR: algo que esta historia NO incluye]

# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar mis reservas de laboratorio **para** liberar el espacio cuando no lo necesite.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva activa, cuando la cancela con al menos una hora de anticipación antes del inicio, entonces el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva activa, cuando intenta cancelarla con menos de una hora de anticipación antes del inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado que existe una reserva a nombre de otro estudiante, cuando un estudiante distinto intenta cancelarla, entonces el sistema rechaza la operación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado que no existe una reserva con el identificador indicado, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la operación con el mensaje «La reserva no existe».
## Fuera de alcance

- Cambiar el laboratorio, la fecha o la hora de una reserva existente

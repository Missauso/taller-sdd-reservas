# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe como parámetro (`LocalDateTime ahora`) en el método `cancelar`, nunca llamando a `LocalDateTime.now()`.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09):
  - `CA-07` (cancelación tardía, menos de 1 hora de anticipación): `IllegalStateException`.
  - `CA-08` (reserva de otro estudiante): `IllegalStateException`.
  - `CA-09` (reserva inexistente): `IllegalArgumentException`.
- Constante `ANTICIPACION_MINIMA_HORAS = 1` para evitar números mágicos en la validación de tiempo.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`, con al menos una prueba por cada criterio de aceptación (`CA-06` a `CA-09`).

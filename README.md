# PracticaSsi103 - Sistema de Gestión de Transporte

## Resumen de archivos

| Archivo | Tipo | Descripción |
|---|---|---|
| Vehiculo.java | Interface | `arrancar()`, `detener()`, `getInfo()` |
| Mantenible.java | Interface | `realizarMantenimiento()`, `getEstado()` |
| VehiculoBase.java | Clase abstracta | Implementa ambas interfaces, `getInfo()` abstracto |
| Auto.java | Clase concreta | `numeroPuertas`, `esElectrico` |
| Camion.java | Clase concreta | `capacidadToneladas`, `tieneRemolque` |
| Moto.java | Clase concreta | `cilindrada`, `tipoCasco` |
| PracticaSsi103.java | Main | Arreglo de 5 vehículos, los 4 pasos del punto 5 |

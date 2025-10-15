# Patrón de Niveles y Parseo en Java – SNOW BROS

Este documento describe cómo definir y leer niveles basados en un sistema de matriz.

---

## Formato de Nivel

- Cada nivel se representa como un **mapa de texto**, cada línea es una fila y cada carácter una posición horizontal.
- Símbolos principales:

| Símbolo | Significado                        |
|---------|------------------------------------|
| `D`     | Demonio                             |
| `T`     | Trol amarillo                       |
| `R`     | Rana                                 |
| `C`     | Calabaza                             |
| `F`     | Fantasma                             |
| `M`     | Moguera (jefe)                       |
| `K`     | Kamachi (jefe)                       |
| `J`     | Jugador (posición inicial)           |
| `-`     | Piso / plataforma                     |
| `|`     | Pared vertical                        |
| `@`     | Suelo o límite inferior del mapa      |
| Espacio | Aire / vacío                          |

---

## Ejemplo de Nivel (`FLOOR_1`)

```
|                |
|                |
|     D    D     |
|    --------    |
|  ------------  |
|  DD        DD  |
|-------  -------|
|    DD          |
|   ----------   |
|                |
|----  ----  ----|
|      J         |
|@@@@@@@@@@@@@@@@|
```

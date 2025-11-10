# Patrón de Niveles y Parseo en Java – SNOW BROS

Este documento describe cómo definir y leer niveles basados en un sistema de matriz en **Java**, usando la clase `GeneradorNivel`.

---

## Formato de Nivel

- Cada nivel se representa como un **mapa de texto**, donde cada línea es una fila (`y`) y cada carácter es una posición horizontal (`x`).
- Cada carácter se interpreta como un tipo de entidad u objeto en el nivel.
- Símbolos principales:

| Símbolo | Significado                                    |
|---------|------------------------------------------------|
| `D`     | Demonio                                        |
| `T`     | Trol amarillo                                  |
| `R`     | Rana de fuego                                  |
| `C`     | Calabaza                                       |
| `F`     | Fantasma                                       |
| `M`     | Moguera (jefe)                                 |
| `K`     | Kamakichi (jefe)                               |
| `J`     | Jugador (posición inicial)                     |
| `1`     | Pocion Azul                                    |
| `2`     | Pocion Verde                                   |
| `3`     | Pocion Roja                                    |
| `4`     | Vida Extra                                     |
| `5`     | Fruta                                          |
| `E`     | Escalera                                       |
| `S`     | Suelo Resbaladizo                              |
| `A`     | Trampa                                         |
| `-`     | Piso / plataforma                              |
| `|`     | Pared vertical                                 |
| `X`     | Pared destructible                             |
| `Q`     | Plataforma quebradiza                          |
| Espacio | Aire / vacío                                   |

---

## Reglas de Parseo

1. **Posición y escala**  
   - Cada celda se mapea a un tamaño fijo (`TILE_SIZE`) en píxeles.
   - La posición `worldX` se calcula como `x * TILE_SIZE`.
   - La posición `worldY` se calcula como `(altura_del_mapa - 1 - y) * TILE_SIZE` para invertir el eje Y y que el mapa se dibuje de abajo hacia arriba.

2. **Plataformas (`-`)**  
   - Se detectan bloques continuos de `-` y se determina su **altura vertical** contando cuántas filas consecutivas contienen `-` en esa columna.
   - Se crea una única `Plataforma` que cubre todo el rectángulo horizontal y vertical del bloque de `-`.

3. **Paredes (`|`)**  
   - Cada `|` genera un obstáculo vertical de un tile.

4. **Enemigos y jugador (`D`, `T`, `R`, `C`, `F`, `M`, `K`, `J`)**  
   - Si dos caracteres consecutivos iguales aparecen horizontalmente (ej. `DD`), se **crea un solo enemigo en la posición media entre ellos**.
   - Si hay cuatro caracteres iguales seguidos (`DDDD`), se crean dos enemigos distribuidos equitativamente entre las posiciones.
   - Cada entidad se marca como procesada para no duplicarla.

5. **Espacios y otros caracteres**  
   - Son ignorados y considerados aire/vacío.
   - Todos los caracteres procesados se marcan en la matriz `procesado` para evitar parseo repetido.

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
|----------------|
```

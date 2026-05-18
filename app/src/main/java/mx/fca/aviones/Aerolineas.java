package mx.fca.aviones;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Aerolineas {

    // Combina los 12 casos en una sola cuadrícula. Cada caso conserva su tamaño propio.
    public static Escenario todosJuntos() {
        ArrayList<Escenario> lista = getEscenarios();
        Collections.shuffle(lista);                  // orden aleatorio cada vez
        ArrayList<Avion> todos = new ArrayList<>();
        final int COLS_PER_ROW = 3;
        int totalCaseRows = (int) Math.ceil(lista.size() / (double) COLS_PER_ROW);
        int[] colWidths = new int[COLS_PER_ROW];
        int[] rowHeights = new int[totalCaseRows];

        for (int i = 0; i < lista.size(); i++) {
            Escenario escenario = lista.get(i);
            int colIndex = i % COLS_PER_ROW;
            int rowIndex = i / COLS_PER_ROW;
            colWidths[colIndex] = Math.max(colWidths[colIndex], escenario.cols);
            rowHeights[rowIndex] = Math.max(rowHeights[rowIndex], escenario.rows);
        }

        int[] xOffsets = new int[COLS_PER_ROW];
        int[] yOffsets = new int[totalCaseRows];
        int totalCols = 0;
        int totalRows = 0;

        for (int i = 0; i < COLS_PER_ROW; i++) {
            xOffsets[i] = totalCols;
            totalCols += colWidths[i];
        }

        for (int i = 0; i < totalCaseRows; i++) {
            yOffsets[i] = totalRows;
            totalRows += rowHeights[i];
        }

        for (int i = 0; i < lista.size(); i++) {
            Escenario escenario = lista.get(i);
            int ox = xOffsets[i % COLS_PER_ROW];
            int oy = yOffsets[i / COLS_PER_ROW];
            for (Avion a : escenario.aviones) {
                todos.add(new Avion(a.direccion, a.x + ox, a.y + oy));
            }
        }

        return new Escenario("Todos los casos", totalCols, totalRows, todos);
    }

    public static ArrayList<Escenario> getEscenarios() {
        ArrayList<Escenario> lista = new ArrayList<>();
        lista.add(unaColision());
        lista.add(encuentroCercano());
        lista.add(catastrofe());
        lista.add(reaccionEnCadena());
        lista.add(izquierdaYArriba());
        lista.add(todasDirecciones());
        lista.add(cuatroEnUno());
        lista.add(movimientoSimultaneo());
        lista.add(espacioConcurrido());
        lista.add(espacioPequeno());
        lista.add(espacioGrande());
        lista.add(pruebaFinal());
        return lista;
    }

    private static ArrayList<Avion> av(Avion... arr) {
        return new ArrayList<>(Arrays.asList(arr));
    }

    // 1. One collision — dos pares chocan en fila, otros vuelan libres
    private static Escenario unaColision() {
        return new Escenario("1. One collision", 8, 7, av(
            new Avion(Direccion.EAST, 0, 1),
            new Avion(Direccion.WEST, 6, 1),   // chocan en (3,1) paso 3
            new Avion(Direccion.EAST, 0, 4),
            new Avion(Direccion.WEST, 6, 4),   // chocan en (3,4) paso 3
            new Avion(Direccion.SOUTH, 1, 0),
            new Avion(Direccion.NORTH, 5, 6),
            new Avion(Direccion.SOUTH, 7, 0),
            new Avion(Direccion.NORTH, 2, 6)
        ));
    }

    // 2. Close encounter — cruces en distintos pasos (casi chocan, no chocan)
    // EAST(0,2) pasa por (4,2) en paso 4; SOUTH(4,0) pasa por (4,2) en paso 2 → near miss
    // WEST(7,5) pasa por (3,5) en paso 4; NORTH(3,7) pasa por (3,5) en paso 2 → near miss
    private static Escenario encuentroCercano() {
        return new Escenario("2. Close encounter", 9, 9, av(
            new Avion(Direccion.EAST,  0, 2),
            new Avion(Direccion.SOUTH, 4, 0),  // pasan por (4,2) en distintos pasos
            new Avion(Direccion.WEST,  7, 5),
            new Avion(Direccion.NORTH, 3, 7),  // pasan por (3,5) en distintos pasos
            new Avion(Direccion.EAST,  0, 7),
            new Avion(Direccion.WEST,  8, 1),
            new Avion(Direccion.SOUTH, 8, 0),
            new Avion(Direccion.NORTH, 0, 8)
        ));
    }

    // 3. Catastrophy — múltiples colisiones masivas en varios puntos
    private static Escenario catastrofe() {
        return new Escenario("3. Catastrophy", 9, 9, av(
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.WEST,  8, 4),
            new Avion(Direccion.SOUTH, 4, 0),
            new Avion(Direccion.NORTH, 4, 8),  // 4 juntos en (4,4) paso 4
            new Avion(Direccion.EAST,  0, 0),
            new Avion(Direccion.WEST,  8, 0),  // chocan en (4,0) paso 4
            new Avion(Direccion.EAST,  0, 8),
            new Avion(Direccion.WEST,  8, 8),  // chocan en (4,8) paso 4
            new Avion(Direccion.SOUTH, 1, 0),
            new Avion(Direccion.NORTH, 7, 8)
        ));
    }

    // 4. Chained reaction — colisiones en pasos 1, 2, 3 y 4 en cascada
    private static Escenario reaccionEnCadena() {
        return new Escenario("4. Chained reaction", 10, 9, av(
            new Avion(Direccion.EAST,  0, 1),
            new Avion(Direccion.WEST,  2, 1),  // paso 1: (1,1)
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.WEST,  4, 4),  // paso 2: (2,4)
            new Avion(Direccion.SOUTH, 6, 0),
            new Avion(Direccion.NORTH, 6, 6),  // paso 3: (6,3)
            new Avion(Direccion.EAST,  0, 7),
            new Avion(Direccion.WEST,  8, 7),  // paso 4: (4,7)
            new Avion(Direccion.SOUTH, 3, 0),
            new Avion(Direccion.NORTH, 9, 8),
            new Avion(Direccion.EAST,  0, 0),
            new Avion(Direccion.WEST,  9, 5)
        ));
    }

    // 5. Left and Up — aviones yendo WEST y NORTH con colisiones cruzadas
    // WEST(5,1) y NORTH(1,5): ambos llegan a (1,1) en paso 4
    // WEST(7,3) y NORTH(3,7): ambos llegan a (3,3) en paso 4
    private static Escenario izquierdaYArriba() {
        return new Escenario("5. Left and Up", 9, 9, av(
            new Avion(Direccion.WEST,  5, 1),
            new Avion(Direccion.NORTH, 1, 5),  // chocan en (1,1) paso 4
            new Avion(Direccion.WEST,  7, 3),
            new Avion(Direccion.NORTH, 3, 7),  // chocan en (3,3) paso 4
            new Avion(Direccion.WEST,  8, 0),
            new Avion(Direccion.WEST,  8, 6),
            new Avion(Direccion.NORTH, 0, 8),
            new Avion(Direccion.NORTH, 6, 8),
            new Avion(Direccion.WEST,  8, 8),
            new Avion(Direccion.NORTH, 8, 8)   // WEST y NORTH desde la esquina
        ));
    }

    // 6. All directions — aviones en las 4 direcciones con colisiones variadas
    private static Escenario todasDirecciones() {
        return new Escenario("6. All directions", 9, 9, av(
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.WEST,  8, 4),
            new Avion(Direccion.SOUTH, 4, 0),
            new Avion(Direccion.NORTH, 4, 8),  // 4 en (4,4) paso 4
            new Avion(Direccion.EAST,  0, 1),
            new Avion(Direccion.WEST,  8, 1),  // chocan en (4,1) paso 4
            new Avion(Direccion.SOUTH, 1, 0),
            new Avion(Direccion.NORTH, 1, 8),  // chocan en (1,4) paso 4
            new Avion(Direccion.EAST,  0, 7),
            new Avion(Direccion.WEST,  8, 7),  // chocan en (4,7) paso 4
            new Avion(Direccion.SOUTH, 7, 0),
            new Avion(Direccion.NORTH, 7, 8)   // chocan en (7,4) paso 4
        ));
    }

    // 7. 4-in-one — tres grupos de 4 aviones cada uno se juntan en un punto
    // Grupo 1 → (4,4) paso 4; Grupo 2 → (2,3) paso 2; Grupo 3 → (7,6) paso 2
    private static Escenario cuatroEnUno() {
        return new Escenario("7. 4-in-one", 10, 10, av(
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.WEST,  8, 4),
            new Avion(Direccion.SOUTH, 4, 0),
            new Avion(Direccion.NORTH, 4, 8),  // grupo 1 → (4,4) paso 4
            new Avion(Direccion.EAST,  0, 3),
            new Avion(Direccion.WEST,  4, 3),
            new Avion(Direccion.SOUTH, 2, 1),
            new Avion(Direccion.NORTH, 2, 5),  // grupo 2 → (2,3) paso 2
            new Avion(Direccion.EAST,  5, 6),
            new Avion(Direccion.WEST,  9, 6),
            new Avion(Direccion.SOUTH, 7, 4),
            new Avion(Direccion.NORTH, 7, 8)   // grupo 3 → (7,6) paso 2
        ));
    }

    // 8. Simultaneous movement — 4 pares independientes chocan todos en el paso 3
    // gap=6: (0,1)↔(6,1)→(3,1), (0,4)↔(6,4)→(3,4), (1,0)↔(1,6)→(1,3), (4,0)↔(4,6)→(4,3)
    // Extra cruce: EAST(0,6) y SOUTH(6,0) → ambos en (6,6) paso 6
    private static Escenario movimientoSimultaneo() {
        return new Escenario("8. Simultaneous movement", 7, 7, av(
            new Avion(Direccion.EAST,  0, 1),
            new Avion(Direccion.WEST,  6, 1),  // (3,1) paso 3
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.WEST,  6, 4),  // (3,4) paso 3
            new Avion(Direccion.SOUTH, 1, 0),
            new Avion(Direccion.NORTH, 1, 6),  // (1,3) paso 3
            new Avion(Direccion.SOUTH, 4, 0),
            new Avion(Direccion.NORTH, 4, 6),  // (4,3) paso 3
            new Avion(Direccion.EAST,  0, 6),
            new Avion(Direccion.SOUTH, 6, 0)   // (6,6) paso 6
        ));
    }

    // 9. Crowded airspace — espacio concurrido con 13 aviones en grilla 7x7
    private static Escenario espacioConcurrido() {
        return new Escenario("9. Crowded airspace", 7, 7, av(
            new Avion(Direccion.EAST,  0, 0),
            new Avion(Direccion.EAST,  0, 2),
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.EAST,  0, 6),
            new Avion(Direccion.WEST,  6, 1),
            new Avion(Direccion.WEST,  6, 3),
            new Avion(Direccion.WEST,  6, 5),
            new Avion(Direccion.SOUTH, 1, 0),
            new Avion(Direccion.SOUTH, 3, 0),
            new Avion(Direccion.SOUTH, 5, 0),
            new Avion(Direccion.NORTH, 1, 6),
            new Avion(Direccion.NORTH, 2, 6),
            new Avion(Direccion.NORTH, 4, 6)
        ));
    }

    // 10. Tiny space — cuatro aviones convergen al centro, extra en esquinas
    private static Escenario espacioPequeno() {
        return new Escenario("10. Tiny space", 5, 5, av(
            new Avion(Direccion.EAST,  0, 2),
            new Avion(Direccion.WEST,  4, 2),
            new Avion(Direccion.SOUTH, 2, 0),
            new Avion(Direccion.NORTH, 2, 4),  // 4 en (2,2) paso 2
            new Avion(Direccion.EAST,  0, 0),
            new Avion(Direccion.WEST,  4, 4),
            new Avion(Direccion.SOUTH, 4, 0),
            new Avion(Direccion.NORTH, 0, 4)
        ));
    }

    // 11. Large space — 22 aviones en grilla 12x12
    // Colisiones escalonadas en pasos 2, 3, 4 y 5
    private static Escenario espacioGrande() {
        return new Escenario("11. Large space", 12, 12, av(
            new Avion(Direccion.EAST,  0,  1),
            new Avion(Direccion.WEST,  10, 1),  // (5,1) paso 5
            new Avion(Direccion.EAST,  0,  5),
            new Avion(Direccion.WEST,  10, 5),  // (5,5) paso 5
            new Avion(Direccion.EAST,  0,  9),
            new Avion(Direccion.WEST,  10, 9),  // (5,9) paso 5
            new Avion(Direccion.SOUTH, 2,  0),
            new Avion(Direccion.NORTH, 2,  10), // (2,5) paso 5
            new Avion(Direccion.SOUTH, 8,  0),
            new Avion(Direccion.NORTH, 8,  10), // (8,5) paso 5
            new Avion(Direccion.EAST,  0,  3),
            new Avion(Direccion.WEST,  6,  3),  // (3,3) paso 3
            new Avion(Direccion.EAST,  0,  7),
            new Avion(Direccion.WEST,  4,  7),  // (2,7) paso 2
            new Avion(Direccion.SOUTH, 5,  0),
            new Avion(Direccion.NORTH, 5,  6),  // (5,3) paso 3
            new Avion(Direccion.SOUTH, 10, 0),
            new Avion(Direccion.NORTH, 10, 6),  // (10,3) paso 3
            new Avion(Direccion.EAST,  0,  11),
            new Avion(Direccion.WEST,  11, 0),
            new Avion(Direccion.SOUTH, 0,  0),
            new Avion(Direccion.NORTH, 11, 11)
        ));
    }

    // 12. Final test — escenario complejo con ~20 aviones en 10x10
    private static Escenario pruebaFinal() {
        return new Escenario("12. Final test", 10, 10, av(
            new Avion(Direccion.EAST,  0, 4),
            new Avion(Direccion.WEST,  8, 4),
            new Avion(Direccion.SOUTH, 4, 0),
            new Avion(Direccion.NORTH, 4, 8),  // 4 en (4,4) paso 4
            new Avion(Direccion.EAST,  0, 0),
            new Avion(Direccion.WEST,  6, 0),  // (3,0) paso 3
            new Avion(Direccion.SOUTH, 7, 0),
            new Avion(Direccion.NORTH, 7, 6),  // (7,3) paso 3
            new Avion(Direccion.EAST,  1, 3),
            new Avion(Direccion.SOUTH, 3, 1),  // (3,3) paso 2 (cruce)
            new Avion(Direccion.WEST,  7, 7),
            new Avion(Direccion.NORTH, 5, 9),  // (5,7) paso 2 (cruce)
            new Avion(Direccion.EAST,  0, 2),
            new Avion(Direccion.WEST,  8, 2),  // (4,2) paso 4
            new Avion(Direccion.SOUTH, 2, 0),
            new Avion(Direccion.NORTH, 2, 8),  // (2,4) paso 4
            new Avion(Direccion.EAST,  0, 6),
            new Avion(Direccion.WEST,  8, 6),  // (4,6) paso 4
            new Avion(Direccion.SOUTH, 6, 0),
            new Avion(Direccion.NORTH, 6, 8),  // (6,4) paso 4
            new Avion(Direccion.EAST,  0, 9),
            new Avion(Direccion.NORTH, 9, 9)
        ));
    }
}

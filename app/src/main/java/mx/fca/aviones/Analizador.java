package mx.fca.aviones;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Analizador {

    static HashMap<Integer, Plano> memoria = new HashMap<>();

    public static Plano inicializa(Plano plano) {
        memoria.clear();
        memoria.put(0, plano);
        return plano;
    }

    public static Plano next(int noPaso, Plano plano) {
        if (plano.aviones.isEmpty()) {
            return plano;
        }

        if (memoria.containsKey(noPaso)) {
            return memoria.get(noPaso);
        }

        // Move all planes, creating new Avion objects (no mutation of previous state)
        ArrayList<Avion> nuevosAviones = new ArrayList<>();
        for (Avion avion : plano.aviones) {
            int newX = avion.x;
            int newY = avion.y;
            switch (avion.direccion) {
                case NORTH: newY -= 1; break;
                case SOUTH: newY += 1; break;
                case EAST:  newX += 1; break;
                case WEST:  newX -= 1; break;
            }
            if (newX >= 0 && newX < plano.gridCols && newY >= 0 && newY < plano.gridRows) {
                nuevosAviones.add(new Avion(avion.direccion, newX, newY));
            }
        }

        // Detect collisions: group by position, flag any position with 2+ planes
        HashMap<String, Integer> posCount = new HashMap<>();
        for (Avion a : nuevosAviones) {
            String key = a.x + "," + a.y;
            posCount.put(key, posCount.getOrDefault(key, 0) + 1);
        }
        ArrayList<Colision> colisiones = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : posCount.entrySet()) {
            if (entry.getValue() >= 2) {
                String[] parts = entry.getKey().split(",");
                colisiones.add(new Colision(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
            }
        }

        // Remove planes that collided — they don't continue after impact
        ArrayList<Avion> sobrevivientes = new ArrayList<>();
        for (Avion a : nuevosAviones) {
            String key = a.x + "," + a.y;
            if (posCount.getOrDefault(key, 0) < 2) {
                sobrevivientes.add(a);
            }
        }

        Plano planoNuevo = new Plano(
                noPaso,
                sobrevivientes,
                colisiones,
                plano.totalColisiones + colisiones.size(),
                plano.gridCols,
                plano.gridRows
        );
        memoria.put(noPaso, planoNuevo);
        return planoNuevo;
    }

    public static Plano prev(int noPaso) {
        return memoria.get(noPaso);
    }
}

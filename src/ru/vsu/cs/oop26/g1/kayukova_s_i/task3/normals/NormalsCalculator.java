package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.normals;

import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Model;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.NormalizedModel;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Polygon;

import java.util.ArrayList;

public class NormalsCalculator {

    private static final float DEGENERATE_EPS = 1e-8f;

    public static NormalizedModel calculate(Model model) {
        NormalizedModel result = new NormalizedModel(model);

        for (Polygon polygon : model.polygons) {
            Vector3f normal = calculatePolygonNormal(model, polygon);
            result.normals.add(normal);

            Polygon copy = copyPolygon(polygon);
            assignNormalToAllVertices(copy, result.normals.size() - 1);
            result.polygons.add(copy);
        }

        return result;
    }

    private static Vector3f calculatePolygonNormal(Model model, Polygon polygon) {
        ArrayList<Integer> idx = polygon.getVertexIndices();

        if (idx.size() < 3) {
            throw new IllegalArgumentException(
                    "Polygon must have at least three vertices");
        }

        Vector3f v0 = model.vertices.get(idx.get(0));
        Vector3f v1 = model.vertices.get(idx.get(1));
        Vector3f v2 = model.vertices.get(idx.get(2));

        Vector3f edge1 = v1.sub(v0);
        Vector3f edge2 = v2.sub(v0);
        Vector3f normal = edge1.cross(edge2);

        if (normal.length() < DEGENERATE_EPS) {
            throw new IllegalArgumentException(
                    "Degenerate polygon (zero area)");
        }
        return normal.normalize();
    }

    private static void assignNormalToAllVertices(Polygon polygon, int normalIndex) {
        ArrayList<Integer> normalIndices = new ArrayList<>();
        for (int i = 0; i < polygon.getVertexIndices().size(); i++) {
            normalIndices.add(normalIndex);
        }
        polygon.setNormalIndices(normalIndices);
    }

    private static Polygon copyPolygon(Polygon polygon) {
        Polygon copy = new Polygon();
        copy.setVertexIndices(new ArrayList<>(polygon.getVertexIndices()));
        if (!polygon.getTextureVertexIndices().isEmpty()) {
            copy.setTextureVertexIndices(
                    new ArrayList<>(polygon.getTextureVertexIndices()));
        }
        return copy;
    }
}
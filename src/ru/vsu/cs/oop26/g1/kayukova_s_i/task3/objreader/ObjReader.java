package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.objreader;

import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector2f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Model;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Polygon;

import java.util.ArrayList;

public class ObjReader {

    public static Model read(String fileContent) {
        Model model = new Model();

        String[] lines = fileContent.split("\\r?\\n");
        int lineIndex = 0;

        for (String rawLine : lines) {
            lineIndex++;
            String line = rawLine.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            String[] parts = line.split("\\s+");
            switch (parts[0]) {
                case "v" -> model.vertices.add(parseVector3(parts, lineIndex));
                case "vt" -> model.textureVertices.add(parseVector2(parts, lineIndex));
                case "vn" -> model.normals.add(parseVector3(parts, lineIndex));
                case "f" -> model.polygons.add(parseFace(parts, model, lineIndex));
                default -> { /* игнорируем прочие директивы */ }
            }
        }

        return model;
    }

    private static Vector3f parseVector3(String[] parts, int lineIndex) {
        if (parts.length < 4) {
            throw new ObjReaderException("Too few arguments for vertex.", lineIndex);
        }
        try {
            return new Vector3f(
                    Float.parseFloat(parts[1]),
                    Float.parseFloat(parts[2]),
                    Float.parseFloat(parts[3]));
        } catch (NumberFormatException e) {
            throw new ObjReaderException("Failed to parse float value.", lineIndex);
        }
    }

    private static Vector2f parseVector2(String[] parts, int lineIndex) {
        if (parts.length < 3) {
            throw new ObjReaderException("Too few arguments for texture vertex.", lineIndex);
        }
        try {
            return new Vector2f(
                    Float.parseFloat(parts[1]),
                    Float.parseFloat(parts[2]));
        } catch (NumberFormatException e) {
            throw new ObjReaderException("Failed to parse float value.", lineIndex);
        }
    }

    private static Polygon parseFace(String[] parts, Model model, int lineIndex) {
        if (parts.length < 4) {
            throw new ObjReaderException("Face must have at least 3 vertices.", lineIndex);
        }

        ArrayList<Integer> vertexIndices = new ArrayList<>();
        ArrayList<Integer> textureIndices = new ArrayList<>();
        ArrayList<Integer> normalIndices = new ArrayList<>();

        for (int i = 1; i < parts.length; i++) {
            String[] tokens = parts[i].split("/", -1);

            vertexIndices.add(normalizeIndex(
                    Integer.parseInt(tokens[0]),
                    model.vertices.size(),
                    lineIndex));

            if (tokens.length > 1 && !tokens[1].isEmpty()) {
                textureIndices.add(normalizeIndex(
                        Integer.parseInt(tokens[1]),
                        model.textureVertices.size(),
                        lineIndex));
            }

            if (tokens.length > 2 && !tokens[2].isEmpty()) {
                normalIndices.add(normalizeIndex(
                        Integer.parseInt(tokens[2]),
                        model.normals.size(),
                        lineIndex));
            }
        }

        Polygon polygon = new Polygon();
        polygon.setVertexIndices(vertexIndices);
        if (!textureIndices.isEmpty()) {
            polygon.setTextureVertexIndices(textureIndices);
        }
        if (!normalIndices.isEmpty()) {
            polygon.setNormalIndices(normalIndices);
        }
        return polygon;
    }

    /** OBJ: -1 = последний элемент, 1 = первый. Возвращаем 0-based. */
    private static int normalizeIndex(int raw, int size, int lineIndex) {
        int idx = raw < 0 ? size + raw : raw - 1;
        if (idx < 0 || idx >= size) {
            throw new ObjReaderException(
                    "Vertex index " + raw + " out of range (size=" + size + ").",
                    lineIndex);
        }
        return idx;
    }
}
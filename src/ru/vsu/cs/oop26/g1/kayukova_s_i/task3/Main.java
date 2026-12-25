package ru.vsu.cs.oop26.g1.kayukova_s_i.task3;

import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Model;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.NormalizedModel;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.normals.NormalsCalculator;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.objreader.ObjReader;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.objwriter.ObjWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {

        Path input = Path.of("pyramid.obj");
        String content = Files.readString(input);

        Model before = ObjReader.read(content);

        System.out.println("=== BEFORE ===");
        System.out.println("Vertices : " + before.vertices.size());
        System.out.println("Normals  : " + before.normals.size());
        System.out.println("Polygons : " + before.polygons.size());
        System.out.println("First normal: "
                + (before.normals.isEmpty() ? "none" : before.normals.get(0)));

        NormalizedModel after = NormalsCalculator.calculate(before);

        System.out.println("\n=== AFTER ===");
        System.out.println("Vertices : " + after.vertices.size());
        System.out.println("Normals  : " + after.normals.size());
        System.out.println("Polygons : " + after.polygons.size());

        System.out.println("\nNormals per polygon:");
        for (int i = 0; i < after.polygons.size(); i++) {
            int nIdx = after.polygons.get(i).getNormalIndices().get(0);
            Vector3f n = after.normals.get(nIdx);
            System.out.printf("  polygon %d -> normal (%.2f, %.2f, %.2f)%n",
                    i, n.x, n.y, n.z);
        }

        Files.writeString(Path.of("pyramid_after.obj"), ObjWriter.write(after));
        System.out.println("\nSaved: pyramid_after.obj");
    }
}
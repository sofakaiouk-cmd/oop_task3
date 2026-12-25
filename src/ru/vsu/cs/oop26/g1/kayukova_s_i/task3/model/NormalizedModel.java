package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model;

import java.util.ArrayList;

public class NormalizedModel extends Model {

    public NormalizedModel(Model model) {
        vertices = new ArrayList<>(model.vertices);
        textureVertices = new ArrayList<>(model.textureVertices);
        normals = new ArrayList<>(); // нормали считаем заново
        polygons = new ArrayList<>();
    }
}
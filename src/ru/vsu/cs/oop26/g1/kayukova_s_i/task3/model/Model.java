package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model;

import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector2f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;

import java.util.ArrayList;

public class Model {
    public ArrayList<Vector3f> vertices = new ArrayList<>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<>();
    public ArrayList<Vector3f> normals = new ArrayList<>();
    public ArrayList<Polygon> polygons = new ArrayList<>();
}
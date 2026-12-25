package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model;

import org.junit.Test;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;

import static org.junit.Assert.*;

public class NormalizedModelTest {

    @Test
    public void constructorCopiesVerticesAndDropsOldNormals() {
        Model source = new Model();
        source.vertices.add(new Vector3f(0, 0, 0));
        source.vertices.add(new Vector3f(1, 0, 0));
        source.vertices.add(new Vector3f(0, 1, 0));
        source.normals.add(new Vector3f(9, 9, 9)); // «мусорная» нормаль из файла

        NormalizedModel m = new NormalizedModel(source);

        assertEquals(3, m.vertices.size());
        assertEquals(0, m.normals.size());
        assertEquals(0, m.polygons.size());
    }
}
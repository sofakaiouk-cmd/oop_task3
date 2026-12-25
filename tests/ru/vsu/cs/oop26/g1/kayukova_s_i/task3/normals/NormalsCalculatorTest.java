package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.normals;

import org.junit.Test;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Model;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.NormalizedModel;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Polygon;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.*;

public class NormalsCalculatorTest {

    private Model triangle(Vector3f a, Vector3f b, Vector3f c) {
        Model m = new Model();
        m.vertices.add(a);
        m.vertices.add(b);
        m.vertices.add(c);
        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        m.polygons.add(p);
        return m;
    }

    @Test
    public void normalInXYPlanePointsAlongZ() {
        Model m = triangle(
                new Vector3f(0, 0, 0),
                new Vector3f(1, 0, 0),
                new Vector3f(0, 1, 0));
        NormalizedModel out = NormalsCalculator.calculate(m);

        assertEquals(1, out.normals.size());
        assertTrue(out.normals.get(0).equals(new Vector3f(0, 0, 1)));
        assertEquals(Arrays.asList(0, 0, 0),
                out.polygons.get(0).getNormalIndices());
    }

    @Test
    public void normalInXZPlanePointsAlongMinusY() {
        Model m = triangle(
                new Vector3f(0, 0, 0),
                new Vector3f(1, 0, 0),
                new Vector3f(0, 0, 1));
        NormalizedModel out = NormalsCalculator.calculate(m);

        assertTrue(out.normals.get(0).equals(new Vector3f(0, -1, 0)));
    }

    @Test
    public void normalsFromInputFileAreIgnored() {
        Model m = triangle(
                new Vector3f(0, 0, 0),
                new Vector3f(1, 0, 0),
                new Vector3f(0, 1, 0));
        m.normals.add(new Vector3f(0.5f, 0.5f, 0.5f));

        NormalizedModel out = NormalsCalculator.calculate(m);

        assertEquals(1, out.normals.size());
        assertTrue(out.normals.get(0).equals(new Vector3f(0, 0, 1)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void degenerateTriangleThrows() {
        Model m = triangle(
                new Vector3f(0, 0, 0),
                new Vector3f(1, 0, 0),
                new Vector3f(2, 0, 0));
        NormalsCalculator.calculate(m);
    }

    @Test(expected = IllegalArgumentException.class)
    public void polygonWithLessThanThreeVerticesThrows() {
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1)));
        m.polygons.add(p);
        NormalsCalculator.calculate(m);
    }

    @Test
    public void flatQuadGetsOneSharedNormal() {
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        m.polygons.add(p);

        NormalizedModel out = NormalsCalculator.calculate(m);

        assertEquals(1, out.normals.size());
        assertTrue(out.normals.get(0).equals(new Vector3f(0, 0, 1)));
        assertEquals(Arrays.asList(0, 0, 0, 0),
                out.polygons.get(0).getNormalIndices());
    }

    @Test
    public void inputModelIsNotMutated() {
        Model m = triangle(
                new Vector3f(0, 0, 0),
                new Vector3f(1, 0, 0),
                new Vector3f(0, 1, 0));
        int before = m.normals.size();

        NormalsCalculator.calculate(m);

        assertEquals(before, m.normals.size());
        assertTrue(m.polygons.get(0).getNormalIndices().isEmpty());
    }
}
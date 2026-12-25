package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.normals;

import org.junit.Test;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math.Vector3f;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Model;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.NormalizedModel;
import ru.vsu.cs.oop26.g1.kayukova_s_i.task3.model.Polygon;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.*;

public class PyramidNormalsTest {

    private Model pyramid() {
        Model m = new Model();
        m.vertices.add(new Vector3f( 0,  1,  0)); // 0 apex
        m.vertices.add(new Vector3f(-1, -1, -1)); // 1
        m.vertices.add(new Vector3f( 1, -1, -1)); // 2
        m.vertices.add(new Vector3f( 1, -1,  1)); // 3
        m.vertices.add(new Vector3f(-1, -1,  1)); // 4

        addFace(m, 0, 2, 1);
        addFace(m, 0, 3, 2);
        addFace(m, 0, 4, 3);
        addFace(m, 0, 1, 4);
        addFace(m, 1, 3, 4);
        addFace(m, 1, 2, 3);
        return m;
    }

    private void addFace(Model m, int a, int b, int c) {
        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(a, b, c)));
        m.polygons.add(p);
    }

    @Test
    public void pyramidHasSixNormals() {
        NormalizedModel out = NormalsCalculator.calculate(pyramid());
        assertEquals(6, out.normals.size());
    }

    @Test
    public void sideNormalsPointUp() {
        NormalizedModel out = NormalsCalculator.calculate(pyramid());
        for (int i = 0; i < 4; i++) {
            Vector3f n = out.normals.get(i);
            assertTrue("side normal #" + i + " must point up, got " + n,
                    n.y > 0.3f);
        }
    }

    @Test
    public void baseNormalsPointDown() {
        NormalizedModel out = NormalsCalculator.calculate(pyramid());
        for (int i = 4; i < 6; i++) {
            Vector3f n = out.normals.get(i);
            assertTrue("base normal #" + i + " must be (0,-1,0), got " + n,
                    n.equals(new Vector3f(0, -1, 0)));
        }
    }

    @Test
    public void allNormalsAreUnitLength() {
        NormalizedModel out = NormalsCalculator.calculate(pyramid());
        for (Vector3f n : out.normals) {
            assertEquals(1f, n.length(), 1e-5f);
        }
    }

    @Test
    public void allPolygonsHaveNormalIndices() {
        NormalizedModel out = NormalsCalculator.calculate(pyramid());
        for (Polygon p : out.polygons) {
            assertEquals(p.getVertexIndices().size(),
                    p.getNormalIndices().size());
        }
    }
}
package ru.vsu.cs.oop26.g1.kayukova_s_i.task3.math;

public class Vector3f {
    public float x, y, z;

    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3f sub(Vector3f o) {
        return new Vector3f(x - o.x, y - o.y, z - o.z);
    }

    public Vector3f cross(Vector3f o) {
        return new Vector3f(
                y * o.z - z * o.y,
                z * o.x - x * o.z,
                x * o.y - y * o.x);
    }

    public float length() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public Vector3f normalize() {
        float len = length();
        if (len < 1e-8f) {
            throw new IllegalArgumentException("Zero-length vector");
        }
        return new Vector3f(x / len, y / len, z / len);
    }

    public boolean equals(Vector3f other) {
        final float eps = 1e-7f;
        return Math.abs(x - other.x) < eps
                && Math.abs(y - other.y) < eps
                && Math.abs(z - other.z) < eps;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }
}
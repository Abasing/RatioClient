/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.AxisAngle4f
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import net.badlion.a.df;
import net.badlion.clientcommon.util.I;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public final class bi {
    public static final Matrix4fc cGL = new Matrix4f();
    public static final Vector2fc cGM = new Vector2f();
    public static final Vector2ic cGN = new Vector2i();
    public static final Vector3fc cGO = new Vector3f();
    public static final Vector4fc cGP = new Vector4f();
    public static final Vector3dc cGQ = new Vector3d();

    private bi() {
    }

    public static Vector2f bBO() {
        return bi.bBX().cDG.bAH().zero();
    }

    public static Vector2f ae(float f2, float f3) {
        return bi.bBX().cDG.bAH().set(f2, f3);
    }

    public static Vector2f a(Vector2fc vector2fc) {
        return bi.bBX().cDG.bAH().set(vector2fc);
    }

    public static Vector2i bBP() {
        return bi.bBX().cDH.bAH().zero();
    }

    public static Vector2i cc(int n2, int n3) {
        return bi.bBX().cDH.bAH().set(n2, n3);
    }

    public static Vector2i b(Vector2ic vector2ic) {
        return bi.bBX().cDH.bAH().set(vector2ic);
    }

    public static Vector3f bBQ() {
        return bi.bBX().cDI.bAH().zero();
    }

    public static Vector3f N(float f2, float f3, float f4) {
        return bi.bBX().cDI.bAH().set(f2, f3, f4);
    }

    public static Vector3f i(Vector3fc vector3fc) {
        return bi.bBX().cDI.bAH().set(vector3fc);
    }

    public static Vector3i bBR() {
        return bi.bBX().cDJ.bAH().zero();
    }

    public static Vector3i as(int n2, int n3, int n4) {
        return bi.bBX().cDJ.bAH().set(n2, n3, n4);
    }

    public static Vector3i b(Vector3ic vector3ic) {
        return bi.bBX().cDJ.bAH().set(vector3ic);
    }

    public static Vector3d bBS() {
        return bi.bBX().cDK.bAH().zero();
    }

    public static Vector3d Z(double d2, double d3, double d4) {
        return bi.bBX().cDK.bAH().set(d2, d3, d4);
    }

    public static Vector3d l(Vector3dc vector3dc) {
        return bi.bBX().cDK.bAH().set(vector3dc);
    }

    public static Vector4f bBT() {
        return bi.bBX().cDL.bAH().zero();
    }

    public static Vector4f G(float f2, float f3, float f4, float f5) {
        return bi.bBX().cDL.bAH().set(f2, f3, f4, f5);
    }

    public static Vector4f a(Vector4fc vector4fc) {
        return bi.bBX().cDL.bAH().set(vector4fc);
    }

    public static AxisAngle4f bBU() {
        return bi.bBX().cDN.bAH().set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static AxisAngle4f H(float f2, float f3, float f4, float f5) {
        return bi.bBX().cDN.bAH().set(f2, f3, f4, f5);
    }

    public static Quaternionf bBV() {
        return bi.bBX().cDM.bAH().set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static Quaternionf a(AxisAngle4f axisAngle4f) {
        return bi.bBX().cDM.bAH().set(axisAngle4f);
    }

    public static Matrix4f bBW() {
        return bi.bBX().cDO.bAH().identity();
    }

    public static Matrix4f a(Matrix4fc matrix4fc) {
        return bi.bBX().cDO.bAH().set(matrix4fc);
    }

    public static Matrix4f e(FloatBuffer floatBuffer) {
        return bi.bBX().cDO.bAH().set(floatBuffer);
    }

    private static I bBX() {
        return df.gf().kY;
    }
}


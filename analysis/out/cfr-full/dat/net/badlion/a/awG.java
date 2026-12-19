/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.IntBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.badlion.a.XT;
import net.badlion.a.awd;
import net.badlion.a.awh;
import net.badlion.a.awj;
import net.badlion.a.awm;
import net.badlion.a.awn;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class awg {
    public static final int cjK = 16;
    public static final int cjL = 16;
    public static final int cjM = 48;
    private final Map<awj, awn> cjN = new LinkedHashMap<awj, awn>();
    private final Set<awj> cjO = new HashSet<awj>();
    private final awh cjP;

    public awg(awd awd2) {
        this.cjP = new awh(this, awd2);
    }

    @Nullable
    public awn a(awj awj2) {
        return this.cjN.get(awj2);
    }

    public void update() {
        this.cjP.update();
    }

    public void a(int n2, int n3, int n4, int n5, XT xT2) {
        this.cjP.d(xT2);
        Iterator<Map.Entry<awj, awn>> iterator = this.cjN.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<awj, awn> entry = iterator.next();
            awj awj2 = entry.getKey();
            awn awn2 = entry.getValue();
            if (awj2.J(n2, n3, n4, n5)) continue;
            iterator.remove();
            awn2.recycle();
        }
        int n6 = n2 + (n4 - n2) / 2;
        int n7 = n3 + (n5 - n3) / 2;
        int n8 = Math.max((n4 - n2) / 2, (n5 - n3) / 2);
        awj awj3 = new awj();
        for (int i2 = 0; i2 <= n8; ++i2) {
            for (int i3 = -i2; i3 <= i2; ++i3) {
                for (int i4 = -i2; i4 <= i2; ++i4) {
                    if (Math.abs(i3) != i2 && Math.abs(i4) != i2) continue;
                    int n9 = i3 + n6;
                    int n10 = i4 + n7;
                    if (n9 < n2 || n9 > n4 || n10 < n3 || n10 > n5) continue;
                    awj3.bG(n9, n10);
                    if (!this.cjO.contains(awj3) && this.cjN.containsKey(awj3)) continue;
                    this.cjP.c(new awj(n9, n10));
                }
            }
        }
        this.cjO.clear();
    }

    public void bF(int n2, int n3) {
        this.cjO.add(awj.bH(n2, n3));
    }

    public void a(awj awj2, awn awn2) {
        this.cjN.put(awj2, awn2);
    }

    public void clear() {
        for (awn awn2 : this.cjN.values()) {
            awn2.recycle();
        }
        this.cjN.clear();
        this.cjP.clear();
    }

    public void cleanUp() {
        IntBuffer intBuffer = IntBuffer.allocate(this.cjN.size());
        for (awn awn2 : this.cjN.values()) {
            if (awn2.Da() == awm.ckh.Da()) continue;
            intBuffer.put(awn2.Da());
        }
        intBuffer.flip();
        this.cjN.clear();
        this.cjP.clear();
        GL11.glDeleteTextures((IntBuffer)intBuffer);
    }
}


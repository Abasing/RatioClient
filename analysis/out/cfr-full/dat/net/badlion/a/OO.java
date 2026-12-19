/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.NH;
import net.badlion.a.NJ;
import net.badlion.a.PM;
import net.badlion.a.aCN;
import org.joml.Vector3fc;

public class Oo
extends NH {
    private static final PM aDc = NJ.dk("lightning_boots");

    public Oo(aCN aCN2) {
        super(false);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.aCp = 0xF000F0;
        this.aCl = threadLocalRandom.nextInt(1, 5);
        this.aCo.set(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha());
        this.aCm = this.Vh = threadLocalRandom.nextFloat() * (float)Math.PI;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        NH.a(aDc, this.aCn);
    }

    @Override
    public void tick() {
        super.tick();
        this.aCo.w *= 0.75f;
    }

    @Override
    public void a(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 0.5f) * 0.2f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.size = threadLocalRandom.nextFloat() * 0.4f;
    }
}


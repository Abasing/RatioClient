/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XG;
import net.badlion.a.db;

public class aew {
    private final float aZn;
    private final float aZo;
    private final double x;
    private final double y;
    private final double z;
    private final double aZp;

    public aew(float f2, float f3, double d2, double d3, double d4, double d5) {
        this.aZn = f2;
        this.aZo = f3;
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.aZp = d5;
    }

    public static aew avl() {
        return new aew(db.minecraft.getRenderManager().acv(), db.minecraft.getRenderManager().acw(), db.minecraft.getRenderManager().acs(), db.minecraft.getRenderManager().act(), db.minecraft.getRenderManager().acu(), db.minecraft.getRenderManager().acB());
    }

    public boolean a(aew aew2) {
        if (aew2 == null) {
            return false;
        }
        return XG.F(this.aZn, aew2.aZn, 1.0) && XG.F(this.aZo, aew2.aZo, 1.0) && XG.F(this.x, aew2.x, 4.0) && XG.F(this.y, aew2.y, 4.0) && XG.F(this.z, aew2.z, 4.0) && XG.F(this.aZp, aew2.aZp, 1.0E-4);
    }
}


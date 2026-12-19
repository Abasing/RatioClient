/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.NH;
import net.badlion.a.Wa;
import net.badlion.a.Wb;
import net.badlion.a.aCU;
import net.badlion.a.aCZ;
import net.badlion.a.aEJ;
import net.badlion.a.aFg;
import net.badlion.a.aFj;
import net.badlion.a.aNM;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bi;
import org.joml.Math;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class aFs
extends aFg<a> {
    @Override
    protected void a(a a2, aEJ.a<?> a3) {
        if (a2.cyb.cB()) {
            return;
        }
        aCZ aCZ2 = a2.cyb;
        int n2 = 1;
        aNM aNM2 = db.getInstance().eY().a(a2.Cf.brK());
        if (aNM2 != null) {
            n2 = aNM2.bHT();
        }
        Wa wa2 = aCZ2.ls().Zw();
        Wb wb2 = wa2.a(Wa.a.BIPED_BODY);
        Vector3f vector3f = aCZ2.a(wb2, new Vector3f());
        vector3f.add(0.0f, a2.offsetY, -0.75f);
        float f2 = 270.0f - a2.cyj;
        f2 = a2.aJn ? f2 : -f2;
        Quaternionf quaternionf = bi.a(bi.H(Math.toRadians((float)f2), 0.0f, 0.8f, 0.0f));
        float f3 = db.minecraft.UR().ake();
        float f4 = aCZ2.btl() + (aCZ2.btm() - aCZ2.btl()) * f3;
        Quaternionf quaternionf2 = bi.a(bi.H(-Math.toRadians((float)f4), 0.0f, 1.0f, 0.0f));
        vector3f.rotate((Quaternionfc)quaternionf);
        vector3f.rotate((Quaternionfc)quaternionf2);
        vector3f.add((float)aCZ2.btb(), (float)aCZ2.btc(), (float)aCZ2.btd());
        for (int i2 = 0; i2 < n2; ++i2) {
            Object obj = a3.b(a2);
            ((NH)obj).a((Vector3fc)new Vector3f((Vector3fc)vector3f));
            this.a((NH)obj);
        }
    }

    public static class a
    extends aFj {
        public final float cyj;
        public final float offsetY;
        public final boolean aJn;

        public a(aCU aCU2, aCZ aCZ2, float f2, float f3, boolean bl2) {
            super(aCU2, aCZ2);
            this.cyj = f2;
            this.offsetY = f3;
            this.aJn = bl2;
        }
    }
}


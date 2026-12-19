/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.BitSet;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;
import net.badlion.clientcommon.util.aF;

public class avB
implements e {
    private final BitSet ciM = new BitSet(64);
    private long ciN = System.nanoTime();
    private int count = 0;

    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        long l2 = System.nanoTime();
        while (l2 - this.ciN > 10000000L) {
            this.bjw();
            if (this.count < 64) {
                int n2 = ThreadLocalRandom.current().nextInt(2) + 3;
                if (this.ciM.get(avB.ap(n2, 7))) {
                    while (this.ciM.get(avB.ap(n2 = ThreadLocalRandom.current().nextInt(8), 7))) {
                    }
                }
                this.ciM.set(avB.ap(n2, 7));
                ++this.count;
            }
            this.ciN += 10000000L;
        }
        aF.glPushMatrix();
        f f3 = avo2.mz();
        aF.glScalef(f3.getWidth() / 8.0f, f3.getHeight() / 8.0f, 1.0f);
        aF.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
        aF.glTranslatef(-8.0f, -8.0f, 0.0f);
        this.H(aCN2);
        aF.glPopMatrix();
    }

    private void H(aCN aCN2) {
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 8; ++i3) {
                if (!this.ciM.get(avB.ap(i2, i3))) continue;
                gI.a((float)i2, (float)i3, 1.0f, 1.0f, aCN2);
            }
        }
    }

    private void bjw() {
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 8; ++i3) {
                boolean bl2;
                boolean bl3;
                boolean bl4 = this.ciM.get(avB.ap(i2, i3));
                if (!bl4) continue;
                boolean bl5 = bl3 = i3 == 0;
                if (bl3) continue;
                boolean bl6 = this.ciM.get(avB.ap(i2, i3 - 1));
                if (!bl6) {
                    this.ciM.set(avB.ap(i2, i3 - 1));
                    this.ciM.clear(avB.ap(i2, i3));
                    continue;
                }
                if (i2 > 0 && !(bl2 = this.ciM.get(avB.ap(i2 - 1, i3 - 1)))) {
                    this.ciM.set(avB.ap(i2 - 1, i3 - 1));
                    this.ciM.clear(avB.ap(i2, i3));
                    continue;
                }
                if (i2 >= 7 || (bl2 = this.ciM.get(avB.ap(i2 + 1, i3 - 1)))) continue;
                this.ciM.set(avB.ap(i2 + 1, i3 - 1));
                this.ciM.clear(avB.ap(i2, i3));
            }
        }
    }

    private static int ap(int n2, int n3) {
        return n3 * 8 + n2;
    }
}


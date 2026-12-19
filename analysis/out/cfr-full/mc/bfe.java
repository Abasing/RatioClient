/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import java.nio.ByteBuffer;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bfe {
    public void a(bfd bfd22) {
        bfd bfd22;
        if (bfd22.h() > 0) {
            int cfr_renamed_7;
            Object cfr_renamed_5;
            bmu bmu2 = bfd22.g();
            int cfr_renamed_0 = bmu2.g();
            ByteBuffer cfr_renamed_2 = bfd22.f();
            List<bmv> cfr_renamed_4 = bmu2.h();
            block12: for (int i2 = 0; i2 < cfr_renamed_4.size(); ++i2) {
                bmv bmv2 = cfr_renamed_4.get(i2);
                cfr_renamed_5 = bmv2.b();
                int cfr_renamed_6 = bmv2.a().c();
                cfr_renamed_7 = bmv2.d();
                cfr_renamed_2.position(bmu2.d(i2));
                switch (_1.a[((Enum)cfr_renamed_5).ordinal()]) {
                    case 1: {
                        GL11.glVertexPointer((int)bmv2.c(), (int)cfr_renamed_6, (int)cfr_renamed_0, (ByteBuffer)cfr_renamed_2);
                        GL11.glEnableClientState((int)32884);
                        continue block12;
                    }
                    case 2: {
                        bqs.l(bqs.q + cfr_renamed_7);
                        GL11.glTexCoordPointer((int)bmv2.c(), (int)cfr_renamed_6, (int)cfr_renamed_0, (ByteBuffer)cfr_renamed_2);
                        GL11.glEnableClientState((int)32888);
                        bqs.l(bqs.q);
                        continue block12;
                    }
                    case 3: {
                        GL11.glColorPointer((int)bmv2.c(), (int)cfr_renamed_6, (int)cfr_renamed_0, (ByteBuffer)cfr_renamed_2);
                        GL11.glEnableClientState((int)32886);
                        continue block12;
                    }
                    case 4: {
                        GL11.glNormalPointer((int)cfr_renamed_6, (int)cfr_renamed_0, (ByteBuffer)cfr_renamed_2);
                        GL11.glEnableClientState((int)32885);
                    }
                }
            }
            GL11.glDrawArrays((int)bfd22.i(), (int)0, (int)bfd22.h());
            int n2 = cfr_renamed_4.size();
            block13: for (i2 = 0; i2 < n2; ++i2) {
                cfr_renamed_5 = cfr_renamed_4.get(i2);
                bmv.b b2 = ((bmv)cfr_renamed_5).b();
                cfr_renamed_7 = ((bmv)cfr_renamed_5).d();
                switch (b2) {
                    case a: {
                        GL11.glDisableClientState((int)32884);
                        continue block13;
                    }
                    case d: {
                        bqs.l(bqs.q + cfr_renamed_7);
                        GL11.glDisableClientState((int)32888);
                        bqs.l(bqs.q);
                        continue block13;
                    }
                    case c: {
                        GL11.glDisableClientState((int)32886);
                        bfl.G();
                        continue block13;
                    }
                    case b: {
                        GL11.glDisableClientState((int)32885);
                    }
                }
            }
        }
        bfd22.b();
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class anj
implements and,
aud {
    private static final Logger a = LogManager.getLogger();
    private Map<adg, dn> b = new ConcurrentHashMap<adg, dn>();
    private Set<adg> c = Collections.newSetFromMap(new ConcurrentHashMap());
    private final File d;
    private boolean e = false;

    public anj(File file) {
        this.d = file;
    }

    @Override
    public amy a(adm adm22, int n2, int n3) throws IOException {
        adm adm22;
        adg adg2 = new adg(n2, n3);
        dn cfr_renamed_0 = this.b.get(adg2);
        if (cfr_renamed_0 == null) {
            DataInputStream dataInputStream = ani.c(this.d, n2, n3);
            if (dataInputStream != null) {
                cfr_renamed_0 = dx.a(dataInputStream);
            } else {
                return null;
            }
        }
        return this.a(adm22, n2, n3, cfr_renamed_0);
    }

    protected amy a(adm adm2, int n2, int n3, dn dn2) {
        if (!dn2.b("Level", 10)) {
            a.error("Chunk file at " + n2 + "," + n3 + " is missing level data, skipping");
            return null;
        }
        cfr_renamed_1 = dn2.m("Level");
        if (!cfr_renamed_1.b("Sections", 9)) {
            a.error("Chunk file at " + n2 + "," + n3 + " is missing block data, skipping");
            return null;
        }
        amy amy2 = this.a(adm2, cfr_renamed_1);
        if (!amy2.a(n2, n3)) {
            a.error("Chunk file at " + n2 + "," + n3 + " is in the wrong location; relocating. (Expected " + n2 + ", " + n3 + ", got " + amy2.a + ", " + amy2.b + ")");
            cfr_renamed_1.a("xPos", n2);
            cfr_renamed_1.a("zPos", n3);
            amy2 = this.a(adm2, cfr_renamed_1);
        }
        return amy2;
    }

    @Override
    public void a(adm adm2, amy amy2) throws IOException, adn {
        adm2.I();
        try {
            dn dn2 = new dn();
            cfr_renamed_1 = new dn();
            dn2.a("Level", cfr_renamed_1);
            this.a(amy2, adm2, cfr_renamed_1);
            this.a(amy2.j(), dn2);
        }
        catch (Exception exception) {
            a.error("Failed to save chunk", (Throwable)exception);
        }
    }

    protected void a(adg adg2, dn dn2) {
        if (!this.c.contains(adg2)) {
            this.b.put(adg2, dn2);
        }
        auc.a().a(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean c() {
        if (this.b.isEmpty()) {
            if (this.e) {
                a.info("ThreadedAnvilChunkStorage ({}): All chunks are saved", new Object[]{this.d.getName()});
            }
            return false;
        }
        adg adg2 = this.b.keySet().iterator().next();
        try {
            this.c.add(adg2);
            dn dn2 = this.b.remove(adg2);
            if (dn2 != null) {
                try {
                    this.b(adg2, dn2);
                }
                catch (Exception exception) {
                    a.error("Failed to save chunk", (Throwable)exception);
                }
            }
            boolean bl2 = true;
            return bl2;
        }
        finally {
            this.c.remove(adg2);
        }
    }

    private void b(adg adg2, dn dn2) throws IOException {
        DataOutputStream dataOutputStream = ani.d(this.d, adg2.a, adg2.b);
        dx.a(dn2, (DataOutput)dataOutputStream);
        dataOutputStream.close();
    }

    @Override
    public void b(adm adm2, amy amy2) throws IOException {
    }

    @Override
    public void a() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void b() {
        try {
            this.e = true;
            while (this.c()) {
            }
        }
        finally {
            this.e = false;
        }
    }

    private void a(amy amy2, adm adm2, dn dn22) {
        dn22.a("V", (byte)1);
        dn22.a("xPos", amy2.a);
        dn22.a("zPos", amy2.b);
        dn22.a("LastUpdate", adm2.K());
        dn22.a("HeightMap", amy2.q());
        dn22.a("TerrainPopulated", amy2.t());
        dn22.a("LightPopulated", amy2.u());
        dn22.a("InhabitedTime", amy2.w());
        amz[] amzArray = amy2.h();
        du cfr_renamed_0 = new du();
        boolean cfr_renamed_2 = !adm2.t.o();
        for (amz amz2 : amzArray) {
            if (amz2 == null) continue;
            dn dn3 = new dn();
            dn3.a("Y", (byte)(amz2.d() >> 4 & 0xFF));
            byte[] cfr_renamed_4 = new byte[amz2.g().length];
            amw cfr_renamed_5 = new amw();
            amw cfr_renamed_6 = null;
            for (int i2 = 0; i2 < amz2.g().length; ++i2) {
                char c2 = amz2.g()[i2];
                int cfr_renamed_7 = i2 & 0xF;
                int cfr_renamed_8 = i2 >> 8 & 0xF;
                int cfr_renamed_9 = i2 >> 4 & 0xF;
                if (c2 >> 12 != 0) {
                    if (cfr_renamed_6 == null) {
                        cfr_renamed_6 = new amw();
                    }
                    cfr_renamed_6.a(cfr_renamed_7, cfr_renamed_8, cfr_renamed_9, c2 >> 12);
                }
                cfr_renamed_4[i2] = (byte)(c2 >> 4 & 0xFF);
                cfr_renamed_5.a(cfr_renamed_7, cfr_renamed_8, cfr_renamed_9, c2 & 0xF);
            }
            dn3.a("Blocks", cfr_renamed_4);
            dn3.a("Data", cfr_renamed_5.a());
            if (cfr_renamed_6 != null) {
                dn3.a("Add", cfr_renamed_6.a());
            }
            dn3.a("BlockLight", amz2.h().a());
            if (cfr_renamed_2) {
                dn3.a("SkyLight", amz2.i().a());
            } else {
                dn3.a("SkyLight", new byte[amz2.h().a().length]);
            }
            cfr_renamed_0.a(dn3);
        }
        dn22.a("Sections", cfr_renamed_0);
        dn22.a("Biomes", amy2.k());
        amy2.g(false);
        du du2 = new du();
        for (int i2 = 0; i2 < amy2.s().length; ++i2) {
            for (pk pk2 : amy2.s()[i2]) {
                if (!pk2.d(dn2 = new dn())) continue;
                amy2.g(true);
                du2.a(dn2);
            }
        }
        dn22.a("Entities", du2);
        du cfr_renamed_10 = new du();
        for (akw akw2 : amy2.r().values()) {
            dn dn2 = new dn();
            akw2.b(dn2);
            cfr_renamed_10.a(dn2);
        }
        dn22.a("TileEntities", cfr_renamed_10);
        List<adw> list = adm2.a(amy2, false);
        if (list != null) {
            long l2 = adm2.K();
            du du3 = new du();
            for (adw adw2 : list) {
                dn dn4 = new dn();
                jy cfr_renamed_12 = (jy)afh.c.c(adw2.a());
                dn4.a("i", cfr_renamed_12 == null ? "" : cfr_renamed_12.toString());
                dn4.a("x", adw2.a.n());
                dn4.a("y", adw2.a.o());
                dn4.a("z", adw2.a.p());
                dn4.a("t", (int)(adw2.b - l2));
                dn4.a("p", adw2.c);
                du3.a(dn4);
            }
            dn22.a("TileTicks", du3);
        }
    }

    private amy a(adm adm2, dn dn22) {
        du du2;
        dn dn22;
        Object cfr_renamed_10;
        Object cfr_renamed_9;
        Object cfr_renamed_8;
        Object cfr_renamed_7;
        int n2 = dn22.f("xPos");
        cfr_renamed_1 = dn22.f("zPos");
        amy cfr_renamed_0 = new amy(adm2, n2, cfr_renamed_1);
        cfr_renamed_0.a(dn22.l("HeightMap"));
        cfr_renamed_0.d(dn22.n("TerrainPopulated"));
        cfr_renamed_0.e(dn22.n("LightPopulated"));
        cfr_renamed_0.c(dn22.g("InhabitedTime"));
        du cfr_renamed_2 = dn22.c("Sections", 10);
        cfr_renamed_1 = 16;
        amz[] cfr_renamed_4 = new amz[cfr_renamed_1];
        boolean cfr_renamed_5 = !adm2.t.o();
        for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_2.c(); ++cfr_renamed_1) {
            dn dn3 = cfr_renamed_2.b(cfr_renamed_1);
            byte cfr_renamed_6 = dn3.d("Y");
            cfr_renamed_7 = new amz(cfr_renamed_6 << 4, cfr_renamed_5);
            cfr_renamed_8 = dn3.k("Blocks");
            cfr_renamed_9 = new amw(dn3.k("Data"));
            cfr_renamed_10 = dn3.b("Add", 7) ? new amw(dn3.k("Add")) : null;
            char[] cfr_renamed_11 = new char[((byte[])cfr_renamed_8).length];
            for (int i2 = 0; i2 < cfr_renamed_11.length; ++i2) {
                cfr_renamed_1 = i2 & 0xF;
                cfr_renamed_1 = i2 >> 8 & 0xF;
                cfr_renamed_1 = i2 >> 4 & 0xF;
                cfr_renamed_1 = cfr_renamed_10 != null ? ((amw)cfr_renamed_10).a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1) : 0;
                cfr_renamed_11[i2] = (char)(cfr_renamed_1 << 12 | (cfr_renamed_8[i2] & 0xFF) << 4 | ((amw)cfr_renamed_9).a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1));
            }
            ((amz)cfr_renamed_7).a(cfr_renamed_11);
            ((amz)cfr_renamed_7).a(new amw(dn3.k("BlockLight")));
            if (cfr_renamed_5) {
                ((amz)cfr_renamed_7).b(new amw(dn3.k("SkyLight")));
            }
            ((amz)cfr_renamed_7).e();
            cfr_renamed_4[cfr_renamed_6] = cfr_renamed_7;
        }
        cfr_renamed_0.a(cfr_renamed_4);
        if (dn22.b("Biomes", 7)) {
            cfr_renamed_0.a(dn22.k("Biomes"));
        }
        if ((cfr_renamed_1 = dn22.c("Entities", 10)) != null) {
            for (int i3 = 0; i3 < cfr_renamed_1.c(); ++i3) {
                dn dn4 = cfr_renamed_1.b(i3);
                cfr_renamed_7 = pm.a(dn4, adm2);
                cfr_renamed_0.g(true);
                if (cfr_renamed_7 == null) continue;
                cfr_renamed_0.a((pk)cfr_renamed_7);
                cfr_renamed_8 = cfr_renamed_7;
                cfr_renamed_9 = dn4;
                while (((dn)cfr_renamed_9).b("Riding", 10)) {
                    cfr_renamed_10 = pm.a(((dn)cfr_renamed_9).m("Riding"), adm2);
                    if (cfr_renamed_10 != null) {
                        cfr_renamed_0.a((pk)cfr_renamed_10);
                        ((pk)cfr_renamed_8).a((pk)cfr_renamed_10);
                    }
                    cfr_renamed_8 = cfr_renamed_10;
                    cfr_renamed_9 = ((dn)cfr_renamed_9).m("Riding");
                }
            }
        }
        if ((du2 = dn22.c("TileEntities", 10)) != null) {
            for (int i4 = 0; i4 < du2.c(); ++i4) {
                cfr_renamed_7 = du2.b(i4);
                cfr_renamed_8 = akw.c((dn)cfr_renamed_7);
                if (cfr_renamed_8 == null) continue;
                cfr_renamed_0.a((akw)cfr_renamed_8);
            }
        }
        if (dn22.b("TileTicks", 9) && (cfr_renamed_1 = dn22.c("TileTicks", 10)) != null) {
            for (int i5 = 0; i5 < cfr_renamed_1.c(); ++i5) {
                cfr_renamed_8 = cfr_renamed_1.b(i5);
                cfr_renamed_9 = ((dn)cfr_renamed_8).b("i", 8) ? afh.b(((dn)cfr_renamed_8).j("i")) : afh.c(((dn)cfr_renamed_8).f("i"));
                adm2.b(new cj(((dn)cfr_renamed_8).f("x"), ((dn)cfr_renamed_8).f("y"), ((dn)cfr_renamed_8).f("z")), (afh)cfr_renamed_9, ((dn)cfr_renamed_8).f("t"), ((dn)cfr_renamed_8).f("p"));
            }
        }
        return cfr_renamed_0;
    }
}


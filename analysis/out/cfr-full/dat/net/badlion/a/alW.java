/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector2i
 *  org.joml.Vector4i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VF;
import net.badlion.a.VH;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yk;
import net.badlion.a.ais;
import net.badlion.a.akB;
import net.badlion.a.akM;
import net.badlion.a.alA;
import net.badlion.a.alB;
import net.badlion.a.alE;
import net.badlion.a.alG;
import net.badlion.a.alH;
import net.badlion.a.alL;
import net.badlion.a.alZ;
import net.badlion.a.aly;
import net.badlion.a.alz;
import net.badlion.a.ama;
import net.badlion.a.aph;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.util.ab;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;
import org.joml.Vector4i;

public class alw {
    public static final int buU = 32;
    private final aly buV = new aly(this);
    private final List<alB> players = new ArrayList<alB>();
    private final Map<String, alH> buW = new HashMap<String, alH>();
    private final Map<String, alG> buX = new HashMap<String, alG>();
    private final Set<alG> buY = new HashSet<alG>();
    private final Set<alH> buZ = new HashSet<alH>();
    private final List<alH> bva = new ArrayList<alH>();
    private final List<alG> bvb = new ArrayList<alG>();
    private final Map<String, alB> bvc = new HashMap<String, alB>();
    private final akB bvd;
    private final boolean bve;
    private final long bvf;
    public int bvg = 15;
    public int bvh = 20;
    public Vector2i bvi = null;
    public Vector2i bvj = new Vector2i(-200, -200);
    private boolean bvk = false;
    @Nullable
    private String bvl = null;
    private int adj = 0;
    private Yk bvm;

    public alw(akB akB2, boolean bl2) {
        this.bvf = System.currentTimeMillis();
        this.bvd = akB2;
        this.bve = bl2;
        akM.bty = true;
    }

    public void aKK() {
        if (!this.bve) {
            return;
        }
        if (System.currentTimeMillis() - this.bvf < 2000L) {
            return;
        }
        this.aKL();
        this.aKM();
    }

    public void KO() {
        Optional<UP> optional;
        if (!this.bve) {
            return;
        }
        if (System.currentTimeMillis() - this.bvf < 2000L) {
            return;
        }
        alB alB2 = this.aKV();
        alH alH2 = null;
        if (alB2 != null) {
            alH2 = alB2.aLk();
            ais.bhD.bsW.a(this.bvi != null, alH2, alB2);
            if (alH2 != null && alH2.aLS()) {
                if (!Objects.equals(this.bvl, alH2.aLL())) {
                    ais.bhD.bsW.a(alH2);
                }
                this.bvl = alH2.aLL();
            } else {
                this.bvl = null;
            }
        }
        for (alB alB3 : this.players) {
            alB3.tick();
        }
        if (alH2 != null && !alB2.aLs()) {
            int n2 = ais.bhD.aIR();
            int n3 = ais.bhD.aIS();
            if (n2 != -1 && (alH2.aLI() != n2 || alH2.aLK() != n3)) {
                alH2.fz(n2);
                alH2.fA(n3);
                if (!alH2.getComponents().isEmpty()) {
                    optional = alH2.getComponents().get(0);
                    this.aLe().i("ROOM_SECRETS", new alZ(((ama)((Object)optional)).aMc(), ((ama)((Object)optional)).aMd(), n2, n3));
                }
            }
        }
        ++this.adj;
        if (this.adj > 10) {
            this.adj = 0;
            if (this.bvi == null || this.aKq()) {
                for (alB alB4 : this.players) {
                    optional = alB4.aLy();
                    if (!optional.isPresent()) {
                        return;
                    }
                    UP uP2 = (UP)optional.get();
                }
            }
        }
    }

    private boolean aKq() {
        return ais.bhD.aJC().aKq();
    }

    private void aKL() {
        String[] stringArray;
        VH vH22;
        VF vF2 = db.minecraft.UY();
        if (vF2 == null) {
            return;
        }
        this.players.clear();
        boolean bl2 = true;
        for (VH vH22 : vF2.acU()) {
            String string;
            if (vH22.YU() == null || (stringArray = aph.iB(string = vH22.YU().ajp())) == null || !stringArray.getPlayerName().equals(db.minecraft.UP().getName())) continue;
            bl2 = false;
        }
        Object object = null;
        vH22 = null;
        int n2 = 0;
        stringArray = null;
        boolean bl3 = false;
        boolean bl4 = false;
        for (VH vH3 : vF2.acU()) {
            String[] stringArray2;
            if (vH3.YU() == null) continue;
            String string = vH3.YU().ajp();
            aph.a a2 = aph.iB(string);
            if (a2 == null) {
                if (bl3) {
                    bl4 = true;
                    bl3 = false;
                    continue;
                }
                if (!bl4) continue;
                if (string.trim().startsWith("Revive Stones: ") && (stringArray2 = string.split(": ")).length >= 2) {
                    try {
                        int n3 = Integer.parseInt(stringArray2[1]);
                        if (stringArray == null) {
                            n2 = n3;
                        } else {
                            stringArray.fy(n3);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
                bl4 = false;
                continue;
            }
            bl3 = true;
            if (bl2 && vH3.acZ().equals(db.minecraft.UP().Zu()) || !bl2 && a2.getPlayerName().equals(db.minecraft.UP().getName())) {
                object = a2;
                vH22 = vH3;
                stringArray = null;
                continue;
            }
            stringArray2 = this.b(vH3);
            this.players.add((alB)stringArray2);
            stringArray2.h(a2.getPlayerName(), a2.aSH(), a2.aSI());
            stringArray2.c(vH3);
            stringArray = stringArray2;
        }
        if (object != null) {
            alB alB2 = this.b(vH22);
            this.players.add(alB2);
            alB2.h(((aph.a)object).getPlayerName(), ((aph.a)object).aSH(), ((aph.a)object).aSI());
            alB2.c(vH22);
            alB2.fy(n2);
        }
    }

    private alB b(VH vH2) {
        return this.bvc.computeIfAbsent(vH2.getName(), string -> new alB(vH2, this));
    }

    private Yk aba() {
        if (db.minecraft.UP() == null) {
            return null;
        }
        Vg vg2 = db.minecraft.UP().YF().cJ(8);
        if (vg2.isEmpty() || !vg2.kC().aau() || !vg2.aaG()) {
            return this.bvm;
        }
        if (!vg2.getDisplayName().contains("Magical Map")) {
            return null;
        }
        if (this.aKX()) {
            return null;
        }
        Yk yk2 = vg2.aba();
        if (yk2 == null) {
            return null;
        }
        this.bvm = yk2;
        return yk2;
    }

    private void aKM() {
        Yk yk2 = this.aba();
        if (yk2 == null) {
            return;
        }
        this.u(yk2.any());
        this.a(yk2);
        if (this.bvi == null) {
            return;
        }
        this.b(yk2);
    }

    private void u(Map<String, Vector4i> map) {
        if (this.bvi == null || this.bvj == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        int n2 = 0;
        for (int i2 = 0; i2 < map.keySet().size(); ++i2) {
            Vector4i vector4i = map.get("icon-" + i2);
            if (vector4i == null) continue;
            if (n2 >= this.players.size()) {
                return;
            }
            alB alB2 = this.players.get(n2);
            while (alB2.isDead()) {
                if (++n2 >= this.players.size()) {
                    return;
                }
                alB2 = this.players.get(n2);
            }
            if (l2 - alB2.aLq() < 1500L) {
                ++n2;
                continue;
            }
            double d2 = (double)(vector4i.y() - this.bvi.x() * 2 + 128) / 256.0 * 6.0 * 32.0 + (double)this.bvj.x();
            double d3 = (double)(vector4i.z() - this.bvi.y() * 2 + 128) / 256.0 * 6.0 * 32.0 + (double)this.bvj.y();
            double d4 = (double)(vector4i.w() * 360) / 16.0 + 180.0;
            alB2.a(d4, 500L);
            alB2.aLl().b(d2, 500L);
            alB2.aLl().c(d3, 500L);
            ++n2;
        }
    }

    private void a(Yk yk2) {
        if (this.bvi != null) {
            return;
        }
        for (int i2 = 0; i2 < 128; i2 += 5) {
            for (int i3 = 0; i3 < 128; i3 += 5) {
                if (yk2.eb(i2 + i3 * 128) != 30) continue;
                int n2 = i2;
                int n3 = i3;
                while (yk2.eb(n2 - 1 + n3 * 128) == 30) {
                    --n2;
                }
                while (yk2.eb(n2 + (n3 - 1) * 128) == 30) {
                    --n3;
                }
                int n4 = 0;
                while (yk2.eb(n2 + n4 + 1 + n3 * 128) == 30) {
                    ++n4;
                }
                if (n4 == 0 || yk2.eb(n2 + (n3 + n4 + 128)) == 30) continue;
                this.bvg = n4;
                this.bvh = n4 * 4 / 3;
                int n5 = n2 % this.bvh;
                int n6 = n3 % this.bvh;
                if (this.bvd == akB.FLOOR_0 || this.bvd == akB.FLOOR_I) {
                    n5 += this.bvh;
                }
                if (this.bvd == akB.FLOOR_0) {
                    n6 += this.bvh;
                }
                this.bvi = new Vector2i(n5, n6);
                return;
            }
        }
    }

    private void b(Yk yk2) {
        Object object;
        int n2;
        alL alL2;
        int n3;
        int n4;
        int n5;
        int n6;
        if (this.bvi.x() <= 0 || this.bvi.y() <= 0) {
            this.bvi = null;
            return;
        }
        for (n6 = 0; n6 < 6; ++n6) {
            for (n5 = 0; n5 < 6; ++n5) {
                int n7;
                n4 = this.bvi.x() + n6 * this.bvh;
                n3 = this.bvi.y() + n5 * this.bvh;
                if (n4 + this.bvg >= 128 || n3 + this.bvg / 2 + 3 >= 128 || (alL2 = alz.bvH.get(n2 = yk2.eb(n4 + n3 * 128))) == null) continue;
                Object object2 = this.br(n6, n5);
                boolean bl2 = object2 == null;
                object = null;
                int n8 = yk2.eb(n4 + n3 * 128 - 128);
                if (n8 != 0) {
                    object = this.br(n6, n5 - 1);
                }
                int n9 = yk2.eb(n4 + this.bvg + n3 * 128 + 1);
                int n10 = yk2.eb(n4 + this.bvh + n3 * 128 - 128);
                if (n9 != 0 && n10 != 0 && object == null) {
                    object = this.br(n6 + 1, n5 - 1);
                }
                if ((n7 = yk2.eb(n4 - 1 + n3 * 128)) != 0 && object == null) {
                    object = this.br(n6 - 1, n5);
                }
                if (object2 == null && object == null) {
                    object2 = new alH(this, alL2);
                }
                if (object2 != null) {
                    Object object3;
                    int n11;
                    if (((alH)object2).aLA() != alL2 && (((alH)object2).aLA() == alL.UNKNOWN || alL2 != alL.UNKNOWN)) {
                        ((alH)object2).a(alL2);
                    }
                    if ((n11 = yk2.eb(n4 + this.bvg / 2 + (n3 + this.bvg / 2 + 3) * 128)) != n2 && (object3 = alz.bvI.get(n11)) != null) {
                        ((alH)object2).b((alE)((Object)object3));
                    }
                    if (((alH)object2).aLG() == alE.ADJACENT && n11 == n2) {
                        ((alH)object2).b(alE.OPENED);
                    }
                }
                if (object == object2) continue;
                if (object != null && object2 != null) {
                    this.buZ.remove(object);
                    for (Object object3 : ((alH)object).getComponents()) {
                        ((alH)object2).c((ama)object3);
                    }
                }
                if (object2 == null) {
                    object2 = object;
                }
                if (!bl2) continue;
                ((alH)object2).c(ama.a(n6, n5, this));
            }
        }
        for (n6 = 0; n6 < 6; ++n6) {
            for (n5 = 0; n5 < 6; ++n5) {
                int n12;
                Object object4;
                n4 = this.bvi.x() + n6 * this.bvh;
                n3 = this.bvi.y() + n5 * this.bvh;
                if (n4 >= 128 - this.bvh || n3 >= 128 - this.bvh) continue;
                n2 = yk2.eb(n4 + 1 + this.bvg + (n3 + this.bvg / 2) * 128);
                alL2 = alz.bvH.get(n2);
                if (alL2 != null) {
                    alH alH2 = this.br(n6, n5);
                    object4 = this.br(n6 + 1, n5);
                    if (alH2 != null && object4 != null && alH2 != object4) {
                        object = this.v(n6, n5, n6 + 1, n5);
                        if (object == null) {
                            object = new alG(this, alL2, ama.a(n6, n5, this), ama.a(n6 + 1, n5, this));
                            this.c((alG)object);
                            alH2.c((alG)object);
                            ((alH)object4).c((alG)object);
                        }
                        if (((alG)object).aLA() != alL2) {
                            ((alG)object).a(alL2);
                        }
                    }
                }
                if ((object4 = alz.bvH.get(n12 = yk2.eb(n4 + this.bvg / 2 + (n3 + this.bvg + 1) * 128))) == null) continue;
                object = this.br(n6, n5);
                alH alH3 = this.br(n6, n5 + 1);
                if (object == null || alH3 == null || object == alH3) continue;
                alG alG2 = this.v(n6, n5, n6, n5 + 1);
                if (alG2 == null) {
                    alG2 = new alG(this, (alL)((Object)object4), ama.a(n6, n5, this), ama.a(n6, n5 + 1, this));
                    this.c(alG2);
                    ((alH)object).c(alG2);
                    alH3.c(alG2);
                }
                if (alG2.aLA() == object4) continue;
                alG2.a((alL)((Object)object4));
            }
        }
    }

    public alH br(int n2, int n3) {
        String string = n2 + "," + n3;
        return this.buW.get(string);
    }

    public alG v(int n2, int n3, int n4, int n5) {
        String string = n2 + "," + n3 + "," + n4 + "," + n5;
        return this.buX.get(string);
    }

    public void a(alG alG2) {
        this.buY.add(alG2);
    }

    public void b(alG alG2) {
        this.buY.remove(alG2);
    }

    public Collection<alG> aKN() {
        return this.buY;
    }

    public Collection<alB> aKO() {
        return this.players;
    }

    public void destroy() {
    }

    public void a(alH alH2, ama ama2) {
        String string = ama2.aMc() + "," + ama2.aMd();
        this.buW.put(string, alH2);
        this.buZ.add(alH2);
    }

    public void b(ama ama2) {
        String string = ama2.aMc() + "," + ama2.aMd();
        this.buW.remove(string);
    }

    public void c(alG alG2) {
        String string = alG2.aLB().aMc() + "," + alG2.aLB().aMd() + "," + alG2.aLC().aMc() + "," + alG2.aLC().aMd();
        this.buX.put(string, alG2);
    }

    public Collection<alH> aKP() {
        return this.buZ;
    }

    public Collection<alG> aKQ() {
        return this.buX.values();
    }

    public Collection<alH> aKR() {
        if (this.bva.isEmpty()) {
            return this.aKP();
        }
        return this.bva;
    }

    public Collection<alG> aKS() {
        if (this.bvb.isEmpty()) {
            return this.aKQ();
        }
        return this.bvb;
    }

    public int aKT() {
        if (this.bvi == null) {
            switch (this.bvd) {
                case FLOOR_0: 
                case FLOOR_I: 
                case FLOOR_II: 
                case FLOOR_III: {
                    return 5;
                }
            }
            return 6;
        }
        return (128 - this.bvi.x) / this.bvh;
    }

    public int aKU() {
        if (this.bvi == null) {
            switch (this.bvd) {
                case FLOOR_0: 
                case FLOOR_I: 
                case FLOOR_II: 
                case FLOOR_III: 
                case FLOOR_IV: {
                    return 5;
                }
            }
            return 6;
        }
        return (128 - this.bvi.y) / this.bvh;
    }

    public alB aKV() {
        if (this.players.isEmpty()) {
            return null;
        }
        return this.players.get(this.players.size() - 1);
    }

    public Optional<alB> hE(String string) {
        return this.players.stream().filter(alB2 -> alB2.fs(false).equals(string)).findAny();
    }

    public Optional<alB> B(UUID uUID) {
        return this.aKO().stream().filter(alB2 -> uUID.equals(alB2.aLx())).findFirst();
    }

    public void aKW() {
        for (alH alH2 : this.aKP()) {
            if (alH2.aLA() != alL.BLOOD) continue;
            alH2.b(alE.CLEARED);
        }
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().showWatcherDoneAlert.isTrue()) {
            ais.bha.a(u.a.WATCHER_FINISHED, System.currentTimeMillis());
        }
    }

    public boolean aKX() {
        return this.bvk;
    }

    public void aKY() {
        if (!this.bvk) {
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (ais2.aCJ().clearedRoomInfo.isTrue()) {
                this.aLc();
            }
        }
        this.bvk = true;
    }

    public int aKZ() {
        return this.bvd.ordinal();
    }

    public boolean a(alA alA2) {
        for (alH alH2 : this.aKP()) {
            if (alH2.aLA() != alL.PUZZLE || alH2.aLG() == alE.ADJACENT || alH2.aLO()) continue;
            alH2.b(alA2);
            return true;
        }
        return false;
    }

    public void aLa() {
        for (alH alH2 : this.aKP()) {
            if (alH2.aLA() != alL.PUZZLE || !"Higher or Lower".equals(alH2.aLL())) continue;
            alH2.b(alE.CLEARED);
            return;
        }
    }

    public double aLb() {
        return this.bvf;
    }

    public void M(long l2) {
        Object object;
        for (alB object2 : this.aKO()) {
            object2.M(l2);
        }
        if (l2 == 0L) {
            this.bva.clear();
            this.bvb.clear();
            return;
        }
        if (this.bva.size() < this.buZ.size()) {
            this.bva.clear();
            for (alH alH2 : this.aKP()) {
                object = new alH(this, alL.UNKNOWN);
                ((alH)object).af(alH2.aLD());
                this.bva.add((alH)object);
            }
        }
        if (this.bvb.size() < this.buX.size()) {
            this.bvb.clear();
            for (alG alG2 : this.aKQ()) {
                object = new alG(this, null, alG2.aLB(), alG2.aLC());
                ((alG)object).af(alG2.aLD());
                this.bvb.add((alG)object);
            }
        }
        for (alH alH3 : this.bva) {
            alH3.v(l2);
        }
        for (alG alG3 : this.bvb) {
            alG3.v(l2);
        }
    }

    public void aLc() {
        for (alB alB2 : this.aKO()) {
            alB2.fr(false);
        }
        db.jp.b(() -> {
            Xl xl2 = ab.a(LC.b((Object)((Object)WY.AQUA) + "[BLC] " + (Object)((Object)WY.GRAY) + "Cleared Room Counts:", new Object[0]), WY.GRAY);
            db.minecraft.UP().f(xl2);
            for (alB alB2 : this.aKO()) {
                db.minecraft.UP().f(alB2.aLv());
            }
        }, 5000L);
    }

    public void aLd() {
        for (alB alB2 : this.aKO()) {
            alB2.fr(true);
        }
    }

    public boolean lw() {
        return false;
    }

    public aly aLe() {
        return this.buV;
    }

    public void aLf() {
        this.buW.clear();
        this.buZ.clear();
        this.buX.clear();
        this.buY.clear();
    }
}


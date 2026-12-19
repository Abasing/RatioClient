/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.VJ;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBu;
import net.badlion.a.aCN;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cK;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.bI;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class cJ
extends bF {
    public static final WJ cep = db.jd.dY("blc/textures/slideout/mods/white_ping.png");
    private static Executor Qz;
    @aBP
    private aCN foregroundColor = new aCN(-16711903);
    @aBP
    private a mode = a.TEXT;
    @aBP
    private MutableBoolean pingSpikeDetector = new MutableBoolean(false);
    @aBP
    private aCN mediumColor = new aCN(-28416);
    @aBP
    private aCN largeColor = new aCN(-65536);
    @aBP
    private MutableDouble mediumThreshold = new MutableDouble(20.0);
    @aBP
    private MutableDouble largeThreshold = new MutableDouble(50.0);
    @aBP
    private MutableDouble rollingAvgSize = new MutableDouble(20.0);
    @aBP
    private final MutableBoolean showPrefix = new MutableBoolean(false);
    @aBP
    private final MutableBoolean useServerPing = new MutableBoolean(true);
    @aBP
    private boolean useNewSize = false;
    private transient auh aUF = new auh(this);
    private final transient gp bYX = new gp("Ping");
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient double ceq;
    private transient Deque<Integer> cer = new ConcurrentLinkedDeque<Integer>();
    private transient bI ces;
    private transient int cbo;
    private transient VJ cet;
    private transient long ceu = 0L;

    public cJ() {
        super(LC.cW("Ping"), LC.cW("Display your ping to a server"), false, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931040-Ping-Mod");
        this.iconDimension = new aU(83, 74);
        this.names.add("Lag");
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.76944447f, a.ICON.x, a.ICON.y, 1920, 1080));
        this.bC(110, 1);
        this.ccY = true;
        this.ccZ = true;
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        boolean bl2;
        this.ces = new bI(this.useServerPing.getValue());
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.customModText.b(this);
        auf.registerCallback(this, auf.PING, new cK(this));
        this.a(this.mode, false);
        boolean bl3 = bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl2) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            a.TEXT.defaultBox.setSize(130.0f, 30.0f);
            a.TEXT.x = 130;
            a.TEXT.y = 30;
            this.defaultBox.setSize(130.0f, 30.0f);
        } else {
            a.TEXT.defaultBox.setSize(128.0f, 24.0f);
            a.TEXT.x = 128;
            a.TEXT.y = 24;
            this.defaultBox.setSize(128.0f, 24.0f);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.foregroundColor = new aCN(-16711903);
        this.a(a.ICON, true);
        this.pingSpikeDetector = new MutableBoolean(false);
        this.mediumColor = new aCN(-28416);
        this.largeColor = new aCN(-65536);
        this.mediumThreshold = new MutableDouble(20.0);
        this.largeThreshold = new MutableDouble(50.0);
        this.rollingAvgSize = new MutableDouble(20.0);
        this.customModText.bhU();
        this.showPrefix.setValue(false);
        this.useServerPing.setValue(true);
        this.defaultBox.setSize(a.ICON.x, a.ICON.y);
        this.useNewSize = true;
        a.TEXT.defaultBox.setSize(130.0f, 30.0f);
        a.TEXT.x = 130;
        a.TEXT.y = 30;
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        this.ccX = true;
        if (this.ccT == gb.GRAPHICS) {
            yQ2.a(new YN[]{new Ze<a>(LC.b("Mode", new Object[0]), this.mode, a.values(), a2 -> {
                if (!a2.equals((Object)this.mode)) {
                    this.a((a)((Object)a2), true);
                    this.refreshSettingsPage();
                }
            })});
        }
        YQ yQ4 = yO2.a(YJ.ADVANCED);
        if (!db.eX()) {
            yQ4.a((YN<?, ?>)new Zh(LC.b("Badlion Font", new Object[0]), this.ccT == gb.GRAPHICS ? this.graphicModeSettings.iG() : this.textModeSettings.iG(), mutableBoolean -> db.jn.clearCache()));
            yQ4.a((YN<?, ?>)new Zh(LC.b("Vanilla Font", new Object[0]), this.ccT == gb.GRAPHICS ? this.graphicModeSettings.jq() : this.textModeSettings.jq(), mutableBoolean -> db.jn.clearCache()));
        }
        if (db.getInstance().fr() != aBS.v1_7) {
            yQ4.a(new YN[]{new Zh(LC.b("Use Server Ping", new Object[0]), LC.b("Display the ping as the server reports it, as opposed to calculating the ping. {0}This option is recommended for most servers, however, if you find the ping to be inaccurate, turn it off.", "\n"), this.useServerPing, mutableBoolean -> {
                this.useServerPing.setValue(mutableBoolean.getValue());
                this.ces.hC(mutableBoolean.getValue());
                this.ces.reset();
                this.cer.clear();
            })});
        }
        if (this.ccT == gb.GRAPHICS) {
            if (this.mode == a.TEXT) {
                yQ2.a((YN<?, ?>)new Zh(LC.b("Prefix", new Object[0]), this.showPrefix));
            }
            yQ3.a((YN<?, ?>)new Zj(LC.b("Icon", new Object[0]), this.foregroundColor).aoK());
            yQ4.a(new Zh(LC.b("Ping Spike Detection", new Object[0]), this.pingSpikeDetector), new Zj(LC.b("Medium Spike Color", new Object[0]), this.mediumColor).aoK(), new Zj(LC.b("Large Spike Color", new Object[0]), this.largeColor).aoK(), new Zl(LC.b("Medium Threshold (Percent)", new Object[0]), this.mediumThreshold, 0.0f, 200.0f, 5.0f), new Zl(LC.b("Large Threshold (Percent)", new Object[0]), this.largeThreshold, 0.0f, 200.0f, 5.0f));
        }
        yQ4.a(new YN[]{new Zl(LC.b("Average This Many Seconds", new Object[0]), this.rollingAvgSize, 10.0f, 120.0f, 5.0f)});
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void aSx() {
        this.a(this.mode, true);
    }

    private void a(a a2, boolean bl2) {
        this.mode = a2;
        if (bl2) {
            f f2 = this.ccT == gb.TEXT || this.mode == a.TEXT ? this.ccV : this.defaultBox;
            float f3 = f2.getHeight();
            float f4 = f2.getWidth();
            this.aDS().setSize(f4, f3);
            f f5 = this.mz();
            if (f5 == null) {
                return;
            }
            if (f5 instanceof i) {
                gy.a((i)f5);
                f5 = this.mz();
            }
            f5.setSize(f4, f3);
        }
        if (a2 == a.ICON) {
            if (this.customModText.bic() != null) {
                this.customModText.bic().clear();
            }
            this.customModText.bhM().a(auf.PING, this.graphicModeSettings.ji().bBe()).d(" ms", this.graphicModeSettings.ji().bBe());
            this.customModText.hf(16);
        } else {
            if (this.customModText.bic() != null) {
                this.customModText.bic().clear();
            }
            this.customModText.bhM().d("Ping: ", this.graphicModeSettings.ji().bBe()).a(auf.PING, this.graphicModeSettings.ji().bBe()).d(" ms", this.graphicModeSettings.ji().bBe());
            this.customModText.hf(0);
        }
        if (bl2) {
            this.customModText.aE(null);
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.foregroundColor.awq();
            this.mediumColor.awq();
            this.largeColor.awq();
            this.customModText.bhQ();
        }
        if (event instanceof fI) {
            this.ces.a(null);
            this.ces.setCurrentConnection(null);
            this.ces.reset();
            this.cer.clear();
            this.cet = null;
        }
        if (event instanceof fq && !db.minecraft.kA().isClient()) {
            Object object;
            if (this.cet == null && !db.minecraft.Vt() && db.minecraft.Vy() != null) {
                object = null;
                for (VJ vJ2 : db.jf.adq()) {
                    if (!vJ2.Vy().equals(db.minecraft.Vy())) continue;
                    object = vJ2;
                    break;
                }
                if (object == null) {
                    object = db.jf.o("Server", db.minecraft.Vy());
                }
                this.cet = object;
            }
            if (db.getInstance().getWrapper().getCurrentConnection() == null) {
                this.ces.a(null);
                this.ces.setCurrentConnection(null);
            }
            if (this.ces != null && this.ces.getCurrentConnection() == null && (this.ces.bCE() == null && db.getInstance().getWrapper().getCurrentConnection() != null || this.ces.bCE() != null && db.getInstance().getWrapper().getCurrentConnection() != null && !this.ces.bCE().bCG().toString().contains(db.getInstance().getWrapper().getCurrentConnection()))) {
                this.ces.setCurrentConnection(db.getInstance().getWrapper().getCurrentConnection());
            }
            if (this.cbo % 100 == 0) {
                cJ.getExecutor().execute(this.ces);
            }
            if (this.ces != null) {
                int n2;
                this.cer = this.ces.bCF();
                this.ceq = 0.0;
                object = this.cer.iterator();
                int n3 = this.rollingAvgSize.intValue() / 5;
                int n4 = 0;
                while (object.hasNext() && n3 > 0) {
                    n2 = (Integer)object.next();
                    this.ceq += (double)n2;
                    --n3;
                    n4 += n2 == 0 ? 1 : 0;
                }
                n2 = this.rollingAvgSize.intValue() / 5 - n4;
                this.ceq /= (double)(n2 == 0 ? 1 : n2);
            }
            ++this.cbo;
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccT) {
            case TEXT: {
                String string = String.valueOf(this.bgi());
                this.bYX.setValue(string);
                this.a(bl2, this.bYX);
                break;
            }
            case GRAPHICS: {
                if (this.customModText.bia()) {
                    this.customModText.bhR();
                    this.bn(this.customModText.bhT(), this.customModText.bhS());
                    this.customModText.a(this.aUF, bl2);
                    this.aDZ();
                    if (this.mode != a.ICON) break;
                    int n2 = 20;
                    this.aDY();
                    this.am(-n2, 3, 4);
                    this.aDZ();
                    break;
                }
                this.aDY();
                switch (this.mode) {
                    case ICON: {
                        boolean bl3 = false;
                        boolean bl4 = false;
                        int n3 = this.ayg();
                        int n4 = this.ayf();
                        this.aUF.c((float)bl3, (float)bl4, n3, n4, this.graphicModeSettings.jg());
                        this.am(14, 3, 3);
                        int n5 = this.bgi();
                        if (n5 < 0) {
                            this.a(12, LC.b("Unknown", new Object[0]), this.graphicModeSettings.ji(), 0.5f);
                            break;
                        }
                        this.a(12, n5 + " ms", this.graphicModeSettings.ji(), 0.6f);
                        break;
                    }
                    case TEXT: {
                        int n6 = this.bgi();
                        String string = n6 < 0 ? LC.b("Unknown", new Object[0]) : (this.showPrefix.isTrue() ? (this.graphicModeSettings.jk().isTrue() ? LC.b("Ping", new Object[0]) + ": " + n6 + " ms" : LC.b("Ping", new Object[0]) + " " + n6 + " ms") : n6 + " ms");
                        boolean bl5 = false;
                        boolean bl6 = false;
                        int n7 = this.ayg();
                        int n8 = this.ayf();
                        this.aUF.c((float)bl5, (float)bl6, n7, n8, this.graphicModeSettings.jg());
                        this.c(string, this.graphicModeSettings.ji());
                    }
                }
                this.aDZ();
            }
        }
    }

    private void c(String string, aCN aCN2) {
        this.a(0, string, aCN2, 1.0f);
    }

    private void a(int n2, String string, aCN aCN2, float f2) {
        this.a(0, n2, new cq(this.renderStringId, string, f2, aCN2));
    }

    private int bgi() {
        return this.gt(false);
    }

    private int gt(boolean bl2) {
        if (!bl2 && db.getInstance().fD().isOpen()) {
            return this.bfE() ? 99 : 999;
        }
        if (db.minecraft.Vt()) {
            return 0;
        }
        if (this.useServerPing.isTrue() && this.cet != null) {
            return (int)this.cet.adj();
        }
        return this.bgm();
    }

    public void bgj() {
        this.ceu = System.currentTimeMillis() + 10000L;
    }

    private void am(int n2, int n3, int n4) {
        db.iW.aeq();
        db.iW.adT();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.minecraft.UM().q(cep);
        int n5 = this.bgi();
        int n6 = n5 < 0 ? 5 : (n5 < 150 ? 0 : (n5 < 300 ? 1 : (n5 < 600 ? 2 : (n5 < 1000 ? 3 : 4))));
        if (this.bgl().brj()) {
            float f2 = this.bgl().brd();
            float f3 = 10 * n4;
            float f4 = 40 * n4;
            int n7 = 10 * n4;
            int n8 = 8 * n4;
            int n9 = n6 * 8 * n4;
            float f5 = 1.0f / f3;
            float f6 = 1.0f / f4;
            int n10 = W.getChromaColor(f2, n2, n3);
            int n11 = W.getChromaColor(f2, n2 + n7, n3);
            int n12 = W.getChromaColor(f2, n2 + n7, n3 + n8);
            int n13 = W.getChromaColor(f2, n2, n3 + n8);
            float f7 = (float)(n10 >> 24 & 0xFF) / 255.0f;
            float f8 = (float)(n10 >> 16 & 0xFF) / 255.0f;
            float f9 = (float)(n10 >> 8 & 0xFF) / 255.0f;
            float f10 = (float)(n10 & 0xFF) / 255.0f;
            float f11 = (float)(n11 >> 24 & 0xFF) / 255.0f;
            float f12 = (float)(n11 >> 16 & 0xFF) / 255.0f;
            float f13 = (float)(n11 >> 8 & 0xFF) / 255.0f;
            float f14 = (float)(n11 & 0xFF) / 255.0f;
            float f15 = (float)(n12 >> 24 & 0xFF) / 255.0f;
            float f16 = (float)(n12 >> 16 & 0xFF) / 255.0f;
            float f17 = (float)(n12 >> 8 & 0xFF) / 255.0f;
            float f18 = (float)(n12 & 0xFF) / 255.0f;
            float f19 = (float)(n13 >> 24 & 0xFF) / 255.0f;
            float f20 = (float)(n13 >> 16 & 0xFF) / 255.0f;
            float f21 = (float)(n13 >> 8 & 0xFF) / 255.0f;
            float f22 = (float)(n13 & 0xFF) / 255.0f;
            db.iW.dg(7425);
            db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
            db.ja.A(n2, n3 + n8, 0.0).b(0.0, (float)(n9 + n8) * f6).B(f12, f13, f14, f11).endVertex();
            db.ja.A(n2 + n7, n3 + n8, 0.0).b((float)n7 * f5, (float)(n9 + n8) * f6).B(f8, f9, f10, f7).endVertex();
            db.ja.A(n2 + n7, n3, 0.0).b((float)n7 * f5, (float)n9 * f6).B(f20, f21, f22, f19).endVertex();
            db.ja.A(n2, n3, 0.0).b(0.0, (float)n9 * f6).B(f16, f17, f18, f15).endVertex();
            db.ja.RH();
            db.iW.dg(7424);
        } else {
            W.a(this.bgk());
            db.iY.b(n2, n3, 0.0f, n6 * 8 * n4, 10 * n4, 8 * n4, 10 * n4, 40 * n4);
            W.aeq();
        }
    }

    @Override
    public f aDS() {
        if (this.ccT == gb.TEXT) {
            return super.aDS();
        }
        return this.mode.defaultBox;
    }

    public void e(Event event) {
        if (System.currentTimeMillis() < this.ceu) {
            this.onEvent(event);
        } else if (!this.isEnabled()) {
            this.ces.a(null);
            this.ces.setCurrentConnection(null);
            this.ces.reset();
            this.cer.clear();
            this.cet = null;
        }
    }

    private U bgk() {
        return this.bgl().Ay();
    }

    private aCN bgl() {
        int n2 = this.bgi();
        if (n2 <= 0 || this.ceq == 0.0) {
            return this.foregroundColor;
        }
        if (this.pingSpikeDetector.isFalse()) {
            return this.foregroundColor;
        }
        if ((double)n2 > this.ceq * (1.0 + this.largeThreshold.getValue() / 100.0)) {
            return this.largeColor;
        }
        if ((double)n2 > this.ceq * (1.0 + this.mediumThreshold.getValue() / 100.0)) {
            return this.mediumColor;
        }
        return this.foregroundColor;
    }

    private int bgm() {
        try {
            return this.cer.getFirst();
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public VJ bgn() {
        return this.cet;
    }

    public void d(VJ vJ2) {
        this.cet = vJ2;
    }

    public static Executor getExecutor() {
        if (Qz == null) {
            Qz = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Ping Thread").build());
        }
        return Qz;
    }

    public static int bgo() {
        cJ cJ2 = db.getInstance().getActiveModProfile().getShowPing();
        cJ2.bgj();
        return cJ2.gt(true);
    }

    static /* synthetic */ int a(cJ cJ2) {
        return cJ2.bgi();
    }

    private static enum a {
        ICON(130, 30),
        TEXT(128, 24);

        final transient f defaultBox;
        transient int x;
        transient int y;

        private a(int n3, int n4) {
            this.defaultBox = new b(l.MIDDLE_CENTER, 0.0f, 0.0f, n3, n4, 1920, 1080);
            this.x = n3;
            this.y = n4;
        }
    }
}


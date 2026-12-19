/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.AO;
import net.badlion.a.IR;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.PO;
import net.badlion.a.PP;
import net.badlion.a.Qa;
import net.badlion.a.Up;
import net.badlion.a.Vq;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.ZU;
import net.badlion.a.ZV;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aC;
import net.badlion.clientcommon.mods.render.aD;
import net.badlion.clientcommon.mods.render.aE;
import net.badlion.clientcommon.mods.render.aF;
import net.badlion.clientcommon.mods.render.aG;
import net.badlion.clientcommon.mods.render.aH;
import net.badlion.clientcommon.mods.render.aI;
import net.badlion.clientcommon.mods.render.aJ;
import net.badlion.clientcommon.mods.render.bF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;

public class aB
extends bF {
    private transient auh aUF = new auh(this);
    @aBP
    private MutableBoolean tallerMod = new MutableBoolean(false);
    @aBP
    @Deprecated
    private int color = -65536;
    @aBP
    @ZU(apb=4, apc=ZV.COLOR_MODCOLOR, apd={"color"})
    private aCN modColor = new aCN(-1);
    private transient long cbw = 0L;
    private transient int cbx = 50;

    public aB() {
        super("Example", "Example mod for testing gui editing", false, new Yv[0]);
        this.a(gb.GRAPHICS);
        this.h(new b(l.TOP_LEFT, 0.5f, 0.5f, 100.0f, 100.0f, 1920, 1080));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        super.a(yO2, f2);
        String string = LC.b("Show Test Menu", new Object[0]);
        yO2.a(YJ.GENERAL).b(string, (zu<?>)((AO)((AO)((AO)new AO(string).bT("mod-option-button")).bV("shouldStop")).a(new Jc().a(Jd.NEW_USER))).f(new aC(this)));
        String string2 = LC.b("Show McGuiBuilder example", new Object[0]);
        yO2.a(YJ.GENERAL).b(string2, (zu<?>)((AO)((AO)((AO)new AO(string2).bT("mod-option-button")).bV("shouldNeverStop")).a(new Jc())).f(new aD(this)));
        return yO2.r(this);
    }

    @Override
    public void init() {
        this.getGraphicModeSettings().jg().d(aCN.a.CHROMA);
        db.minecraft.Vl().a(new a(null));
        super.init();
    }

    @Override
    public void reset() {
        this.tallerMod.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fq && this.isEnabled()) {
            long l2 = System.currentTimeMillis();
            if (l2 - this.cbw > 2000L) {
                this.cbw = l2;
                this.cbx = ThreadLocalRandom.current().nextInt(35, 100);
            }
        } else if (event instanceof fC) {
            this.eF(((fC)event).lw());
        }
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        boolean bl3 = !db.jn.Mm() || bl2;
        this.c(this.cbx, this.ayf(), bl3);
        this.aUF.c(0.0f, 0.0f, this.cbx, this.ayf(), this.getGraphicModeSettings().jg());
        this.fe(bl3);
    }

    public void bes() {
        AtomicReference<PO> atomicReference = new AtomicReference<PO>();
        PP pP2 = db.jd.abS();
        PO pO2 = pP2.dw("This is a title").Tn().a("This is a label", new Qa(10, 10)).a("\u0d9e", 0xCC0000, new Qa(0, -10).TE().TB()).a(true, "Sus!").a("This is a colored label", 0xFF0000, new Qa(10, 20)).a(Up.dF("Some long text here")).cx(3).a("Hover me!", new Qa(0, 25).TE().TB(), PP.a.aGL, null).a(false, "This is a tooltip.", "Line two", "Line three").b("Value: ", new Qa(0, 45).TE().TB(), PP.a.aGJ, new String[]{"One", "Two", "Three"}, null).b(new Qa(0, 65).TE().TB(), PP.a.aGH, new Integer[]{0xFF0000, 65280, 255}, new aJ(this, atomicReference), null).a("Value: ", new Qa(10, 50), PP.a.aGJ, 0.0f, 50.0f, false, null).a(false, "If truncateDecimals is false, the decimals get cut off to ", "two places").a("Truncated Value: ", new Qa(10, 75), PP.a.aGH, 0.0f, 50.0f, true, null).a("Selected value: ", new Qa(10, 100), PP.a.aGH, new String[]{"One", "Two", "Three", "Four", "Five"}, null).a("X", new Qa(-25, 5).TF(), PP.a.aGN, new aI(this, pP2)).a("~~~~~~", new Qa(new aH(this))).a(new aG(this, true)).b(new aF(this)).b(new aE(this)).Tq();
        atomicReference.set(pO2);
        db.minecraft.k(pO2.dd());
    }

    private static class a
    implements Vq.a {
        private a() {
        }

        @Override
        public String getCommandName() {
            return "pet_emote";
        }

        @Override
        public int abK() {
            return 0;
        }

        @Override
        public String abL() {
            return "/" + this.getCommandName() + "katana,drone";
        }

        @Override
        public List<String> abM() {
            return new ArrayList<String>();
        }

        @Override
        public void i(String[] stringArray) {
            String string = stringArray[0];
            db.minecraft.UP().Zr().lx(string);
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return new ArrayList<String>();
        }

        @Override
        public boolean isEnabled() {
            return true;
        }

        /* synthetic */ a(aC aC2) {
            this();
        }
    }
}


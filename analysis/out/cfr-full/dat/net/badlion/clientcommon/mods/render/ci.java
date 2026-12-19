/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.WA;
import net.badlion.a.WY;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.afn;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cj;
import net.badlion.clientcommon.mods.render.ck;
import net.badlion.clientcommon.mods.render.cl;
import net.badlion.clientcommon.mods.render.cm;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.bU;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class ci
extends bF {
    private static final Pattern cdw = Pattern.compile("[0-2][0-9]/[0-3][0-9]/[0-9][0-9]\\ +(L|l|m|M)[0-9\u00a7!]+[a-zA-Z]+\\ ?");
    private static final Pattern cdx = Pattern.compile("\u00a7[a-zA-Z]");
    @aBP
    private az showNumbers = new az(true);
    @aBP
    private az removeNumberOffset = new az(false);
    @aBP
    protected MutableBoolean defaultRendering = new MutableBoolean(true);
    @aBP
    private aCN topBackground = new aCN(0x60000000);
    @aBP
    @aBX(bpW="3.11")
    private gm toggleKeybind = new gm();
    @aBP
    private boolean resetComplete = false;
    private final transient Deque<Ww> cdy = new ArrayDeque<Ww>();
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient bU cdz = new bU(40);
    protected transient auh cdA = new auh(this);
    protected transient auh cdB = new auh(this);
    private transient Wy cdC;
    private transient Wx cdD;
    private transient boolean Sb = false;

    public ci() {
        super(LC.cW("Scoreboard"), LC.cW("Display scoreboard (sidebar)"), true, Yv.POPULAR);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991159-Scoreboard-Mod");
        this.iconDimension = new aU(84, 60);
        this.names.add("Sidebar");
        this.h(new b(l.MIDDLE_RIGHT, 1.0f, 0.5f, 200.0f, 200.0f, 1920, 1080));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
        if (this.defaultRendering.getValue().booleanValue()) {
            this.bfr();
        }
        this.getGraphicModeSettings().jg().P(new aCN(0x50000000));
        Xl xl2 = ab.a("SAMPLE", WY.GREEN);
        Wy wy2 = db.jd.abQ();
        Wx wx2 = wy2.a(xl2, db.jd.abR().age(), xl2, WA.INTEGER);
        wy2.a(1, wx2);
        Wz wz2 = wy2.er("Example");
        wz2.m(ab.bBa().e(WY.YELLOW));
        Xl xl3 = ab.mp("Example score   ");
        wy2.a(xl3, wz2);
        wy2.b(xl3, wx2).setValue(5);
        ci.a(wy2, wz2, wx2, WY.AQUA, 1);
        ci.a(wy2, wz2, wx2, WY.BLACK, 2);
        ci.a(wy2, wz2, wx2, WY.BOLD, 3);
        ci.a(wy2, wz2, wx2, WY.DARK_BLUE, 4);
        ci.a(wy2, wz2, wx2, WY.BLUE, 6);
        ci.a(wy2, wz2, wx2, WY.DARK_GRAY, 7);
        ci.a(wy2, wz2, wx2, WY.DARK_BLUE, 8);
        ci.a(wy2, wz2, wx2, WY.DARK_GREEN, 9);
        ci.a(wy2, wz2, wx2, WY.DARK_PURPLE, 10);
        this.cdC = wy2;
        this.cdD = wx2;
        super.init();
    }

    protected static void a(Wy wy2, Wz wz2, Wx wx2, WY wY2, int n2) {
        Xl xl2 = ab.mp(wY2.getFriendlyName()).e(wY2);
        wy2.a(xl2, wz2);
        wy2.b(xl2, wx2).setValue(n2);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Default Position", new Object[0]), this.defaultRendering, mutableBoolean -> {
            Yl yl2 = db.getInstance().getActiveModProfile();
            if (this.box == null) {
                this.box = this.defaultBox.clone();
                this.box.setIdentifier(this.getBoxId());
            }
            if (mutableBoolean.isFalse()) {
                yl2.registerBox(this.box);
            } else {
                yl2.unregisterBox(this.box);
                yl2.removeBox(this.box);
            }
        }), new Zh(LC.b("Show Numbers", new Object[0]), this.showNumbers), new Zh(LC.b("Remove Number Width", new Object[0]), LC.b("Remove the extra length on the scoreboard, whenever \"Show Numbers\" is disabled.", new Object[0]), this.removeNumberOffset), new Zh(LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jl(), new cj(this)), new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.jm(), new ck(this)), new Zh(LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jn(), new cl(this)), new Zl(LC.b("Border Width", new Object[0]), new cm(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f), new Zp(LC.b("Toggle Scoreboard", new Object[0]), this.toggleKeybind), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo()));
        yO2.a(YJ.COLOR).a(new Zs(LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoL(), new Zs(LC.b("Header", new Object[0]), this.topBackground).aoL(), new Zs(LC.b("Border", new Object[0]), this.bfA()).aoL());
        this.topBackground.init();
        return yO2.r(this);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Scoreboard", new Object[0]), LC.b("Toggle Scoreboard", new Object[0]), this.toggleKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && db.minecraft.US() == null) {
                this.toggle();
                return true;
            }
            return false;
        }), false));
    }

    @Override
    public void reset() {
        this.showNumbers.setValue(true);
        this.getGraphicModeSettings().iG().setValue(false);
        this.defaultRendering.setValue(true);
        this.bfr();
        this.offsetX = 0;
        this.offsetY = 0;
        this.getGraphicModeSettings().jg().bBf();
        this.topBackground.setColor(0x60000000);
        this.topBackground.setEnabled(true);
        this.topBackground.d(aCN.a.STATIC);
        this.toggleKeybind.reset();
        this.removeNumberOffset.setValue(false);
        super.reset();
        this.getGraphicModeSettings().jg().setColor(0x50000000);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            this.getGraphicModeSettings().jg().awq();
            this.topBackground.awq();
            if (db.getInstance().fI().Aa()) {
                try {
                    this.Sb = true;
                    this.bfQ();
                }
                finally {
                    this.Sb = false;
                }
            }
        }
        if (!this.resetComplete) {
            this.reset();
            this.resetComplete = true;
            db.getInstance().getModProfileManager().aoe();
        }
        super.onEvent(event);
    }

    @Override
    public boolean apH() {
        return !this.defaultRendering.booleanValue();
    }

    public boolean bfO() {
        boolean bl2 = this.bfQ();
        db.jn.b(bk.b.SCOREBOARD);
        return bl2;
    }

    public boolean bfP() {
        Xl xl2;
        int n2;
        int n3;
        if (!this.isEnabled() || !this.Sb && db.getInstance().fI().Aa()) {
            return false;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        boolean bl2 = db.jn.Mm();
        boolean bl3 = db.getInstance().fD().isOpen();
        h.cCx = bl2 &= !bl3;
        Wx wx2 = null;
        Wy wy2 = uP2.YV();
        Wz wz2 = wy2.eq(uP2.getName());
        if (wz2 != null && (n3 = wz2.getColor().getColorIndex()) >= 0) {
            wx2 = wy2.dr(3 + n3);
        }
        if (wx2 == null) {
            wx2 = wy2.dr(1);
        }
        if (wx2 == null && bl3) {
            wy2 = this.cdC;
            wx2 = this.cdD;
        }
        if (wx2 == null) {
            return false;
        }
        List<Ww> list = wy2.a(wx2);
        if (list.isEmpty()) {
            return false;
        }
        Optional<String> optional = aiP.getSkyblockAddons().skyblockScoreboard.aUH();
        boolean bl4 = optional.isPresent();
        Deque<Ww> deque = this.cdy;
        deque.clear();
        for (Ww ww2 : list) {
            if (ww2.getPlayerName().startsWith("#")) continue;
            deque.add(ww2);
        }
        int n4 = deque.size();
        int n5 = n2 = bl4 ? 16 : 15;
        if (n4 > n2) {
            int n6 = n4 - n2;
            while (n6-- != 0) {
                deque.removeFirst();
            }
        }
        if ((xl2 = wx2.agi()).ajG()) {
            return true;
        }
        for (Ww ww3 : deque) {
            String string = ww3.getPlayerName();
            Wz wz3 = wy2.eq(string);
            Xl xl3 = ab.mp(ww3.agh());
            if (wz3 != null) {
                xl3 = wz3.l(xl3);
            }
            if (!xl3.ajG()) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean bfQ() {
        if (!this.isEnabled() || !this.Sb && db.getInstance().fI().Aa()) {
            return false;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        boolean bl2 = h.cCx;
        boolean bl3 = db.jn.Mm();
        boolean bl4 = db.getInstance().fD().isOpen();
        h.cCx = bl3 &= !bl4;
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            Wx wx2 = null;
            Wy wy2 = uP2.YV();
            Wz wz2 = wy2.eq(uP2.getName());
            if (wz2 != null && (n5 = wz2.getColor().getColorIndex()) >= 0) {
                wx2 = wy2.dr(3 + n5);
            }
            if (wx2 == null) {
                wx2 = wy2.dr(1);
            }
            if (wx2 == null && bl4) {
                wy2 = this.cdC;
                wx2 = this.cdD;
            }
            if (wx2 == null) {
                n5 = 0;
                return n5 != 0;
            }
            List<Ww> list = wy2.a(wx2);
            if (list.isEmpty()) {
                boolean bl5 = false;
                return bl5;
            }
            Optional<String> optional = aiP.getSkyblockAddons().skyblockScoreboard.aUH();
            boolean bl6 = optional.isPresent();
            Deque<Ww> deque = this.cdy;
            deque.clear();
            int n6 = list.size();
            for (n4 = 0; n4 < n6; ++n4) {
                Ww ww2 = list.get(n4);
                if (ww2.getPlayerName().startsWith("#")) continue;
                deque.add(ww2);
            }
            n4 = deque.size();
            int n7 = n6 = bl6 ? 16 : 15;
            if (n4 > n6) {
                int n8 = n4 - n6;
                while (n8-- != 0) {
                    deque.removeFirst();
                }
                n4 = deque.size();
            }
            n4 += bl6 ? 1 : 0;
            Vt vt2 = db.minecraft.UO();
            Xl xl2 = wx2.agi();
            if (xl2.ajG()) {
                boolean bl7 = true;
                return bl7;
            }
            int n9 = n3 = this.g(xl2);
            for (Ww ww3 : deque) {
                String string = ww3.getPlayerName();
                Wz wz3 = wy2.eq(string);
                Xl xl3 = ab.mp(ww3.agh());
                if (wz3 != null) {
                    xl3 = wz3.l(xl3);
                }
                if (xl3.ajG()) {
                    boolean bl8 = true;
                    return bl8;
                }
                Xl xl4 = ab.a(xl3, ab.mp(" "), ab.a(Integer.toString(ww3.getValue()), WY.RED));
                n9 = Math.max(n9, this.g(xl4));
            }
            double d2 = this.getScaleX();
            double d3 = this.getScaleY();
            int n10 = 0;
            int n11 = n9 + 4;
            int n12 = vt2.h(' ');
            if (this.bfS()) {
                n11 -= n12;
            }
            n3 += n12 >> 1;
            int n13 = 0;
            int n14 = (n4 + 1) * vt2.abU();
            int n15 = n13 + n14;
            int n16 = (int)((double)cb.bCU() * d2 - (double)(n11 + 1) * d2);
            int n17 = (int)((double)cb.bCW() * d2 / 2.0 + (double)(n4 * vt2.abU() - 1) * d3 / 3.0 - ((double)n15 * d3 + 2.0));
            if (this.defaultRendering.getValue().booleanValue()) {
                aF.glPushMatrix();
                aF.glTranslated((double)n16 / d2, (double)n17 / d3, 0.0);
            } else {
                this.bn(n11 * 2, n14 * 2);
                aF.glScaled(2.0, 2.0, 1.0);
            }
            if (this.bfA().isEnabled()) {
                n2 = this.getGraphicModeSettings().jt();
                db.iY.e(n10 - 1, n13 - 1, n11 + 1, (float)n15 + 2.0f, (float)n2 / 10.0f, this.bfA());
            }
            if (this.Ic().isEnabled()) {
                if (this.graphicModeSettings.jo().getValue().booleanValue()) {
                    gI.c(n10, n13 + vt2.abU(), n11, vt2.abU() * n4 + 1, 0.0f, 2.0f, 0.0f, 2.0f, this.Ic());
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                } else {
                    db.iY.a(n10, n13 + vt2.abU(), n11, n13 + vt2.abU() * (n4 + 1) + 1, this.Ic());
                }
            }
            n2 = n15;
            int n18 = 0;
            int n19 = 0;
            boolean bl9 = this.bfR();
            afn afn2 = db.getInstance().getActiveModProfile().getNickHider();
            boolean bl10 = afn2.isEnabled() && afn2.hideLobbyID.isTrue();
            for (Ww ww4 : deque) {
                ++n19;
                String string = ww4.getPlayerName();
                Wz wz4 = wy2.eq(string);
                Xl xl5 = ab.mp(ww4.agh());
                if (wz4 != null) {
                    xl5 = wz4.l(xl5);
                }
                if (bl10) {
                    xl5 = this.D(xl5);
                }
                if (afn2.isEnabled() && afn2.hideOwnName.isTrue()) {
                    xl5 = afn.nickManager.apply(xl5);
                }
                Xl xl6 = null;
                if (bl9) {
                    xl6 = ab.a(Integer.toString(ww4.getValue()), WY.RED);
                }
                this.a(n11, n10, n2 -= vt2.abU(), xl5, xl6, n18++);
                if (this.showNumbers.isTrue()) {
                    ++n18;
                }
                if (bl6 && WY.getTextWithoutFormattingCodes(xl5.ajo()).startsWith("Bits: ")) {
                    ++n19;
                    this.a(n11, n10, n2 -= vt2.abU(), ab.mp(aiP.getSkyblockAddons().skyblockScoreboard.aUH().get()), xl6, n18++);
                    ++n18;
                }
                if (n19 != n4) continue;
                if (this.bfU().isEnabled()) {
                    if (this.graphicModeSettings.jo().getValue().booleanValue()) {
                        gI.c(n10, n13, n11, vt2.abU() - n13, 2.0f, 0.0f, 2.0f, 0.0f, this.bfU());
                        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    } else {
                        db.iY.a(n10, n13, n11, vt2.abU(), this.bfU());
                    }
                }
                if (this.bfN()) {
                    this.a((float)(n10 + 2) + (float)n11 / 2.0f - this.C(xl2) / 2.0f, (float)(n13 - 2), xl2);
                    continue;
                }
                if (bl3) {
                    this.a(this.stringRenderId, xl2, n10 + 2 + n11 / 2 - n3 / 2, n13 + 1, -1);
                    continue;
                }
                this.b(xl2, n10 + 2 + n11 / 2 - n3 / 2, n13 + 1, -1);
            }
            this.aDZ();
        }
        finally {
            h.cCx = bl2;
        }
        return false;
    }

    private void a(int n2, int n3, int n4, Xl xl2, Xl xl3, int n5) {
        boolean bl2;
        boolean bl3 = this.bfR();
        boolean bl4 = bl2 = db.jn.Mm() && !db.getInstance().fD().isOpen();
        if (this.bfN()) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a((float)(n3 + 2), (float)(n4 - 2), xl2);
            if (bl3) {
                this.a((float)n2 - this.C(xl3) - 2.0f, (float)(n4 - 2), xl3);
            }
        } else if (bl2) {
            MutableInt mutableInt;
            MutableInt mutableInt2 = this.ha(n5);
            if (mutableInt2 != null) {
                this.a(mutableInt2, xl2, n3 + 2, n4 + 1, -1);
            }
            if (bl3 && (mutableInt = this.ha(n5 + 1)) != null) {
                this.a(mutableInt, xl3, n2 - this.g(xl3), n4 + 1, -1);
            }
        } else {
            this.b(xl2, n3 + 2, n4 + 1, -1);
            if (bl3) {
                this.b(xl3, n2 - this.g(xl3), n4 + 1, -1);
            }
        }
    }

    public boolean bfR() {
        return this.showNumbers.booleanValue();
    }

    public boolean bfS() {
        return this.showNumbers.isFalse() && this.removeNumberOffset.isTrue();
    }

    public boolean awH() {
        return this.graphicModeSettings.jl().booleanValue();
    }

    public boolean bfN() {
        return this.graphicModeSettings.jm().booleanValue();
    }

    public boolean bfT() {
        return this.graphicModeSettings.jq().booleanValue();
    }

    protected void a(float f2, float f3, Xl xl2) {
        float f4 = 2.0f * (float)this.getScaleY();
        aF.glPushMatrix();
        aF.glScalef(1.0f / f4, 1.0f / f4, 1.0f);
        db.customFontManager.a(MT.OPEN_SANS_REGULAR, f2 * f4, f3 * f4, 9.0f * f4, xl2, this.awH());
        aF.glPopMatrix();
    }

    protected float kB(String string) {
        float f2 = 2.0f * (float)this.getScaleY();
        return db.customFontManager.a(MT.OPEN_SANS_REGULAR, 9.0f * f2, string) / f2;
    }

    protected float C(Xl xl2) {
        float f2 = 2.0f * (float)this.getScaleY();
        return db.customFontManager.a(MT.OPEN_SANS_REGULAR, 9.0f * f2, xl2) / f2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void a(MutableInt mutableInt, Xl xl2, int n2, int n3, int n4) {
        boolean bl2 = db.minecraft.UO().ace();
        try {
            db.minecraft.UO().dF(this.bfT() && !xl2.ajE() && !xl2.ajG());
            db.jn.a(bk.b.SCOREBOARD, mutableInt, xl2, n2, n3, n4, this.awH());
        }
        finally {
            db.minecraft.UO().dF(bl2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void b(Xl xl2, int n2, int n3, int n4) {
        boolean bl2 = db.minecraft.UO().ace();
        aF.glPushMatrix();
        aF.glTranslatef(0.0f, 0.0f, db.minecraft.Va().adN());
        try {
            db.minecraft.UO().dF(this.bfT() && !xl2.ajE() && !xl2.ajG());
            db.minecraft.UO().a(xl2, n2, n3, n4, this.awH());
        }
        finally {
            db.minecraft.UO().dF(bl2);
            aF.glPopMatrix();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private int g(Xl xl2) {
        boolean bl2 = db.minecraft.UO().ace();
        try {
            db.minecraft.UO().dF(this.bfT() && !xl2.ajE() && !xl2.ajG());
            int n2 = db.minecraft.UO().g(xl2);
            return n2;
        }
        finally {
            db.minecraft.UO().dF(bl2);
        }
    }

    public aCN bfU() {
        return this.topBackground;
    }

    @Override
    public aCN Ic() {
        return this.getGraphicModeSettings().jg();
    }

    public MutableInt bfV() {
        return this.stringRenderId;
    }

    protected Xl D(Xl xl2) {
        String string = xl2.ajq();
        if (cdw.matcher(cdx.matcher(ais.bgP.matcher(WY.getTextWithoutFormattingCodes(string)).replaceAll("")).replaceAll("")).matches() && xl2.ajr() != null && !xl2.ajr().isEmpty()) {
            Xl xl3 = xl2.ajr().get(0);
            if (db.getInstance().fr().is1_14AndUp() && xl3.ajr() != null && !xl3.ajr().isEmpty()) {
                return xl3.ajr().get(0);
            }
            return xl3;
        }
        return xl2;
    }

    protected String kC(String string) {
        if (cdw.matcher(cdx.matcher(ais.bgP.matcher(WY.getTextWithoutFormattingCodes(string)).replaceAll("")).replaceAll("")).matches()) {
            return string.split(" ")[0];
        }
        return string;
    }

    @Override
    public double getScaleX() {
        if (this.defaultRendering.getValue().booleanValue()) {
            return new cb().getScaleFactor();
        }
        return super.getScaleX();
    }

    @Override
    public double getScaleY() {
        return this.getScaleX();
    }

    protected MutableInt ha(int n2) {
        return this.cdz.iC(n2);
    }

    private static class a {
        private a() {
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vm;
import net.badlion.a.WM;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHf;
import net.badlion.a.asw;
import net.badlion.a.atE;
import net.badlion.a.auh;
import net.badlion.a.aui;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class atO
extends bF
implements aHf {
    private static final aCN DEFAULT_COLOR = new aCN(0);
    private static final Vg[] cfp = new Vg[]{db.minecraft.UW().b(Vl.DIAMOND_SWORD), db.minecraft.UW().b(Vl.DIAMOND_BOOTS), db.minecraft.UW().b(Vl.DIAMOND_LEGGINGS), db.minecraft.UW().b(Vl.DIAMOND_CHESTPLATE), db.minecraft.UW().b(Vl.DIAMOND_HELMET), db.minecraft.UW().b(Vl.SHIELD)};
    @aBP
    private int armorIndex;
    private final transient auh aUF = new auh(this);
    private final transient MutableInt cfq = new MutableInt(-1);
    private final transient MutableInt cfr = new MutableInt(-1);
    private final transient MutableInt cfs = new MutableInt(-1);
    private transient az cft;
    private transient atE.b cfu;
    private transient boolean subMenuOpen = false;
    private transient boolean cfv = true;
    private transient f cfw = new b(l.MIDDLE_LEFT, 0.0f, 0.5f, 108.0f, 48.0f, 1920, 1080);
    private transient Pair<String, Integer> cfx = null;
    private transient Pair<String, Integer> cfy = null;

    public atO() {
        this(null);
    }

    public atO(atE.b b2) {
        super(LC.cW("ArmorStatusPiece") + (Object)((Object)b2), "", false, new Yv[0]);
        if (b2 != null) {
            this.armorIndex = b2.ordinal();
            this.cfu = b2;
        }
        this.iconDimension = new aU(104, 88);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.name = "ArmorStatusPiece" + (Object)((Object)this.cfu);
        this.bak();
        super.init();
    }

    @Override
    public void reset() {
        super.reset();
        this.bak();
    }

    public void bak() {
        atE atE2 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        int n2 = this.bgT() ? (this.bgV() ? 20 : (this.bgU() ? 26 : 20)) : 16;
        n2 += atE2.bgR() ? 16 : 0;
        int n3 = 16 + (this.bgT() && !atE2.bgR() ? 8 : 0);
        this.cfw.setSize(n2 += 6, n3);
    }

    @Override
    public f aDS() {
        return this.cfw;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            int n2;
            int n3;
            int n4;
            String string;
            boolean bl2;
            Vg vg2 = Vm.aLl;
            atE atE2 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
            if (db.getInstance().fD().isOpen()) {
                vg2 = cfp[this.armorIndex];
            } else {
                switch (this.bgX()) {
                    case OFFHAND: {
                        vg2 = db.minecraft.UP().YF().abl();
                        break;
                    }
                    case HAND: {
                        vg2 = db.minecraft.UP().YD();
                        break;
                    }
                    case FEET: 
                    case LEGGINGS: 
                    case CHEST: 
                    case HELMET: {
                        vg2 = db.minecraft.UW().cM(this.cfu.ordinal());
                    }
                }
            }
            if ((vg2.isEmpty() || vg2.kC().getItem() == null || vg2.isEmpty()) && atE2.bgP().getValue().booleanValue()) {
                this.c(atE2);
            }
            if (vg2.isEmpty() || vg2.kC().getItem() == null || !atE2.isEnabled() || vg2.isEmpty()) {
                return;
            }
            if (this.mz() == null) {
                return;
            }
            this.aDY();
            boolean bl3 = false;
            int n5 = this.ayg();
            int n6 = 0;
            int n7 = this.ayf();
            this.aUF.c((float)bl3, n6, this.bfx(), this.bfy(), atE2.Ic());
            int n8 = n5 / 2 - 8;
            int n9 = n6;
            boolean bl4 = atE2.getGraphicModeSettings().iG().isTrue();
            atE.a a2 = atE2.bgF();
            boolean bl5 = bl2 = atE2.bgG() == aui.HORIZONTAL;
            if (!(!atE2.bgD().isTrue() || bl2 && atE2.isLocked())) {
                string = vg2.getDisplayName();
                if (this.cfx == null || !this.cfx.getA().equals(string)) {
                    this.cfx = new Pair<String, Integer>(string, this.cq(string));
                }
                n4 = this.cfx.getB();
                n3 = 29;
                n2 = vg2.aaH() <= 0 || a2 == atE.a.BAR ? 3 : 5;
                n2 += atE2.bgR() ? 0 : 5;
                switch (atE2.bgH()) {
                    case TOP: {
                        n2 = n7 / 2 + 8;
                        break;
                    }
                    case LEFT: {
                        n3 = n8 - n4 + (a2 != atE.a.BAR ? 20 : 0);
                        if (!bl4) break;
                        n3 += 4;
                        break;
                    }
                }
                if (bl4) {
                    n3 -= 8;
                    n2 -= 3;
                }
                if (bl2) {
                    n3 += 6;
                }
                this.a(n3, n2, string, atE2.bgO(), this.cfr);
            }
            string = this.an(vg2);
            n4 = 0;
            if (!string.isEmpty()) {
                if (this.cfy == null || !this.cfy.getA().equals(string)) {
                    this.cfy = new Pair<String, Integer>(string, this.cq(string));
                }
                n4 = this.cfy.getB();
            }
            n3 = this.ayg() / 2 - n4 / 2 + (atE2.getGraphicModeSettings().iG().isFalse() ? 7 : 4);
            if (this.bgV()) {
                ++n3;
            }
            if (this.bgU()) {
                n3 += 2;
            }
            n2 = 25;
            switch (atE2.bgH()) {
                case TOP: {
                    n9 = n7 - 17;
                    n2 = 3;
                    break;
                }
                case LEFT: {
                    n8 = this.ayg() - 18;
                    n3 = n8 - n4 + 10;
                    n2 = n7 / 2 - (atE2.bgD().isTrue() ? -6 : 0);
                    break;
                }
                case RIGHT: {
                    n8 = 2;
                    n2 = n7 / 2 - (atE2.bgD().isTrue() ? -6 : 0);
                    n3 = 29;
                }
            }
            if (vg2.aaH() > 0 && (a2 == atE.a.BOTH || a2 == atE.a.DURABILITY)) {
                if (bl4) {
                    switch (atE2.bgH()) {
                        case TOP: {
                            n3 -= 3;
                            n2 -= 2;
                            break;
                        }
                        case BOTTOM: {
                            n3 -= 3;
                            n2 -= 7;
                            break;
                        }
                        default: {
                            n3 -= 8;
                            n2 -= 4;
                        }
                    }
                }
                if (vg2.aaT() && !asw.isOnSkyblock() || atE2.bgC().isFalse()) {
                    this.a(n3, n2, string, this.au(1.0 - (double)vg2.aaI() / (double)vg2.aaH()), this.cfq);
                }
            }
            this.f(vg2, n8, n9);
            this.aDZ();
        }
    }

    public void c(atE atE2) {
        WM wM2;
        this.aDY();
        String string = null;
        switch (this.cfu) {
            case FEET: {
                string = "empty_armor_slot_boots";
                break;
            }
            case LEGGINGS: {
                string = "empty_armor_slot_leggings";
                break;
            }
            case CHEST: {
                string = "empty_armor_slot_chestplate";
                break;
            }
            case HELMET: {
                string = "empty_armor_slot_helmet";
                break;
            }
            case OFFHAND: {
                if (!db.getInstance().fr().is1_12AndUp()) break;
                string = "empty_armor_slot_shield";
            }
        }
        String string2 = "minecraft:" + (db.getInstance().fr().is1_14AndUp() ? "item" : "items") + "/";
        WM wM3 = wM2 = string == null ? null : db.minecraft.dG(string2 + string);
        if (wM2 != null) {
            int n2 = this.ayg() / 2 - 8;
            int n3 = 0;
            int n4 = this.ayf();
            switch (atE2.bgH()) {
                case TOP: {
                    n3 = n4 - 17;
                    break;
                }
                case LEFT: {
                    n2 = this.ayg() - 18;
                    break;
                }
                case RIGHT: {
                    n2 = 2;
                }
            }
            aCN aCN2 = atE2.bgQ();
            float f2 = aCN2.bqZ();
            float f3 = aCN2.bra();
            float f4 = aCN2.brb();
            float f5 = aCN2.getAlpha();
            db.iW.aem();
            db.iW.adZ();
            db.iW.aW(770, 771);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.minecraft.UM().q(db.jd.dY("minecraft:blc/textures/armorstatus/" + string + ".png"));
            aF.glTranslated(n2, n3, 0.0);
            db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
            db.ja.A(0.0, 0.0, 0.0).b(0.0, 0.0).B(f2, f3, f4, f5).endVertex();
            db.ja.A(0.0, 16.0, 0.0).b(0.0, 1.0).B(f2, f3, f4, f5).endVertex();
            db.ja.A(16.0, 16.0, 0.0).b(1.0, 1.0).B(f2, f3, f4, f5).endVertex();
            db.ja.A(16.0, 0.0, 0.0).b(1.0, 0.0).B(f2, f3, f4, f5).endVertex();
            db.ja.RH();
            aF.glTranslated(-n2, -n3, 0.0);
        }
        this.aDZ();
    }

    public boolean abu() {
        Vg vg2 = Vm.aLl;
        switch (this.bgX()) {
            case OFFHAND: {
                vg2 = db.minecraft.UP().YF().abl();
                break;
            }
            case HAND: {
                vg2 = db.minecraft.UP().YD();
                break;
            }
            case FEET: 
            case LEGGINGS: 
            case CHEST: 
            case HELMET: {
                vg2 = db.minecraft.UW().cM(this.armorIndex);
            }
        }
        return !vg2.isEmpty();
    }

    @Override
    public void setEnabled(boolean bl2) {
        if (!this.cfv) {
            return;
        }
        this.cft.setValue(bl2);
        if (bl2 && !this.cft.booleanValue()) {
            super.setEnabled(false);
        } else {
            super.setEnabled(bl2);
        }
    }

    @Override
    public boolean apH() {
        return !(this.box instanceof i);
    }

    public boolean bgS() {
        return this.cfv;
    }

    public void gu(boolean bl2) {
        this.cfv = bl2;
    }

    private String an(Vg vg2) {
        String string;
        String string2 = this.bgT() ? (this.bgU() ? vg2.aaH() - vg2.aaI() + "/" + vg2.aaH() : String.valueOf(vg2.aaH() - vg2.aaI())) : (string = "");
        if (this.bgV()) {
            string = (int)((1.0 - (double)vg2.aaI() / (double)vg2.aaH()) * 100.0) + "%";
        }
        return string;
    }

    private int cq(String string) {
        if (db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().getGraphicModeSettings().iG().isFalse()) {
            return db.minecraft.UO().cq(string);
        }
        return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 8.8f, string);
    }

    private void f(Vg vg2, int n2, int n3) {
        float f2 = (float)vg2.aaJ() - db.minecraft.UR().ake();
        if (f2 > 0.0f) {
            db.iW.aes();
            float f3 = 1.0f + f2 / 5.0f;
            db.iW.s(n2 + 8, n3 + 12, 0.0f);
            db.iW.r(1.0f / f3, (f3 + 1.0f) / 2.0f, 1.0f);
            db.iW.s(-(n2 + 8), -(n3 + 12), 0.0f);
        }
        this.a(vg2, n2, n3);
        if (f2 > 0.0f) {
            db.iW.aet();
        }
        aF.glTranslatef(0.0f, 0.0f, 50.0f);
        this.g(vg2, n2, n3);
        aF.glTranslatef(0.0f, 0.0f, -50.0f);
    }

    private void g(@NotNull Vg vg2, int n2, int n3) {
        int n4;
        atE atE2 = this.getActiveModProfile().getArmorStatus();
        if (vg2.isEmpty()) {
            return;
        }
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgE().booleanValue();
        int n5 = n4 = bl2 ? 0 : vg2.getStackSize();
        if (bl2) {
            for (Vg vg3 : db.minecraft.UP().YF().getContents()) {
                if (vg3.isEmpty() || !vg2.l(vg3)) continue;
                n4 += vg3.getStackSize();
            }
        }
        if (n4 > 1) {
            Object object = String.valueOf(n4);
            if (vg2.getStackSize() < 1) {
                object = (Object)((Object)WY.RED) + String.valueOf(vg2.getStackSize());
            }
            aF.glScalef(0.5f, 0.5f, 0.0f);
            this.a(this.cfs, (float)(n2 + 19 - 2 - this.cq((String)object)), (float)(n3 + 6 + 3), (String)object, atE2.getGraphicModeSettings().iG().booleanValue(), atE2.getGraphicModeSettings().jp().booleanValue(), new aCN(-1));
            aF.glScalef(-0.5f, -0.5f, 0.0f);
        }
        if (atE2.bgF() != atE.a.DURABILITY && (vg2.aaT() && !asw.isOnSkyblock() || atE2.bgC().isFalse()) && vg2.aaH() != 0) {
            int n6 = (int)Math.round(13.0 - (double)vg2.aaI() * 13.0 / (double)vg2.aaH());
            int n7 = (int)Math.round(255.0 - (double)vg2.aaI() * 255.0 / (double)vg2.aaH());
            db.iW.adS();
            db.iW.adZ();
            db.iW.aen();
            db.iW.n(770, 771, 1, 0);
            Wf wf2 = db.ja;
            wf2.a(7, Wf.a.POSITION_COLOR);
            this.a(wf2, n2 + 2, n3 + 13, 13, 2, 0, 0);
            this.a(wf2, n2 + 2, n3 + 13, 12, 1, (255 - n7) / 4, 64);
            this.a(wf2, n2 + 2, n3 + 13, n6, 1, 255 - n7, n7);
            wf2.RH();
            db.iW.adT();
            db.iW.aem();
        }
    }

    private void a(Wf wf2, int n2, int n3, int n4, int n5, int n6, int n7) {
        wf2.A(n2, n3 + n5, 0.0).p(n6, n7, 0, 255).endVertex();
        wf2.A(n2 + n4, n3 + n5, 0.0).p(n6, n7, 0, 255).endVertex();
        wf2.A(n2 + n4, n3, 0.0).p(n6, n7, 0, 255).endVertex();
        wf2.A(n2, n3, 0.0).p(n6, n7, 0, 255).endVertex();
    }

    private aCN au(double d2) {
        atE atE2 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        if (d2 >= 0.6) {
            return atE2.bgN();
        }
        if (d2 >= 0.4) {
            return atE2.bgM();
        }
        if (d2 >= 0.1) {
            return atE2.bgL();
        }
        if (d2 > 0.0) {
            return atE2.bgK();
        }
        return DEFAULT_COLOR;
    }

    private void a(int n2, int n3, String string, aCN aCN2, MutableInt mutableInt) {
        atE atE2 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        boolean bl2 = atE2.getGraphicModeSettings().iG().isTrue();
        float f2 = 0.64f * (bl2 ? 0.45f : 0.5f);
        aF.glPushMatrix();
        if (bl2) {
            aF.glTranslatef((float)n2 * f2 + 2.0f, (float)n3 * f2, 0.0f);
        }
        aF.glScalef(f2, f2, 1.0f);
        this.a(mutableInt, (float)n2, (float)n3, string, bl2, (boolean)atE2.getGraphicModeSettings().jp().getValue(), aCN2);
        aF.glPopMatrix();
    }

    private boolean bgT() {
        return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgF() != atE.a.BAR;
    }

    private boolean bgU() {
        return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgI().isTrue();
    }

    private boolean bgV() {
        return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgJ().isTrue();
    }

    public void a(az az2) {
        this.cft = az2;
    }

    public void a(atE.b b2) {
        if (this.armorIndex < 0 || this.armorIndex >= atE.b.values().length) {
            this.armorIndex = b2.ordinal();
            this.cfu = b2;
        }
    }

    public az bgW() {
        return this.cft;
    }

    @Override
    public boolean isEnabled() {
        atE atE2 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        if (!atE2.isEnabled()) {
            return false;
        }
        return this.cft.booleanValue();
    }

    public atE.b bgX() {
        if (this.cfu == null) {
            this.cfu = atE.b.values()[this.armorIndex];
        }
        return this.cfu;
    }

    @Override
    public void setName(String string) {
    }

    @Override
    public String getName() {
        return this.bgX().getFancyName();
    }

    @Override
    public String apv() {
        return this.bgX().getFancyName();
    }

    @Override
    public String aqI() {
        return this.bgX().getFancyName();
    }

    @Override
    public boolean aqJ() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl2) {
        this.subMenuOpen = bl2;
    }

    @Override
    public boolean aqK() {
        return false;
    }

    @Override
    public void eI(boolean bl2) {
    }

    void resetCache() {
        this.cfx = null;
        this.cfy = null;
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
    }
}


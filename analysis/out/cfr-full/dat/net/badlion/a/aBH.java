/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.EI;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Us;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vj;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aHf;
import net.badlion.a.db;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.aW;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

@aBX(bpW="3.18.2")
public class abh
extends Ys {
    @aBP
    private MutableFloat itemSize = new MutableFloat(1.0f);
    @aBP
    private MutableFloat itemPosX = new MutableFloat(1.0f);
    @aBP
    private MutableFloat itemPosY = new MutableFloat(1.0f);
    @aBP
    private MutableFloat itemPosZ = new MutableFloat(1.0f);
    @aBP
    private MutableBoolean ignoreHaste = new MutableBoolean(false);
    @aBP
    private MutableBoolean scaleSwing = new MutableBoolean(false);
    @aBP
    private MutableFloat rotateYaw = new MutableFloat(0.0f);
    @aBP
    private MutableFloat rotatePitch = new MutableFloat(0.0f);
    @aBP
    private MutableFloat rotateRoll = new MutableFloat(0.0f);
    @aBP
    private MutableFloat swingSpeed = new MutableFloat(1.0f);
    @aBP
    private final Map<String, a> customItemSettingsMap = new LinkedHashMap<String, a>();
    private transient Vg aUE;

    public abh() {
        super(LC.cW("Item Size"), LC.cW("Change the appearance of held items in first person."), false, Yv.VISUAL);
        this.iconDimension = new aU(58, 58);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        YQ yQ2 = yO2.fg(LC.b("Global", new Object[0]));
        YQ yQ3 = yQ2.fi(LC.b("Size", new Object[0]));
        yQ3.a(new Zl(LC.b("Item Size", new Object[0]), this.itemSize, 0.2f, 1.5f, 0.01f), new Zh(LC.b("Scale Swing", new Object[0]), this.scaleSwing, this.refreshSettingsPageCallback()));
        YQ yQ4 = yQ2.fi(LC.b("Position", new Object[0]));
        yQ4.a(new Zl(LC.b("X Position", new Object[0]), this.itemPosX, 0.0f, 2.0f, 0.01f), new Zl(LC.b("Y Position", new Object[0]), this.itemPosY, 0.0f, 2.0f, 0.01f), new Zl(LC.b("Z Position", new Object[0]), this.itemPosZ, 0.0f, 2.0f, 0.01f));
        YQ yQ5 = yQ2.fi(LC.b("Rotation", new Object[0]));
        yQ5.a(new Zl(LC.b("Yaw Rotation", new Object[0]), this.rotateYaw, -1.0f, 1.0f, 0.01f), new Zl(LC.b("Pitch Rotation", new Object[0]), this.rotatePitch, -1.0f, 1.0f, 0.01f), new Zl(LC.b("Roll Rotation", new Object[0]), this.rotateRoll, -1.0f, 1.0f, 0.01f));
        YQ yQ6 = yQ2.fi(LC.b("Swing", new Object[0]));
        yQ6.a(new Zh(LC.b("Ignore Haste", new Object[0]), this.ignoreHaste), new Zl(LC.b("Swing Speed", new Object[0]), this.swingSpeed, 0.25f, 3.0f, 0.25f));
        YQ yQ7 = yO2.fg(LC.b("Custom Items", new Object[0]));
        ArrayList<a> arrayList = new ArrayList<a>(this.customItemSettingsMap.values());
        yQ7.K(new FC(this, f3, arrayList, aHf2 -> {
            if (aHf2 instanceof a) {
                this.customItemSettingsMap.remove(((a)aHf2).itemKey);
                this.refreshSettingsPage();
            }
        }, (aHf2, f2) -> {
            if (!(aHf2 instanceof a)) {
                return new ArrayList();
            }
            a a2 = (a)aHf2;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Item", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((EI)((EI)((EI)new EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(string -> {
                try {
                    String string2;
                    String string3;
                    Ve ve2;
                    String string4 = string.toLowerCase(Locale.ROOT).replace(" ", "_");
                    Vg vg2 = aW.H(string4, 0);
                    if (vg2.isEmpty() && (vg2 = aW.H(string4 = this.fo(string4), 0)).isEmpty()) {
                        vg2 = db.minecraft.UW().c(string4, 1, 0);
                    }
                    if (!vg2.isEmpty() && (ve2 = vg2.kC()) != null && ve2.aap() != 0 && !(string3 = a2.aqL()).equals(string2 = this.p(vg2))) {
                        a2.fp(string2);
                        this.refreshSettingsPage();
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
            })).ck(a2.apv())}));
            arrayList.add(new AO("mod-list-options-option-sub-option-button", LC.b("Use held item", new Object[0])).f(() -> {
                Ve ve2;
                Vg vg2 = db.minecraft.UP().YD();
                if (!vg2.isEmpty() && (ve2 = vg2.kC()) != null && ve2.aap() != 0) {
                    a2.fp(this.p(vg2));
                    this.refreshSettingsPage();
                }
            }));
            arrayList.add(new Ah(LC.b("Size", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a(LC.b("Item Size", new Object[0]), f2.floatValue(), 0.2f, 1.5f, a2.itemSize));
            arrayList.add(this.a("Scale Swing", f2.floatValue(), a2.scaleSwing));
            arrayList.add(new Ah(LC.b("Position", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a(LC.b("X Position", new Object[0]), f2.floatValue(), 0.0f, 2.0f, a2.itemPosX));
            arrayList.add(this.a(LC.b("Y Position", new Object[0]), f2.floatValue(), 0.0f, 2.0f, a2.itemPosY));
            arrayList.add(this.a(LC.b("Z Position", new Object[0]), f2.floatValue(), 0.0f, 2.0f, a2.itemPosZ));
            arrayList.add(new Ah(LC.b("Rotation", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a(LC.b("Yaw Rotation", new Object[0]), f2.floatValue(), -1.0f, 1.0f, a2.rotateYaw));
            arrayList.add(this.a(LC.b("Pitch Rotation", new Object[0]), f2.floatValue(), -1.0f, 1.0f, a2.rotatePitch));
            arrayList.add(this.a(LC.b("Roll Rotation", new Object[0]), f2.floatValue(), -1.0f, 1.0f, a2.rotateRoll));
            arrayList.add(new Ah(LC.b("Swing", new Object[0])).bT("mod-list-options-option-sub-option-header"));
            arrayList.add(this.a("Ignore Haste", f2.floatValue(), a2.ignoreHaste));
            arrayList.add(this.a(LC.b("Swing Speed", new Object[0]), f2.floatValue(), 0.25f, 3.0f, 0.25f, a2.swingSpeed));
            return arrayList;
        }));
        yQ7.a(LC.b("Add Custom Item", new Object[0]), () -> {
            a a2 = this.aqw();
            this.customItemSettingsMap.put(a2.itemKey, a2);
            this.refreshSettingsPage();
        });
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.itemSize.setValue(1.0f);
        this.scaleSwing.setValue(false);
        this.itemPosX.setValue(1.0f);
        this.itemPosY.setValue(1.0f);
        this.itemPosZ.setValue(1.0f);
        this.rotateYaw.setValue(0.0f);
        this.rotatePitch.setValue(0.0f);
        this.rotateRoll.setValue(0.0f);
        this.ignoreHaste.setValue(false);
        this.swingSpeed.setValue(1.0f);
        this.customItemSettingsMap.clear();
        super.reset();
    }

    public void cI(float f2) {
        this.cK(f2).ifPresent(vg2 -> {
            Optional<a> optional = this.fn(this.p((Vg)vg2));
            if (optional.isPresent() && optional.get().isEnabled()) {
                optional.get().aqM();
            } else {
                float f2 = this.itemPosX.floatValue() - 1.0f;
                float f3 = this.itemPosY.floatValue() - 1.0f;
                float f4 = this.itemPosZ.floatValue() - 1.0f;
                db.iW.s(f2, f3, f4);
            }
        });
    }

    public void cJ(float f2) {
        this.cK(f2).ifPresent(vg2 -> {
            Optional<a> optional = this.fn(this.p((Vg)vg2));
            if (optional.isPresent() && optional.get().isEnabled()) {
                optional.get().aqN();
            } else {
                float f2 = this.itemSize.floatValue();
                db.iW.r(f2, f2, f2);
                float f3 = 180.0f * this.rotateYaw.floatValue();
                db.iW.A(f3, 0.0f, 1.0f, 0.0f);
                float f4 = 180.0f * this.rotatePitch.floatValue();
                db.iW.A(f4, 0.0f, 0.0f, 1.0f);
                float f5 = 180.0f * this.rotateRoll.floatValue();
                db.iW.A(f5, 1.0f, 0.0f, 0.0f);
            }
        });
    }

    public int n(UI uI2) {
        Us us2 = db.minecraft;
        UP uP2 = us2.UP();
        if (uP2 == null) {
            return -1;
        }
        Vj vj2 = us2.Ve().cV(3);
        Vj vj3 = us2.Ve().cV(4);
        Vg vg2 = uP2.YD();
        if (this.isEnabled() && us2.getGameSettings().ahf() == 0 && uI2.WI().equals(uP2.WI()) && !vg2.isEmpty()) {
            Optional<a> optional = this.fn(this.p(vg2));
            boolean bl2 = this.ignoreHaste.booleanValue();
            float f2 = this.swingSpeed.floatValue();
            if (optional.isPresent()) {
                a a2 = optional.get();
                bl2 = a2.ignoreHaste.booleanValue();
                f2 = a2.swingSpeed.floatValue();
            }
            int n2 = 6;
            if (!bl2 && uP2.a(vj2)) {
                n2 -= 1 + uP2.b(vj2).ajZ();
            } else if (!bl2 && uP2.a(vj3)) {
                n2 += (1 + uP2.b(vj3).ajZ()) * 2;
            }
            return (int)((float)n2 / f2);
        }
        return -1;
    }

    public float aqt() {
        if (!this.isEnabled()) {
            return 1.0f;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return 1.0f;
        }
        Vg vg2 = uP2.YD();
        if (vg2.isEmpty()) {
            return 1.0f;
        }
        Optional<a> optional = this.fn(this.p(vg2));
        return optional.map(a::aqu).orElseGet(this::aqu).floatValue();
    }

    private float aqu() {
        if (!this.scaleSwing.booleanValue()) {
            return 1.0f;
        }
        return this.itemSize.floatValue();
    }

    private Optional<Vg> cK(float f2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return Optional.empty();
        }
        if (this.aUE == null || f2 < 0.1f) {
            this.aUE = uP2.YD();
        }
        return this.aUE.isEmpty() ? Optional.empty() : Optional.of(this.aUE);
    }

    public Optional<a> o(Vg vg2) {
        return this.fn(this.p(vg2));
    }

    private Optional<a> fn(String string) {
        a a2 = this.customItemSettingsMap.get(string);
        if (a2 != null) {
            return Optional.of(a2);
        }
        return Optional.empty();
    }

    private Optional<a> aqv() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return Optional.empty();
        }
        Vg vg2 = this.aUE;
        if (vg2 == null || vg2.isEmpty()) {
            return Optional.empty();
        }
        return this.fn(this.p(vg2));
    }

    private String p(Vg vg2) {
        String string = vg2.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        return this.fo(string);
    }

    private String fo(String string) {
        aBS aBS2 = db.getInstance().fr();
        if (aBS2.is1_14AndUp()) {
            switch (string) {
                case "enchanted_golden_apple": {
                    string = "golden_apple";
                    break;
                }
                case "oak_planks": 
                case "spruce_planks": 
                case "birch_planks": 
                case "jungle_planks": 
                case "acacia_planks": 
                case "dark_oak_planks": {
                    string = "planks";
                    break;
                }
                case "oak_log": 
                case "spruce_log": 
                case "birch_log": 
                case "jungle_log": 
                case "acacia_log": 
                case "dark_oak_log": {
                    string = "log";
                    break;
                }
                case "splash_potion": {
                    string = "potion";
                }
            }
        } else {
            switch (string) {
                case "splash_potion": {
                    string = "potion";
                    break;
                }
                case "oak_wood": 
                case "spruce_wood": 
                case "birch_wood": 
                case "jungle_wood": 
                case "acacia_wood": 
                case "dark_oak_wood": {
                    string = "log";
                    break;
                }
                case "oak_wood_planks": 
                case "spruce_wood_planks": 
                case "birch_wood_planks": 
                case "jungle_wood_planks": 
                case "acacia_wood_planks": 
                case "dark_oak_wood_planks": {
                    string = "planks";
                    break;
                }
            }
        }
        return string;
    }

    private zu<?> a(String string, float f2, float f3, float f4, MutableFloat mutableFloat) {
        return this.a(string, f2, f3, f4, 0.01f, mutableFloat);
    }

    private zu<?> a(String string, float f3, float f4, float f5, float f6, MutableFloat mutableFloat) {
        return ((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f3 - 20.0f, 30.0f, f3 - 20.0f, 300.0f)).d(new zu[]{new Ah(string).bT("mod-list-options-option-sub-option-label"), ((Iw)((Iw)((Iw)new Iw((iq2, f2) -> mutableFloat.setValue(f2)).bT("mod-option-slider")).D(f4, f5)).aM(f6)).aN(mutableFloat.floatValue())});
    }

    private zu<?> a(String string, float f2, MutableBoolean mutableBoolean) {
        return ((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new zu[]{new Aw(mutableBoolean).bT("mod-list-options-option-sub-option-toggle-switch"), new Ah(string).bT("mod-list-options-option-sub-option-label")});
    }

    private a aqw() {
        a a2 = new a();
        a2.setEnabled(true);
        a2.itemSize.setValue((Number)this.itemSize.getValue());
        a2.itemPosX.setValue(this.itemPosX.floatValue());
        a2.itemPosY.setValue(this.itemPosY.floatValue());
        a2.itemPosZ.setValue(this.itemPosZ.floatValue());
        a2.ignoreHaste.setValue(this.ignoreHaste.getValue());
        a2.scaleSwing.setValue(this.scaleSwing.getValue());
        a2.rotateYaw.setValue((Number)this.rotateYaw.getValue());
        a2.rotatePitch.setValue((Number)this.rotatePitch.getValue());
        a2.rotateRoll.setValue((Number)this.rotateRoll.getValue());
        a2.swingSpeed.setValue((Number)this.swingSpeed.getValue());
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return a2;
        }
        Vg vg2 = uP2.YD();
        if (!vg2.isEmpty()) {
            a2.fp(this.p(vg2));
        }
        return a2;
    }

    public MutableFloat aqx() {
        MutableFloat mutableFloat = this.itemSize;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().itemSize;
        }
        return mutableFloat;
    }

    public MutableFloat aqy() {
        MutableFloat mutableFloat = this.itemPosX;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().itemPosX;
        }
        return mutableFloat;
    }

    public MutableFloat aqz() {
        MutableFloat mutableFloat = this.itemPosY;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().itemPosY;
        }
        return mutableFloat;
    }

    public MutableFloat aqA() {
        MutableFloat mutableFloat = this.itemPosZ;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().itemPosZ;
        }
        return mutableFloat;
    }

    public MutableBoolean aqB() {
        MutableBoolean mutableBoolean = this.ignoreHaste;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().ignoreHaste;
        }
        return mutableBoolean;
    }

    public MutableBoolean aqC() {
        MutableBoolean mutableBoolean = this.scaleSwing;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().scaleSwing;
        }
        return mutableBoolean;
    }

    public MutableFloat aqD() {
        MutableFloat mutableFloat = this.rotateYaw;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().rotateYaw;
        }
        return mutableFloat;
    }

    public MutableFloat aqE() {
        MutableFloat mutableFloat = this.rotatePitch;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().rotatePitch;
        }
        return mutableFloat;
    }

    public MutableFloat aqF() {
        MutableFloat mutableFloat = this.rotateRoll;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().rotateRoll;
        }
        return mutableFloat;
    }

    public MutableFloat aqG() {
        MutableFloat mutableFloat = this.swingSpeed;
        Optional<a> optional = this.aqv();
        if (optional.isPresent()) {
            return optional.get().swingSpeed;
        }
        return mutableFloat;
    }

    public Vg aqH() {
        return this.aUE;
    }

    public void q(Vg vg2) {
        this.aUE = vg2;
    }

    public static class a
    implements aHf {
        @aBP
        private String itemKey = "golden_apple";
        @aBP
        private MutableFloat itemSize = new MutableFloat(1.0f);
        @aBP
        private MutableFloat itemPosX = new MutableFloat(1.0f);
        @aBP
        private MutableFloat itemPosY = new MutableFloat(1.0f);
        @aBP
        private MutableFloat itemPosZ = new MutableFloat(1.0f);
        @aBP
        private MutableBoolean ignoreHaste = new MutableBoolean(false);
        @aBP
        private MutableBoolean scaleSwing = new MutableBoolean(false);
        @aBP
        private MutableFloat rotateYaw = new MutableFloat(0.0f);
        @aBP
        private MutableFloat rotatePitch = new MutableFloat(0.0f);
        @aBP
        private MutableFloat rotateRoll = new MutableFloat(0.0f);
        @aBP
        private MutableFloat swingSpeed = new MutableFloat(1.0f);
        @aBP
        private boolean enabled;
        private transient boolean subMenuOpen = false;
        private transient boolean confirmingDeletion = false;

        @Override
        public boolean isEnabled() {
            return this.enabled;
        }

        @Override
        public void setEnabled(boolean bl2) {
            this.enabled = bl2;
        }

        public float aqu() {
            if (!this.scaleSwing.booleanValue()) {
                return 1.0f;
            }
            return this.itemSize.floatValue();
        }

        @Override
        public String apv() {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : this.itemKey.split("_")) {
                stringBuilder.append(StringUtils.capitalize((String)string)).append(" ");
            }
            return stringBuilder.toString().trim();
        }

        @Override
        public String aqI() {
            return this.apv();
        }

        @Override
        public String getName() {
            return "ItemSize-Item-" + this.itemKey;
        }

        @Override
        public void setName(String string) {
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
            return this.confirmingDeletion;
        }

        @Override
        public void eI(boolean bl2) {
            this.confirmingDeletion = bl2;
        }

        public String aqL() {
            return this.itemKey;
        }

        public void fp(String string) {
            this.itemKey = string;
        }

        public void aqM() {
            float f2 = this.itemPosX.floatValue() - 1.0f;
            float f3 = this.itemPosY.floatValue() - 1.0f;
            float f4 = this.itemPosZ.floatValue() - 1.0f;
            db.iW.s(f2, f3, f4);
        }

        public void aqN() {
            float f2 = this.itemSize.floatValue();
            db.iW.r(f2, f2, f2);
            float f3 = 180.0f * this.rotateYaw.floatValue();
            db.iW.A(f3, 0.0f, 1.0f, 0.0f);
            float f4 = 180.0f * this.rotatePitch.floatValue();
            db.iW.A(f4, 0.0f, 0.0f, 1.0f);
            float f5 = 180.0f * this.rotateRoll.floatValue();
            db.iW.A(f5, 1.0f, 0.0f, 0.0f);
        }
    }
}


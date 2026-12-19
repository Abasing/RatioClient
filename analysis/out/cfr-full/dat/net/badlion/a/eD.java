/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.Yr;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aFJ;
import net.badlion.a.aFL;
import net.badlion.a.aNH;
import net.badlion.a.dP;
import net.badlion.a.db;
import net.badlion.a.ee;
import net.badlion.a.ef;
import net.badlion.a.eg;
import net.badlion.a.gl;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.clientcommon.util.aC;
import net.badlion.clientcommon.util.ag;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class ed
implements dP,
gl {
    public static final String[] DEFAULT_SPRAYS = new String[]{"40", "", "", "", "", ""};
    private String[] sprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
    private transient String[] runtimeSprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
    private Xv.a wheelKey = Xv.a.KEY_Y;
    private Xv.a spraysKey = Xv.a.KEY_U;
    private Xv.a spray1Key = Xv.a.KEY_1;
    private Xv.a spray2Key = Xv.a.KEY_2;
    private Xv.a spray3Key = Xv.a.KEY_3;
    private Xv.a spray4Key = Xv.a.KEY_4;
    private Xv.a spray5Key = Xv.a.KEY_5;
    private Xv.a spray6Key = Xv.a.KEY_6;
    private boolean migratedKeys = false;
    private gm wheelKeybind = new gm(Xv.a.KEY_Y, false, false, false);
    private gm spraysKeybind = new gm(Xv.a.KEY_U, false, false, false);
    private gm spray1Keybind = new gm(Xv.a.KEY_1, false, false, false);
    private gm spray2Keybind = new gm(Xv.a.KEY_2, false, false, false);
    private gm spray3Keybind = new gm(Xv.a.KEY_3, false, false, false);
    private gm spray4Keybind = new gm(Xv.a.KEY_4, false, false, false);
    private gm spray5Keybind = new gm(Xv.a.KEY_5, false, false, false);
    private gm spray6Keybind = new gm(Xv.a.KEY_6, false, false, false);
    private Map<String, gm> sprayKeybindConfigs = new HashMap<String, gm>();
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient a icon = new a(null, 100, 100);

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.wheelKeybind.b(this.wheelKey);
            this.spraysKeybind.b(this.spraysKey);
            this.spray1Keybind.b(this.spray1Key);
            this.spray2Keybind.b(this.spray2Key);
            this.spray3Keybind.b(this.spray3Key);
            this.spray4Keybind.b(this.spray4Key);
            this.spray5Keybind.b(this.spray5Key);
            this.spray6Keybind.b(this.spray6Key);
            this.migratedKeys = true;
        }
        this.wheelKeybind.c(Xv.a.KEY_Y);
        this.spraysKeybind.c(Xv.a.KEY_U);
        this.spray1Keybind.c(Xv.a.KEY_1);
        this.spray1Keybind.H(true);
        this.spray2Keybind.c(Xv.a.KEY_2);
        this.spray2Keybind.H(true);
        this.spray3Keybind.c(Xv.a.KEY_3);
        this.spray3Keybind.H(true);
        this.spray4Keybind.c(Xv.a.KEY_4);
        this.spray4Keybind.H(true);
        this.spray5Keybind.c(Xv.a.KEY_5);
        this.spray5Keybind.H(true);
        this.spray6Keybind.c(Xv.a.KEY_6);
        this.spray6Keybind.H(true);
        yr2.a(new gn(LC.b("Sprays", new Object[0]), LC.b("Sprays Menu", new Object[0]), this.spraysKeybind, new ee(this)), new gn(LC.b("Sprays", new Object[0]), LC.b("Sprays Wheel", new Object[0]), this.wheelKeybind, new ef(this)));
        ag ag2 = db.jp.cT("emote-model-manager");
        ag ag3 = db.jp.cT("cosmetic-load-generic");
        ag ag4 = db.jp.cT("try-load-cosmetics");
        List list = Stream.of(ag2, ag3, ag4).filter(Objects::nonNull).collect(Collectors.toList());
        if (list.isEmpty()) {
            this.jG();
            this.validate();
        } else {
            aC.w(list).U(() -> db.minecraft.q(() -> {
                this.jG();
                this.validate();
            }));
        }
    }

    @Override
    public void validate() {
        int n2;
        if (this.sprays == null) {
            this.sprays = Arrays.copyOf(DEFAULT_SPRAYS, DEFAULT_SPRAYS.length);
        }
        String[] stringArray = Arrays.copyOf(this.sprays, this.sprays.length);
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            if (this.V(stringArray[n2])) continue;
            stringArray[n2] = "";
        }
        for (n2 = stringArray.length - 1; n2 >= 0 && stringArray[n2].equals(""); --n2) {
        }
        if (n2 != stringArray.length - 1) {
            String[] stringArray2 = new String[n2 + 1];
            System.arraycopy(stringArray, 0, stringArray2, 0, stringArray2.length);
            stringArray = stringArray2;
        }
        this.runtimeSprays = stringArray;
    }

    @Override
    public gm iQ() {
        return this.wheelKeybind;
    }

    @Override
    public gm iR() {
        return this.spraysKeybind;
    }

    @Override
    public gm R(int n2) {
        switch (n2 %= 6) {
            case 0: {
                return this.spray1Keybind;
            }
            case 1: {
                return this.spray2Keybind;
            }
            case 2: {
                return this.spray3Keybind;
            }
            case 3: {
                return this.spray4Keybind;
            }
            case 4: {
                return this.spray5Keybind;
            }
            case 5: {
                return this.spray6Keybind;
            }
        }
        return null;
    }

    @Override
    public gm S(int n2) {
        if ((n2 %= 6) >= this.runtimeSprays.length) {
            return null;
        }
        gm gm2 = this.sprayKeybindConfigs.get(this.runtimeSprays[n2]);
        if (gm2 == null) {
            gm2 = new gm(null, false, false, false);
            this.sprayKeybindConfigs.put(this.runtimeSprays[n2], gm2);
        }
        return gm2;
    }

    @Override
    public String U(int n2) {
        if (n2 < 0 || n2 >= this.runtimeSprays.length) {
            return "";
        }
        return this.runtimeSprays[n2];
    }

    public void d(int n2, String string) {
        if (n2 < 0) {
            return;
        }
        if (!this.V(string) && !string.isEmpty()) {
            return;
        }
        if (n2 >= this.sprays.length) {
            String[] stringArray = new String[n2 + 1];
            System.arraycopy(this.sprays, 0, stringArray, 0, this.sprays.length);
            for (int i2 = this.sprays.length; i2 < stringArray.length; ++i2) {
                stringArray[i2] = "";
            }
            this.sprays = stringArray;
        }
        this.sprays[n2] = string;
        this.validate();
        db.getInstance().getModProfileManager().aoe();
    }

    private void jG() {
        net.badlion.clientcommon.type.cosmetics.response.a a2 = db.getInstance().eY().bsc();
        if (a2 == null) {
            return;
        }
        for (aCU object : a2.buK()) {
            aFJ aFJ2;
            if (object.brv() != aNH.SPRAY || (aFJ2 = db.getInstance().eY().bsE().bwJ().get(object.bru())) == null || this.sprayKeybindConfigs.get("" + aFJ2.bru()) != null) continue;
            this.sprayKeybindConfigs.put("" + aFJ2.bru(), new gm(null, false, false, false));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, gm> entry : this.sprayKeybindConfigs.entrySet()) {
            arrayList.add(new gn(LC.b("Sprays", new Object[0]), entry.getKey(), entry.getValue(), new eg(this, entry), false));
        }
        db.jI.a(arrayList.toArray(new gn[0]));
    }

    @Override
    public void c(int n2, String string) {
        this.d(n2, string);
    }

    @Override
    public String T(String string) {
        aFJ aFJ2 = this.Z(string);
        return aFJ2 == null ? string : aFJ2.bwj();
    }

    @Override
    public net.badlion.clientcommon.emotes.emotes.a U(String string) {
        try {
            this.icon.oK = new aCU(Integer.parseInt(string), aNH.SPRAY, null);
        }
        catch (Exception exception) {
            this.icon.oK = null;
        }
        return this.icon;
    }

    public aFJ Z(String string) {
        try {
            return db.getInstance().eY().bsE().bwJ().get(Integer.parseInt(string));
        }
        catch (Exception exception) {
            return null;
        }
    }

    public aFJ W(int n2) {
        return this.Z(this.U(n2));
    }

    @Override
    public int iT() {
        return this.runtimeSprays.length;
    }

    @Override
    public boolean V(String string) {
        try {
            return aFL.X(Integer.parseInt(string));
        }
        catch (Exception exception) {
            return false;
        }
    }

    @Override
    public Collection<String> iU() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Integer n2 : db.getInstance().eY().bsE().bwJ().keySet()) {
            arrayList.add(n2.toString());
        }
        return arrayList;
    }

    public boolean isEnabled() {
        return this.enabled.booleanValue();
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    static /* synthetic */ String[] a(ed ed2) {
        return ed2.runtimeSprays;
    }

    private class a
    extends net.badlion.clientcommon.emotes.emotes.a {
        public aCU oK;

        public a(aCU aCU2, int n2, int n3) {
            super(null, n2, n3);
            this.oK = aCU2;
        }

        @Override
        protected boolean jH() {
            return this.oK != null;
        }

        @Override
        public boolean jI() {
            db.iW.adT();
            return db.getInstance().eY().Q(this.oK);
        }
    }
}


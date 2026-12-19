/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.aBN;
import net.badlion.a.aBS;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class gm {
    private Xv.a keyCode = Xv.a.KEY_UNKNOWN;
    private final MutableBoolean ctrlDown = new MutableBoolean(false);
    private final MutableBoolean altDown = new MutableBoolean(false);
    private final MutableBoolean shiftDown = new MutableBoolean(false);
    private aBS createdVersion;
    private String createdName;
    private transient Xv.a defaultKeycode = Xv.a.KEY_UNKNOWN;
    private transient boolean defaultCtrl = false;
    private transient boolean defaultAlt = false;
    private transient boolean defaultShift = false;
    private transient boolean isEditing = false;
    private transient boolean allowExtra = true;
    private transient boolean ignoreOtherCategories = false;

    public gm() {
    }

    public gm(Xv.a a2, boolean bl2, boolean bl3, boolean bl4) {
        this.keyCode = a2;
        this.ctrlDown.setValue(bl2);
        this.altDown.setValue(bl3);
        this.shiftDown.setValue(bl4);
    }

    public void F(boolean bl2) {
        this.allowExtra = bl2;
        if (!this.allowExtra) {
            this.ctrlDown.setValue(false);
            this.altDown.setValue(false);
            this.shiftDown.setValue(false);
        }
    }

    public void b(Xv.a a2) {
        this.keyCode = a2;
        this.validate();
        this.createdVersion = db.getInstance().fr();
        this.createdName = db.minecraft.getKeyName(db.jG.j(this.keyCode));
        db.jI.mb();
    }

    public Xv.a mh() {
        this.validate();
        return this.keyCode;
    }

    public MutableBoolean mi() {
        return this.ctrlDown;
    }

    public MutableBoolean mj() {
        return this.altDown;
    }

    public MutableBoolean mk() {
        return this.shiftDown;
    }

    public boolean isEditing() {
        return this.isEditing;
    }

    public void G(boolean bl2) {
        this.isEditing = bl2;
    }

    public boolean ml() {
        return this.allowExtra;
    }

    public aBS mm() {
        return this.createdVersion;
    }

    public boolean matches() {
        if (db.jG.k(this.mh())) {
            return this.aa(db.jG.j(this.mh()));
        }
        return false;
    }

    public boolean aa(int n2) {
        return this.a(n2, aP.bBE(), aP.bBH(), aP.bBF());
    }

    public boolean a(int n2, boolean bl2, boolean bl3, boolean bl4) {
        this.validate();
        return !(db.jG.j(this.keyCode) != n2 || this.ctrlDown.booleanValue() && !bl2 || this.altDown.booleanValue() && !bl3 || this.shiftDown.booleanValue() && !bl4 || this.isEditing);
    }

    public void reset() {
        this.b(this.defaultKeycode);
        this.ctrlDown.setValue(this.defaultCtrl);
        this.altDown.setValue(this.defaultAlt);
        this.shiftDown.setValue(this.defaultShift);
        this.G(false);
    }

    public void c(Xv.a a2) {
        this.defaultKeycode = a2;
    }

    public void a(Xv.a a2, boolean bl2, boolean bl3, boolean bl4) {
        this.defaultKeycode = a2;
        this.defaultCtrl = bl2;
        this.defaultAlt = bl3;
        this.defaultShift = bl4;
    }

    public boolean mn() {
        this.validate();
        return this.defaultKeycode != this.keyCode || this.defaultCtrl != this.ctrlDown.booleanValue() || this.defaultAlt != this.altDown.booleanValue() || this.defaultShift != this.shiftDown.booleanValue();
    }

    public void H(boolean bl2) {
        this.ignoreOtherCategories = bl2;
    }

    public boolean mo() {
        return this.ignoreOtherCategories;
    }

    public String getName() {
        this.validate();
        String string = "";
        if (this.ml()) {
            if (this.mi().booleanValue()) {
                string = string + "CTRL + ";
            } else if (this.mj().booleanValue()) {
                string = string + "ALT + ";
            } else if (this.mk().booleanValue()) {
                string = string + "SHIFT + ";
            }
        }
        string = this.createdName == null ? string + db.minecraft.getKeyName(db.jG.j(this.keyCode)) : string + this.createdName;
        return string;
    }

    private void validate() {
        if (this.keyCode == null) {
            this.keyCode = Xv.a.KEY_UNKNOWN;
        }
        if (db.jG.l(this.keyCode) || db.jG.m(this.keyCode) || db.jG.n(this.keyCode)) {
            this.ctrlDown.setValue(false);
            this.altDown.setValue(false);
            this.shiftDown.setValue(false);
        }
    }

    public gm mp() {
        gm gm2 = new gm(this.keyCode, this.ctrlDown.booleanValue(), this.altDown.booleanValue(), this.shiftDown.booleanValue());
        gm2.defaultKeycode = this.defaultKeycode;
        gm2.defaultCtrl = this.defaultCtrl;
        gm2.defaultAlt = this.defaultAlt;
        gm2.defaultShift = this.defaultShift;
        gm2.allowExtra = this.allowExtra;
        gm2.ignoreOtherCategories = this.ignoreOtherCategories;
        return gm2;
    }

    public /* synthetic */ Object clone() {
        return this.mp();
    }

    public static enum a {
        HOLD(LC.cW("Hold")),
        TOGGLE(LC.cW("Toggle"));

        private final String niceName;

        private a(String string2) {
            this.niceName = string2;
        }

        public String getNiceName() {
            return this.niceName;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vm;
import net.badlion.a.WY;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHf;
import net.badlion.a.aak;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aW;
import net.badlion.clientcommon.util.ba;

public class aeK
implements aHf {
    @aBP
    private boolean enabled;
    @aBP
    private String itemName;
    @aBP
    private aCN itemGlintColor;
    @aBP
    private String variant;
    @aBP
    private int meta;
    private transient Ve bav;
    private transient String baw = "";
    private transient boolean subMenuOpen = false;
    private transient boolean confirmingDeletion = false;
    private transient boolean bax = false;

    public aeK() {
    }

    public aeK(Vg vg2) {
        this.enabled = true;
        this.itemGlintColor = new aCN(this.getEnchantGlint().getGlintColor().brc());
        this.w(vg2);
    }

    public Ve avR() {
        if (this.bav == null && !this.bax) {
            Vg vg2;
            if (db.getInstance().fr().is1_14AndUp()) {
                if (this.itemName == null) {
                    vg2 = Vm.aLl;
                    this.baw = (Object)((Object)WY.RED) + LC.b("Failed to load item data", new Object[0]);
                } else {
                    vg2 = aW.H(this.itemName.replace(" ", "_"), 0);
                    if (!vg2.isEmpty()) {
                        this.baw = vg2.aaF().replace("_", " ");
                    } else {
                        this.bax = true;
                    }
                }
            } else {
                vg2 = aW.H(this.variant, this.meta);
                this.baw = vg2.aaF().replace("_", " ");
            }
            if (!vg2.isEmpty()) {
                this.bav = vg2.kC();
            } else {
                this.bax = true;
            }
        }
        return this.bav;
    }

    public void w(Vg vg2) {
        this.itemName = vg2.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
        this.bav = vg2.kC();
        this.baw = this.itemName.replace("_", " ");
        if (db.getInstance().fr().is1_14AndUp()) {
            this.variant = ba.getOldName(this.itemName.toUpperCase(Locale.ROOT));
            if (this.variant == null) {
                this.variant = vg2.aaF();
            }
            this.meta = ba.getMetaNumber(this.itemName.toUpperCase(Locale.ROOT));
        } else {
            this.variant = vg2.aaF();
            this.meta = vg2.aaI();
            this.itemName = ba.oldNameToNewName(this.variant, this.meta);
        }
    }

    public String aaF() {
        return this.itemName;
    }

    public aCN avS() {
        return this.itemGlintColor;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.enabled = bl2;
    }

    @Override
    public String apv() {
        return this.baw == null || this.baw.isEmpty() ? this.variant.replace("_", " ") : this.baw;
    }

    @Override
    public String aqI() {
        return this.apv();
    }

    @Override
    public String getName() {
        return this.itemName;
    }

    @Override
    public void setName(String string) {
        this.itemName = string;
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

    private aak getEnchantGlint() {
        return db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint();
    }
}


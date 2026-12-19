/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class t
extends ait {
    private static final Vg bRZ = db.minecraft.UW().b(Vl.DIAMOND_PICKAXE);
    private final transient MutableInt bIW = new MutableInt(-1);
    private transient ais bGf;
    private transient int adj = 0;
    private transient int durability = -1;

    public t() {
        super("PickonimbusDurabilityDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.375f, 150.0f, 30.0f, 1920, 1080));
        bRZ.k("protection", 1);
    }

    @Override
    public boolean isEnabled() {
        if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showPickonimbusDurability.isTrue() && this.bGf.showPickonimbusDurabilityDisplay.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showPickonimbusDurabilityDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Pickonimbus Durability - Show Display", new Object[0]);
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT && this.bGf.showPickonimbusDurabilityDisplay.isTrue()) {
            if (this.adj == 0) {
                this.durability = this.aYm();
            }
            this.adj = (this.adj + 1) % 10;
        } else if (event instanceof fC) {
            boolean bl2 = db.getInstance().fD().isOpen();
            if (this.bGf.showPickonimbusDurabilityDisplay.isTrue()) {
                int n2;
                Object object;
                if (this.bGf.showPickonimbusDurabilityDisplayWhenHeld.isTrue()) {
                    UP uP2 = db.minecraft.UP();
                    if (uP2 == null) {
                        return;
                    }
                    object = uP2.YF().abm();
                    if (this.Z((Vg)object) == -1) {
                        return;
                    }
                }
                int n3 = n2 = bl2 ? this.aYn() : this.durability;
                if (!bl2 && n2 == -1) {
                    return;
                }
                this.aDY();
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                aF.glPushMatrix();
                aF.glScaled(2.0, 2.0, 1.0);
                this.a(bRZ, 0, -1);
                aF.glPopMatrix();
                object = n2 + "/" + this.aYn();
                this.b(20, 0, this.bGf.fancyFont.booleanValue(), new cq(this.bIW, (String)object, this.eU(n2)));
                this.aDZ();
            }
        }
    }

    private aCN eU(int n2) {
        if (n2 < 50) {
            return WY.DARK_RED.getModColor();
        }
        if (n2 < 100) {
            return WY.RED.getModColor();
        }
        if (n2 < 500) {
            return WY.YELLOW.getModColor();
        }
        if (n2 < 1000) {
            return WY.GREEN.getModColor();
        }
        return WY.DARK_GREEN.getModColor();
    }

    private int aYm() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return -1;
        }
        ImmutableList immutableList = uP2.YF() == null ? ImmutableList.of() : uP2.YF().getContents();
        for (Vg vg2 : immutableList) {
            int n2 = this.Z(vg2);
            if (n2 == -1) continue;
            return n2;
        }
        return -1;
    }

    public int Z(@NotNull Vg vg2) {
        if (vg2.isEmpty()) {
            return -1;
        }
        if (!vg2.kC().aah()) {
            return -1;
        }
        String string = asp.ad(vg2);
        if (string == null) {
            return -1;
        }
        Optional<VN> optional = vg2.aaO();
        if ("PICKONIMBUS".equalsIgnoreCase(string)) {
            if (!optional.isPresent()) {
                return -1;
            }
            VN vN2 = optional.get();
            if (vN2.ej("pickonimbus_durability")) {
                return vN2.ek("pickonimbus_durability");
            }
            return this.aYn();
        }
        return -1;
    }

    public boolean aa(@NotNull Vg vg2) {
        if (vg2.isEmpty()) {
            return false;
        }
        if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
        }
        if (this.bGf != null && this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showPickonimbusDurability.isTrue() && this.bGf.showPickonimbusDurabilityBar.isTrue()) {
            String string = asp.ad(vg2);
            if (string == null) {
                return false;
            }
            return string.equals("PICKONIMBUS") && this.Z(vg2) < this.aYn() && this.bGf.showPickonimbusDurabilityBar.isTrue();
        }
        return false;
    }

    public int aYn() {
        return 2000;
    }
}


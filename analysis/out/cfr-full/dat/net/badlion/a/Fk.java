/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Va;
import net.badlion.a.Vk;
import net.badlion.a.Yj;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fk
extends Event {
    private final Yj qQ;
    private final Vk qR;
    private final Vk qS;

    public fk(Yj yj2, Vk vk2, Vk vk3) {
        super(a.INVENTORY_SLOT_CLICK);
        this.qQ = yj2;
        this.qR = vk2;
        this.qS = vk3;
    }

    public Yj kR() {
        return this.qQ;
    }

    public Vk kS() {
        return this.qR;
    }

    public Vk kT() {
        return this.qS;
    }

    public int kU() {
        return this.qR != null ? this.qR.kX() : -1;
    }

    public int kV() {
        return this.qS != null ? this.qS.kX() : -1;
    }

    public String toString() {
        return "InventorySlotClickEvent(clickType=" + (Object)((Object)this.qQ) + ", slot=" + this.qR + ", toSlot=" + this.qS + ")";
    }

    public static int a(Va va2, boolean bl2) {
        if (bl2) {
            return 36;
        }
        return va2.ZV() - 9;
    }
}


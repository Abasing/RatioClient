/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonObject;
import net.badlion.a.Ec;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.hL;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.cc;

public class bf {
    public static final boolean hP = Launch.BADLION_UUID != null && Launch.BADLION_UUID.getLeastSignificantBits() % 2L != 0L;
    private final WJ cGD;
    private int x;
    private int y;
    private int width;
    private int height;
    private final String cGE = LC.b("Start typing to search...", new Object[0]);
    private final String cGF = LC.b("Search...", new Object[0]);
    private String text = "";
    private boolean focused = false;

    public bf(int n2, int n3, int n4, int n5) {
        this.cGD = db.jd.dY("textures/gui/container/creative_inventory/tab_item_search.png");
        this.x = n2;
        this.y = n3;
        this.width = n4;
        this.height = n5;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void render(int n2, int n3) {
        db.iY.f(this.x - 1, this.y - 1, this.x + this.width + 1, this.y + this.height + 1, -16777216);
        Wf wf2 = db.ja;
        boolean bl2 = this.cb(n2, n3);
        if (bl2) {
            db.getInstance().fE().b(gG.a.EDIT_TEXT);
        }
        float f2 = bl2 ? 1.0f : 0.65f;
        db.iW.color(f2, f2, f2, 1.0f);
        db.minecraft.UM().q(this.cGD);
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(this.x + 1, this.y, 0.0).b(0.31640625, 0.015625).endVertex();
        wf2.A(this.x - 1 + this.width, this.y, 0.0).b(0.66015625, 0.015625).endVertex();
        wf2.A(this.x - 1 + this.width, this.y + this.height, 0.0).b(0.66015625, 0.0625).endVertex();
        wf2.A(this.x + 1, this.y + this.height, 0.0).b(0.31640625, 0.0625).endVertex();
        wf2.A(this.x, this.y, 0.0).b(0.3125, 0.015625).endVertex();
        wf2.A(this.x + 1, this.y, 0.0).b(0.3125, 0.015625).endVertex();
        wf2.A(this.x + 1, this.y + this.height, 0.0).b(0.3125, 0.0625).endVertex();
        wf2.A(this.x, this.y + this.height, 0.0).b(0.3125, 0.0625).endVertex();
        wf2.A(this.x + this.width - 1, this.y, 0.0).b(0.66015625, 0.015625).endVertex();
        wf2.A(this.x + this.width, this.y, 0.0).b(0.6640625, 0.015625).endVertex();
        wf2.A(this.x + this.width, this.y + this.height, 0.0).b(0.6640625, 0.0625).endVertex();
        wf2.A(this.x + this.width - 1, this.y + this.height, 0.0).b(0.66015625, 0.0625).endVertex();
        wf2.RH();
        try {
            float f3 = (float)db.minecraft.UH() / (float)db.minecraft.UJ();
            float f4 = (float)db.minecraft.UI() / (float)db.minecraft.UK();
            cc.V((int)((float)this.x * f3), (int)((float)this.y * f4), (int)((float)(this.width - 2) * f3), (int)((float)this.height * f4));
            if (this.text.isEmpty()) {
                db.minecraft.UO().c(this.focused ? this.cGE : this.cGF, this.x + 3, this.y + 6, bl2 ? -120 : -2236963, false);
            } else {
                db.minecraft.UO().c(this.text, this.x + 3, this.y + 6, -1, true);
            }
            if (this.focused) {
                boolean bl3;
                boolean bl4 = bl3 = System.currentTimeMillis() % 400L < 200L;
                if (bl3) {
                    boolean bl5 = this.text.isEmpty();
                    int n4 = bl5 ? -1 : db.minecraft.UO().cq(this.text);
                    db.minecraft.UO().c("_", this.x + n4 + 4, (float)(this.y + 6) + (bl5 ? 0.6f : 0.0f), -1, !bl5);
                }
            }
        }
        finally {
            cc.bCY();
        }
    }

    public void f(char c2, int n2) {
        if (n2 == 14) {
            if (!this.text.isEmpty()) {
                this.text = db.jG.k(Xv.a.KEY_LCONTROL) ? "" : this.text.substring(0, this.text.length() - 1);
                this.qH();
            }
            return;
        }
        if (n2 == 45) {
            this.text = "";
            this.qH();
            return;
        }
        if (this.i(c2)) {
            String string = this.text + c2;
            float f2 = db.minecraft.UO().cq(string);
            if (f2 < (float)(this.width - 10)) {
                this.text = string;
                this.qH();
            }
        }
    }

    public boolean ar(int n2, int n3, int n4) {
        if (n4 == 0) {
            boolean bl2 = this.cb(n2, n3);
            Ec<?> ec2 = this.pa();
            if (ec2 == null) {
                return false;
            }
            if (!this.focused && bl2) {
                int n5 = this.width;
                float f2 = (float)db.minecraft.UH() / (float)db.minecraft.UJ();
                this.width = (int)(ec2.width / f2);
                this.x -= this.width - n5;
                this.focused = true;
                if (ec2.isHidden()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", "escape_menu");
                    db.getInstance().fn().a(No.CLIENT_GLOBAL_SEARCH_OPENED, jsonObject);
                }
                ec2.bj(false);
                ec2.AY();
            }
            return bl2;
        }
        return false;
    }

    private boolean cb(int n2, int n3) {
        return n2 >= this.x && n2 <= this.x + this.width && n3 >= this.y && n3 <= this.y + this.height;
    }

    private boolean i(char c2) {
        return c2 != '\u00a7' && c2 >= ' ' && c2 != '\u007f';
    }

    public boolean isFocused() {
        return this.focused;
    }

    private void qH() {
        Ec<?> ec2 = this.pa();
        if (ec2 != null) {
            ec2.aK(this.text);
        }
    }

    public Ec<?> pa() {
        hL hL2 = db.getInstance().fI().r(hL.class);
        if (hL2 != null) {
            return hL2.pa();
        }
        return null;
    }
}


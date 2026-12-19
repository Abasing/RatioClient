/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.CW;
import net.badlion.a.CX;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.iA;
import net.badlion.a.iB;
import net.badlion.a.iC;
import net.badlion.a.iD;
import net.badlion.a.is;
import net.badlion.a.it;
import net.badlion.a.iu;
import net.badlion.a.iv;
import net.badlion.a.iw;
import net.badlion.a.ix;
import net.badlion.a.iy;
import net.badlion.a.iz;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ir
extends qH {
    private final Map<String, Function<String, zu<?>>> Bj = new HashMap();

    public ir() {
        this.pA();
        JsonObject jsonObject = db.getInstance().fv().bpS();
        String string = jsonObject.has("title") ? jsonObject.get("title").getAsString() : LC.b("Badlion Client Patch Notes", new Object[0]);
        String string2 = jsonObject.get("name").getAsString();
        String string3 = jsonObject.has("link") ? jsonObject.get("link").getAsString() : "https://www.badlion.net/forum/category/2";
        zu[] zuArray = new zu[4];
        zuArray[0] = new Aa().bT("patch-notes-menu-header-container");
        zuArray[1] = new CW(3.0f).bT("patch-notes-menu-badlion-divider");
        zt zt2 = (zt)((zt)new zt().bT("patch-notes-menu-main-container")).d(new zu[]{((zt)new zt().bT("patch-notes-menu-title-container")).d(new zu[]{((zt)new zt().bT("patch-notes-menu-title-left-container")).d(new zu[]{new Ah(string).bT("patch-notes-menu-title-text")}), ((zt)new zt().bT("patch-notes-menu-title-right-container")).d(new zu[]{new Ah(string2).bT("patch-notes-menu-title-date"), ((AC)((AC)new AC(gP.vs).bT("patch-notes-menu-title-link-icon")).f(new is(this, string3))).d(new zu[]{new II(LC.b("View on forum", new Object[0]), new String[0]).a(IJ.a.LEFT)})})}), new CX().bT("patch-notes-menu-title-divider")});
        zuArray[2] = zt2;
        zuArray[3] = ((Ab)new Ab().bT("patch-notes-menu-footer-container")).d(new zu[]{((AO)new AO(LC.b("Full Patch Notes", new Object[0])).bT("patch-notes-menu-footer-button")).f(new iw(this, string3))});
        Ab ab2 = (Ab)((Ab)new Ab().bT("patch-notes-menu-container")).d(zuArray);
        JsonArray jsonArray = jsonObject.get("text").getAsJsonArray();
        for (JsonElement jsonElement : jsonArray) {
            String string4 = jsonElement.getAsString();
            boolean bl2 = false;
            for (Map.Entry<String, Function<String, zu<?>>> entry : this.Bj.entrySet()) {
                if (!string4.startsWith(entry.getKey())) continue;
                string4 = string4.replace(entry.getKey(), "");
                zt2.y((zu)entry.getValue().apply((Object)string4));
                bl2 = true;
                break;
            }
            if (bl2) continue;
            zt2.y((zu<?>)new Ah(string4).bT("patch-notes-menu-line"));
        }
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private void pA() {
        this.Bj.put("[h1]", new ix(this));
        this.Bj.put("[h2]", new iy(this));
        this.Bj.put("[h3]", new iz(this));
        this.Bj.put("[h4]", new iA(this));
        this.Bj.put("[h5]", new iB(this));
        this.Bj.put("[h6]", new iC(this));
        this.Bj.put("[ul]", new iD(this));
        this.Bj.put("[i]", new it(this));
        this.Bj.put("[b]", new iu(this));
        this.Bj.put("[u]", new iv(this));
    }
}


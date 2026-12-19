/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.GS;
import net.badlion.a.Kr;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gM;
import net.badlion.a.gP;
import net.badlion.a.qH;
import net.badlion.a.yM;
import net.badlion.a.zu;

public class yr
extends qH {
    private final Map<String, Function<String, zu<?>>> Bj = new HashMap();

    public yr(yM yM2) {
        this(yM2, null);
    }

    public yr(yM yM2, JsonObject jsonObject) {
        super(false);
        this.pA();
        this.b(yM2);
        if (jsonObject == null) {
            jsonObject = db.getInstance().fv().bpS();
        }
        String string = jsonObject.has("link") ? jsonObject.get("link").getAsString() : "https://www.badlion.net/forum/category/2";
        Ab ab2 = (Ab)((Ab)new Ab().bT("patchnotes-popup-container")).d(new zu[]{((Aa)new Aa().bT("patchnotes-popup-container-header")).BU(), ((Ab)new Ab().bT("patchnotes-popup-container-content")).l(this.e(jsonObject)), ((Ab)new Ab().bT("patchnotes-popup-container-footer")).d(new zu[]{((AO)new AO(LC.b("View More", new Object[0])).bT("patchnotes-popup-container-footer-button")).f(() -> db.minecraft.dI(string))})});
        Ab ab3 = (Ab)((Ab)new Ab().y(ab2)).a(new Kr(true, 1.0f), new Kr(false, 1.0f));
        this.p(ab3);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        db.getInstance().fu().D(jsonObject.get("name").getAsString());
    }

    private List<zu<?>> e(JsonObject jsonObject) {
        String string;
        ArrayList arrayList = new ArrayList();
        Ae ae2 = new Ae(gP.uQ);
        if (jsonObject.has("banner")) {
            string = jsonObject.get("banner").getAsString();
            ae2 = new Ae("patchnotes-popup-banner").d(void_ -> {
                try {
                    db.jl.d("patchnotes-popup-banner", string, true);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            });
        }
        arrayList.add((zu<?>)((gM)((Ae)ae2.bx(true)).a(Ae.a.VERTICAL)).p(1020.0f, 224.0f));
        if (jsonObject.has("text")) {
            string = jsonObject.get("text").getAsJsonArray();
            Iterator iterator = string.iterator();
            while (iterator.hasNext()) {
                JsonElement jsonElement = (JsonElement)iterator.next();
                String string2 = jsonElement.getAsString();
                boolean bl2 = false;
                for (Map.Entry<String, Function<String, zu<?>>> entry : this.Bj.entrySet()) {
                    if (!string2.startsWith(entry.getKey())) continue;
                    string2 = string2.replace(entry.getKey(), "");
                    arrayList.add((zu<?>)entry.getValue().apply((Object)string2));
                    bl2 = true;
                    break;
                }
                if (bl2) continue;
                arrayList.add((zu<?>)new Ah(string2).bT("patch-notes-menu-line"));
            }
        }
        return arrayList;
    }

    private void pA() {
        this.Bj.put("[h1]", string -> (Ah)new Ah((String)string).bT("patch-notes-menu-h1"));
        this.Bj.put("[h2]", string -> (Ah)new Ah((String)string).bT("patch-notes-menu-h2"));
        this.Bj.put("[h3]", string -> (Ah)new Ah((String)string).bT("patch-notes-menu-h3"));
        this.Bj.put("[h4]", string -> (Ah)new Ah((String)string).bT("patch-notes-menu-h4"));
        this.Bj.put("[h5]", string -> (Ah)new Ah((String)string).bT("patch-notes-menu-h5"));
        this.Bj.put("[h6]", string -> (Ah)new Ah((String)string).bT("patch-notes-menu-h6"));
        this.Bj.put("[ul]", GS::new);
        this.Bj.put("[i]", string -> (Ah)new Ah("\u00a7o" + string).bT("patch-notes-menu-i"));
        this.Bj.put("[b]", string -> (Ah)new Ah("\u00a7l" + string).bT("patch-notes-menu-b"));
        this.Bj.put("[u]", string -> (Ah)new Ah("\u00a7n" + string).bT("patch-notes-menu-u"));
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.Ax;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.qN;
import net.badlion.a.qO;
import net.badlion.a.qP;
import net.badlion.a.qQ;
import net.badlion.a.qR;
import net.badlion.a.zu;

public class qM
extends qH {
    public static boolean LF = false;
    private static final Set<a> LG = EnumSet.allOf(a.class);
    private final Set<a> LH = EnumSet.noneOf(a.class);
    private final Ax<?> LI;

    public qM() {
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("product-popup-header")).d(new zu[]{new Ah(LC.b("We want to hear from you!", new Object[0])).bT("product-popup-header-text"), new AB("product").f(new qN(this))});
        zuArray[1] = ((Ab)new Ab().bT("product-popup-content")).l(this.getContent());
        zu[] zuArray2 = new zu[2];
        this.LI = (Ax)new Ax("product-submit", LC.b("Submit", new Object[0])).f(new qO(this));
        zuArray2[0] = this.LI;
        zuArray2[1] = new AO("product-skip", LC.b("Skip", new Object[0])).f(new qP(this));
        zuArray[2] = ((Ab)new Ab().bT("product-popup-footer")).d(zuArray2);
        Object t2 = ((Ab)new Ab().bT("product-popup-main")).d(zuArray);
        this.LI.Ce().e(new qQ(this));
        this.ar(false);
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private List<zu<?>> getContent() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((zu<?>)new Ah(LC.b("What was your main reason to download Badlion Client?", new Object[0])).bT("product-popup-content-text"));
        ArrayList<a> arrayList2 = new ArrayList<a>(LG);
        Collections.shuffle(arrayList2);
        for (a a2 : arrayList2) {
            arrayList.add((zu<?>)((Ab)new Ab().bT("product-popup-content-entry")).d(new zu[]{new Ah(LC.b(a2.getMessage(), new Object[0])).bT("product-popup-content-entry-text"), new Ar(new qR(this, a2), false).bT("product-popup-content-entry-checkbox")}));
        }
        return arrayList;
    }

    private void as(boolean bl2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mc_version", db.minecraft.getVersionName());
        for (a a2 : a.values()) {
            jsonObject.addProperty(a2.name().toLowerCase(Locale.ROOT), Boolean.valueOf(bl2 && this.LH.contains((Object)a2)));
        }
        db.getInstance().fn().a(No.CLIENT_FIRST_TIME_POPUP, jsonObject);
    }

    static /* synthetic */ void a(qM qM2, boolean bl2) {
        qM2.as(bl2);
    }

    static /* synthetic */ Set a(qM qM2) {
        return qM2.LH;
    }

    static /* synthetic */ Ax b(qM qM2) {
        return qM2.LI;
    }

    public static enum a {
        FPS_IMPROVEMENTS(LC.cW("FPS Improvements")),
        GENERAL_MODS(LC.cW("General Mods")),
        SKYBLOCK_MODS(LC.cW("Skyblock Mods")),
        PVP(LC.cW("PvP")),
        ALL_IN_ONE(LC.cW("All In One Client"));

        private final String message;

        private a(String string2) {
            this.message = string2;
        }

        public String getMessage() {
            return LC.translate(this.message, new Object[0]);
        }
    }
}


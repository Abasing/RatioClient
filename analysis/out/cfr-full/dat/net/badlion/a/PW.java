/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Aq;
import net.badlion.a.Ar;
import net.badlion.a.Au;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.a.pX;
import net.badlion.a.yM;
import net.badlion.a.zW;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.manager.survey.a;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class pW
extends yM {
    private static final aCN KR = new aCN(-65536);
    private static final aCN KS = new aCN(-16725194);
    private static final aCN DEFAULT_COLOR = new aCN(-2130706433);
    private final int selectionCount;
    private final a.a selectionType;
    private final Map<String, MutableBoolean> KT;
    private final Ah<?> CG;
    private final zW KU;

    public pW(a a2) {
        this.selectionCount = a2.selectionCount;
        this.selectionType = a2.selectionType;
        this.KT = a2.selectionOptions.stream().collect(Collectors.toMap(string -> string, string -> new MutableBoolean(false)));
        this.CG = new Ah(this.vE());
        zu[] zuArray = new zu[6];
        zuArray[0] = new Ah(LC.translate(a2.title, new Object[0])).bT("poll-title");
        this.KU = (zW)((zW)((zW)new zW(5).nX()).K(1.0f)).N(30.0f);
        zuArray[1] = this.KU;
        zuArray[2] = new Ah(LC.translate(a2.description, new Object[0])).bT("poll-description");
        zuArray[3] = this.CG.e(() -> {
            long l2 = this.getCount();
            if ((long)a2.selectionCount == l2) {
                return KS;
            }
            if (l2 > (long)a2.selectionCount) {
                return KR;
            }
            return DEFAULT_COLOR;
        }).bT("poll-selection-text");
        zuArray[4] = ((zt)((zt)((zt)new zt().bT("poll-options-container")).K(1.0f)).N(120.0f)).l(this.k(a2.selectionOptions));
        zuArray[5] = ((zt)new zt().bT("poll-confirm-button")).d(new zu[]{((AO)((AO)new AO(LC.b("Close", new Object[0])).p(100.0f, 30.0f)).od()).f(this::close), ((AO)((AO)((AO)new AO(LC.b("Confirm", new Object[0])).bT("popup-confirm")).p(100.0f, 30.0f)).od()).f(() -> {
            long l2 = this.getCount();
            if ((long)a2.selectionCount != l2 || this.KU.BT() < 1) {
                db.getInstance().fJ().a(new aHI().lM(LC.b("Feedback", new Object[0])).lN(LC.b("Please make sure to select the required amount and give a star rating", new Object[0])).a(aHH.a.INFO).byS());
                return;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("poll_id", a2.id);
            jsonObject.addProperty("poll_rating", (Number)this.KU.BT());
            jsonObject.add("poll_selection", (JsonElement)db.iR.toJsonTree(this.KT.values().stream().filter(MutableBoolean::isTrue).collect(Collectors.toList())).getAsJsonArray());
            db.getInstance().fn().a(No.CLIENT_POLL, jsonObject);
            this.close();
            db.getInstance().fI().f(new pX(LC.b("Thank you for giving feedback!", new Object[0])));
        })});
        Ab ab2 = (Ab)((Ab)new Ab().bT("poll-menu-container")).d(zuArray);
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private List<zt> k(List<String> list) {
        ArrayList<zt> arrayList = new ArrayList<zt>();
        for (String string : list) {
            arrayList.add((zt)((zt)new zt().bT("feedback-options")).d(new zu[]{(zu)((Aq)((Aq)(this.selectionType == a.a.RADIO ? (Aq)new Au(this.KT.get(string), mutableBoolean -> this.CG.ca(this.vE())).bT("poll-toggle") : new Ar(this.KT.get(string)).e(bl2 -> this.CG.ca(this.vE()))).oc()).R(16.0f)).p(18.0f, 18.0f), new Ah(LC.translate(string, new Object[0])).bT("feedback-option-text")}));
        }
        return arrayList;
    }

    private String vE() {
        return LC.b("{0}/{1} Selected", this.getCount(), this.selectionCount);
    }

    private long getCount() {
        return this.KT.values().stream().filter(MutableBoolean::booleanValue).count();
    }
}


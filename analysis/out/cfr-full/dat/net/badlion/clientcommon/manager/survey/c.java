/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.manager.survey;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.PC;
import net.badlion.a.PD;
import net.badlion.a.aJa;
import net.badlion.a.aJb;
import net.badlion.a.aJd;
import net.badlion.a.db;
import net.badlion.a.pW;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.clientcommon.manager.survey.Tutorial;
import net.badlion.clientcommon.manager.survey.a;
import net.badlion.clientcommon.manager.survey.b;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class c {
    private static final Logger LOGGER = LogManager.getLogger(c.class);
    private final List<b> surveys = new ArrayList<b>();
    private final List<a> polls = new ArrayList<a>();
    private final List<Tutorial> tutorials = new ArrayList<Tutorial>();

    public c() {
        MG.b("survey", this::SO);
    }

    public void SK() {
        PC pC2 = new PC();
        JsonObject jsonObject = db.iR.toJsonTree((Object)pC2).getAsJsonObject();
        aJd aJd2 = new aJd("SURVEY_REQUEST", jsonObject);
        JsonObject jsonObject2 = db.iR.toJsonTree((Object)aJd2).getAsJsonObject();
        aJb aJb2 = new aJb(db.minecraft.lT().getPlayerUUID(), "survey-service", jsonObject2);
        String string = db.iR.toJson((Object)aJb2);
        db.getInstance().getWrapper().sendStreamsMessage(string);
        LOGGER.info("Sending survey message: {}", (Object)string);
    }

    public void a(aJa aJa2) {
        Object object;
        aJd aJd2 = (aJd)db.iR.fromJson((JsonElement)aJa2.bqI(), aJd.class);
        if (aJd2.getType().equals("SURVEY_MESSAGE")) {
            object = (PD)db.iR.fromJson((JsonElement)aJd2.bqI(), PD.class);
            ((PD)object).surveys.forEach(this::a);
            this.polls.addAll(((PD)object).polls);
            List<Tutorial> list = ((PD)object).tutorials;
            list.forEach(tutorial -> tutorial.steps.forEach(step -> {
                step.resource_type = step.resourceType.ordinal();
            }));
        }
        this.SO();
        object = db.iR.toJson((JsonElement)aJd2.bqI());
        LOGGER.info("Receiving survey message: {}", object);
    }

    public void a(b b2) {
        this.surveys.add(b2);
    }

    public List<b> SL() {
        return this.surveys.stream().filter(b2 -> b2.featureFlag == null || MG.dh(b2.featureFlag)).collect(Collectors.toList());
    }

    public List<a> SM() {
        return this.polls.stream().filter(a2 -> a2.featureFlagId == null || MG.dh(a2.featureFlagId)).collect(Collectors.toList());
    }

    public List<Tutorial> SN() {
        return this.tutorials.stream().filter(tutorial -> tutorial.featureFlagId == null || MG.dh(tutorial.featureFlagId)).collect(Collectors.toList());
    }

    public void SO() {
        db.minecraft.q(this::SP);
    }

    private void SP() {
        yQ yQ2 = db.getInstance().fI();
        if (!yQ2.p(yQ.Aj())) {
            return;
        }
        c c2 = db.getInstance().fm();
        List<b> list = c2.SL();
        Set<String> set = db.getInstance().fu().ip();
        list.stream().filter(b2 -> set.add(b2.id)).map(c2::b).forEach(yM2 -> yQ2.a((yM)yM2, true));
        LOGGER.info("Tried to open surveys: {}", list);
        Set<String> set2 = db.getInstance().fu().iq();
        List<a> list2 = this.SM();
        list2.stream().filter(a2 -> set2.add(a2.id)).map(pW::new).forEach(pW2 -> yQ2.a((yM)pW2, true));
    }

    private yM b(b b2) {
        return new qk(LC.b(b2.title, new Object[0]), LC.b(b2.description, new Object[0]), LC.b("Enter", new Object[0]), LC.b("No Thanks", new Object[0]), bl2 -> {
            if (bl2.booleanValue()) {
                db.minecraft.dI(b2.link);
            }
        }).ar(false);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import net.badlion.a.AO;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.Hc;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.YK;
import net.badlion.a.aBV;
import net.badlion.a.aBu;
import net.badlion.a.db;
import net.badlion.a.rD;
import net.badlion.a.rr;
import net.badlion.a.rs;
import net.badlion.a.rt;
import net.badlion.a.ru;
import net.badlion.a.rv;
import net.badlion.a.rw;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class rq
extends rD {
    private static final Logger LOGGER = LogManager.getLogger(rq.class);
    @aBV
    public static final String Mf = LC.b("Edit Profile", new Object[0]);
    private static final ExecutorService Mg = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Badlion-Icon-Browse-Thread-%d").build());
    private final Hc<?> Mh;
    private final YB Mi;
    private Ae<?> Mj;
    private EI<?> Mk;
    private EI<?> Ml;
    private final List<String> tags = new ArrayList<String>();

    public rq(Hc<?> hc2, YB yB2) {
        this.Mh = hc2;
        this.Mi = yB2;
        this.tags.addAll(this.Mi.anF());
        this.bp(Mf);
    }

    @Override
    public Collection<zu<?>> vR() {
        zu[] zuArray = new zu[5];
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Profile Name", new Object[0])).bT("profile-edit-modal-text");
        this.Mk = (EI)new EI("", this.Mi.getName()).bT("profile-edit-modal-input");
        zuArray2[1] = this.Mk;
        zuArray[0] = ((zt)new zt().bT("profile-edit-modal-line")).d(zuArray2);
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Profile Icon", new Object[0])).bT("profile-edit-modal-text");
        zu[] zuArray4 = new zu[2];
        this.Mj = (Ae)new Ae(this.Mi.kr()).bT("profile-edit-modal-icon");
        zuArray4[0] = this.Mj;
        zuArray4[1] = ((AO)new AO(LC.b("Select File", new Object[0])).f(new rr(this))).bT("profile-edit-modal-button");
        zuArray3[1] = ((zt)new zt().bT("profile-edit-modal-icon-container")).d(zuArray4);
        zuArray[1] = ((zt)new zt().bT("profile-edit-modal-icon-line")).d(zuArray3);
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = new Ah(LC.b("Profile Description", new Object[0])).bT("profile-edit-modal-text");
        this.Ml = (EI)new EI("", this.Mi.getDescription()).bT("profile-edit-modal-input");
        zuArray5[1] = this.Ml;
        zuArray[2] = ((zt)new zt().bT("profile-edit-modal-line")).d(zuArray5);
        zuArray[3] = ((zt)new zt().bT("profile-edit-modal-tag-button-container")).l(this.vS());
        zuArray[4] = ((zt)new zt().bT("profile-edit-modal-bottom-button-container")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).f(new rs(this))).bT("profile-edit-modal-bottom-button"), ((AO)((AO)new AO(LC.b("Update", new Object[0])).f(new rt(this))).bT("profile-edit-modal-bottom-button")).bT("profile-edit-modal-update-button")});
        return Arrays.asList(zuArray);
    }

    private Collection<zu<?>> vS() {
        ArrayList arrayList = new ArrayList();
        for (YK yK2 : YK.values()) {
            if (yK2 == YK.ALL) continue;
            arrayList.add((zu<?>)((IH)new IH(yK2.getTagName()).s(new rv(this, yK2)).f(new ru(this, yK2))).bT("profile-edit-modal-tag-button"));
        }
        return arrayList;
    }

    private void vT() {
        Mg.execute(new rw(this));
    }

    private void vU() {
        if (!this.Mk.Eg().DU().isEmpty()) {
            if (this.Mi.getName().equals(this.Mk.Eg().DU())) {
                db.getInstance().getModProfileManager().c(this.Mi, null);
            } else {
                db.getInstance().getModProfileManager().b(this.Mi, this.Mk.Eg().DU());
            }
        }
        this.Mi.setDescription(this.Ml.Eg().DU());
        this.Mi.I(this.tags);
    }

    static /* synthetic */ void a(rq rq2) {
        rq2.vT();
    }

    static /* synthetic */ void b(rq rq2) {
        rq2.vU();
    }

    static /* synthetic */ List c(rq rq2) {
        return rq2.tags;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ YB d(rq rq2) {
        return rq2.Mi;
    }

    static /* synthetic */ Ae e(rq rq2) {
        return rq2.Mj;
    }

    static /* synthetic */ Hc f(rq rq2) {
        return rq2.Mh;
    }
}


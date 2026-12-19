/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.GV;
import net.badlion.a.GW;
import net.badlion.a.GX;
import net.badlion.a.GY;
import net.badlion.a.GZ;
import net.badlion.a.Hb;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.Yl;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qW;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GU
extends Ab<GU> {
    private static final Logger LOGGER = LogManager.getLogger(GU.class);
    private static final ExecutorService aiC = Executors.newSingleThreadExecutor(new GV());
    private static final DateFormat aiD = new SimpleDateFormat("MM/dd/yyyy");
    private final yM Hv;
    private final YB Mi;
    private final Ae<?> aiE;
    private final String abq;
    private boolean aiF = false;
    private boolean aiG = false;
    private final Ah<?> Dh;
    private boolean aiH = false;
    private Future<BufferedImage> aiI;

    public GU(yM yM2, YB yB2, boolean bl2) {
        this.Mi = yB2;
        this.abq = "mod-profile-" + this.Mi.randomUUID();
        this.Hv = yM2;
        if (yB2.kr() == null) {
            yB2.fb(gP.wE.nz());
        }
        zu[] zuArray = new zu[4];
        this.aiE = (Ae)new Ae(yB2.kr()).bT("profile-search-modal-profile-icon");
        zuArray[0] = this.aiE;
        zuArray[1] = ((zt)new zt().bT("profile-search-modal-profile-line")).d(new zu[]{((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Name: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(yB2.getName()).bT("profile-search-modal-profile-small-text")}), ((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Author: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(this.cy(yB2.amY())).bT("profile-search-modal-profile-small-text")}), ((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Badlion Version:", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(" " + this.cy(yB2.anL())).bT("profile-search-modal-profile-small-text")})});
        zuArray[2] = ((zt)new zt().bT("profile-search-modal-profile-line")).d(new zu[]{((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Description: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(this.cy(yB2.getDescription())).bT("profile-search-modal-profile-text")}), ((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Client Version:", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(" " + (yB2.anK() == null ? "N/A" : yB2.anK().toFormattedString())).bT("profile-search-modal-profile-text")}), ((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Upload Date:", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(" " + (yB2.anS() == null ? "N/A" : aiD.format(new Date(yB2.anS())))).bT("profile-search-modal-profile-text")})});
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = ((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Tags: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(this.cy(yB2.anG())).bT("profile-search-modal-profile-small-text")});
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Downloads: ", new Object[0])).bT("profile-search-modal-profile-text-info");
        this.Dh = (Ah)new Ah(String.valueOf(yB2.anN())).bT("profile-search-modal-profile-small-text");
        zuArray3[1] = this.Dh;
        zuArray2[1] = ((zt)new zt().bT("profile-search-modal-profile-subline")).d(zuArray3);
        zuArray2[2] = ((zt)new zt().bT("profile-search-modal-profile-subline")).d(new zu[]{new Ah(LC.b("Gui Scale:", new Object[0])).bT("profile-search-modal-profile-text-info"), new Ah(" " + this.cy(yB2.anT())).bT("profile-search-modal-profile-small-text")});
        zuArray[3] = ((zt)new zt().bT("profile-search-modal-profile-line")).d(zuArray2);
        ((GU)this.bT("profile-search-modal-profile")).d(zuArray);
        if (!bl2) {
            this.y((zu<?>)((zt)new zt().bT("profile-search-modal-profile-button-line")).d(new zu[]{((AO)new AO(LC.b("Download", new Object[0])).f(new GW(this))).bT("profile-search-modal-profile-button")}));
        } else {
            this.y((zu<?>)((zt)new zt().bT("profile-search-modal-profile-button-line")).d(new zu[]{((AO)new AO(LC.b("Update", new Object[0])).f(new GX(this))).bT("profile-search-modal-profile-button"), ((AO)new AO(LC.b("Delete", new Object[0])).f(new GY(this))).bT("profile-search-modal-profile-button")}));
        }
        String string = yB2.anR();
        if (string != null && !string.isEmpty() && !"test".equals(string)) {
            this.aiE.d(new GZ(this, string));
        }
    }

    @Override
    public void nQ() {
        super.nQ();
        if (!this.aiH && db.getInstance().getModProfileManager().wa().stream().noneMatch(yB2 -> yB2.randomUUID().equals(this.Mi.randomUUID()))) {
            db.jl.mg(this.abq);
        }
    }

    private void update() {
        db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile Upload", new Object[0])).lN(LC.b("Updating mod profile...", new Object[0])).a(aHH.a.INFO).byS());
        db.getInstance().fU().q(this.Mi);
    }

    private void delete() {
        qk qk2 = new qk(LC.b("Delete Mod Profile", new Object[0]), LC.b("Are you sure you want to delete {0}", this.Mi.getName()), LC.b("Delete", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.DELETE, new Hb(this));
        db.getInstance().fI().a((yM)qk2, true);
    }

    private void Fo() {
        if (this.aiG) {
            return;
        }
        db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile", new Object[0])).lN(LC.b("Downloading mod profile...", new Object[0])).a(aHH.a.INFO).byS());
        this.aiG = true;
        db.getInstance().fU().a(this.Mi, this::g);
    }

    private void g(Yl yl2) {
        if (yl2 == null) {
            this.aiG = false;
            db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles", new Object[0])).lN(LC.b("Failed to download mod profile", new Object[0])).a(aHH.a.ERROR).byS());
            return;
        }
        db.minecraft.q(() -> this.h(yl2));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void h(Yl yl2) {
        try {
            YB yB2 = yl2.getModProfileInfo();
            yB2.fb(this.Mi.kr());
            yB2.fa(this.Mi.anR());
            this.aiH = true;
            db.getInstance().getWrapper().getModProfileManager().a(yB2, yl2);
            this.Mi.anO();
            this.Dh.ca(String.valueOf(this.Mi.anN()));
            yQ yQ2 = db.getInstance().fI();
            yM yM2 = yQ2.r(qW.rb());
            if (yM2 != null) {
                yM2 = yQ2.j(qW.rb());
                yQ2.a(yM2, this.Hv);
            }
            db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile", new Object[0])).lN(LC.b("Downloaded mod profile", new Object[0])).a(aHH.a.SUCCESS).byS());
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles", new Object[0])).lN(LC.b("Failed to download mod profile", new Object[0])).a(aHH.a.ERROR).byS());
        }
        finally {
            this.aiG = false;
            db.getInstance().fU().M(this.Mi.anH());
        }
    }

    private String cy(String string) {
        if (string == null) {
            return "N/A";
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if (string2.isEmpty() || "unknown".equals(string2)) {
            return "N/A";
        }
        return string;
    }

    static /* synthetic */ void a(GU gU2) {
        gU2.Fo();
    }

    static /* synthetic */ void b(GU gU2) {
        gU2.update();
    }

    static /* synthetic */ void c(GU gU2) {
        gU2.delete();
    }

    static /* synthetic */ String d(GU gU2) {
        return gU2.abq;
    }

    static /* synthetic */ YB e(GU gU2) {
        return gU2.Mi;
    }

    static /* synthetic */ Ae f(GU gU2) {
        return gU2.aiE;
    }

    static /* synthetic */ Future a(GU gU2, Future future) {
        gU2.aiI = future;
        return gU2.aiI;
    }

    static /* synthetic */ boolean g(GU gU2) {
        return gU2.aiF;
    }

    static /* synthetic */ boolean a(GU gU2, boolean bl2) {
        gU2.aiF = bl2;
        return gU2.aiF;
    }

    static /* synthetic */ Logger Fp() {
        return LOGGER;
    }

    static /* synthetic */ ExecutorService Fq() {
        return aiC;
    }
}


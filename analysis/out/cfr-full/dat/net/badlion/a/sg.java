/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.He;
import net.badlion.a.Hj;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.WJ;
import net.badlion.a.agV;
import net.badlion.a.agW;
import net.badlion.a.aio;
import net.badlion.a.db;
import net.badlion.a.qk;
import net.badlion.a.qp;
import net.badlion.a.sh;
import net.badlion.a.si;
import net.badlion.a.sj;
import net.badlion.a.sk;
import net.badlion.a.sl;
import net.badlion.a.sm;
import net.badlion.a.sp;
import net.badlion.a.sq;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class sg
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(sg.class);
    private static final DateFormat Hf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private static final String MM = LC.b("Loading ...", new Object[0]);
    private static final aio MN = new aio();
    private final File MO = new File(db.minecraft.UE(), "replay_recordings/");
    private final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Menu Thread").build());
    private final List<a> MP = new CopyOnWriteArrayList<a>();
    private a MQ;
    private boolean MR = false;
    private final zu<?> MS;

    public sg() {
        this.g(yQ.Aj());
        this.aN(true);
        this.aM(true);
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ac(LC.b("Replay Viewer", new Object[0])).BV();
        zu[] zuArray2 = new zu[2];
        this.MS = ((Ab)new Ab().bT("replay-loading-menu-center-container")).l(this.aw(true));
        zuArray2[0] = this.MS;
        zuArray2[1] = ((Ab)new Ab().bT("replay-loading-menu-bottom-container")).d(new zu[]{((AO)new AO(LC.b("Load", new Object[0])).bT("replay-loading-menu-button")).f(new sh(this)), ((AO)new AO(LC.b("Rename", new Object[0])).bT("replay-loading-menu-button")).f(new si(this)), ((AO)new AO(LC.b("Delete", new Object[0])).bT("replay-loading-menu-button")).f(new sj(this))});
        zuArray[1] = ((zt)new zt().bT("replay-loading-menu-main-container")).d(zuArray2);
        Ab ab2 = (Ab)((Ab)new Ab().bT("full-screen-menu-container")).d(zuArray);
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
        He.aiN = 200.0f;
    }

    public void wi() {
        a a2 = this.MQ;
        if (a2 != null && !a2.Nf) {
            aio aio2 = a2.Na;
            if (aio2 != null) {
                LOGGER.info("Loading replay on server {} {}", (Object)aio2.getServerName(), (Object)aio2.aCn());
            }
            agV.aAC().clear();
            db.getInstance().fI().zW();
            db.getInstance().fC().q(a2.file);
            this.close();
        } else {
            db.getInstance().fI().a((yM)new qk(LC.b("Incompatible Replay", new Object[0]), LC.b("This replay file's version is not compatible with the current version of Minecraft and/or the mod.{0}", "\n" + (a2 != null ? a2.Ng : LC.b("(unknown reason)", new Object[0]))), LC.b("Understood", new Object[0]), null, null), true);
        }
    }

    private void wj() {
        a a2 = this.MQ;
        if (a2 != null) {
            db.getInstance().fI().a((yM)new qp(a2.name, LC.b("Renaming Replay", new Object[0]), LC.b("New Replay Name", new Object[0]), LC.b("Cancel", new Object[0]), LC.b("Rename", new Object[0]), null, new sk(this)), true);
        }
    }

    private void wk() {
        db.getInstance().fI().a((yM)new qk(LC.b("Delete Replay", new Object[0]), LC.b("Are you sure you want to delete the replay?", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), new sl(this)), true);
    }

    private void wl() {
        this.MP.clear();
        this.executor.execute(new sm(this));
    }

    private void av(boolean bl2) {
        this.MS.rE();
        this.MS.getChildren().clear();
        this.MS.l(this.aw(bl2));
        this.MS.k(this);
        this.MS.Bl();
    }

    private Collection<Hj<?>> aw(boolean bl2) {
        ArrayList arrayList = new ArrayList();
        if (bl2) {
            this.wl();
        }
        Collections.sort(this.MP);
        for (a a2 : this.MP) {
            Hj hj2 = (Hj)new Hj(a2).f(new sp(this, a2));
            hj2.j(new sq(this, hj2));
            arrayList.add(hj2);
        }
        return arrayList;
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Replay").Qr());
    }

    static /* synthetic */ a a(sg sg2) {
        return sg2.MQ;
    }

    static /* synthetic */ void b(sg sg2) {
        sg2.wj();
    }

    static /* synthetic */ void c(sg sg2) {
        sg2.wk();
    }

    static /* synthetic */ void a(sg sg2, boolean bl2) {
        sg2.av(bl2);
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ List d(sg sg2) {
        return sg2.MP;
    }

    static /* synthetic */ File e(sg sg2) {
        return sg2.MO;
    }

    static /* synthetic */ DateFormat wm() {
        return Hf;
    }

    static /* synthetic */ boolean b(sg sg2, boolean bl2) {
        sg2.MR = bl2;
        return sg2.MR;
    }

    static /* synthetic */ a a(sg sg2, a a2) {
        sg2.MQ = a2;
        return sg2.MQ;
    }

    static {
        MN.ec(MM);
    }

    public static class a
    implements Comparable<a> {
        public File file;
        public final agW MX;
        public String name;
        public BufferedImage MY;
        public WJ MZ;
        public final aio Na;
        public String Nb;
        public String Nc;
        public boolean Nd;
        public boolean Ne;
        public boolean Nf;
        public String Ng;

        public a(File file, agW agW2, String string) {
            this.file = file;
            this.MX = agW2;
            this.name = string;
            this.MY = null;
            this.MZ = null;
            if (this.MX == null) {
                this.Na = MN;
                this.Ne = true;
            } else {
                this.Na = agW2.aAE().aAJ();
                if (this.Na == null) {
                    this.Ne = true;
                }
            }
            this.Nb = MM;
            this.Nc = "";
            this.Nd = true;
        }

        public int a(@NotNull a a2) {
            if (this.Na == null && a2.Na == null) {
                return 0;
            }
            if (this.Na == null) {
                return -1;
            }
            if (a2.Na == null) {
                return -1;
            }
            return Long.compare(a2.Na.getDate(), this.Na.getDate());
        }

        @Override
        public /* synthetic */ int compareTo(@NotNull Object object) {
            return this.a((a)object);
        }
    }
}


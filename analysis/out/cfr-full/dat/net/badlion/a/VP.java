/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.HP;
import net.badlion.a.HQ;
import net.badlion.a.LC;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBV;
import net.badlion.a.aBu;
import net.badlion.a.db;
import net.badlion.a.vQ;
import net.badlion.a.vR;
import net.badlion.a.vS;
import net.badlion.a.vT;
import net.badlion.a.vU;
import net.badlion.a.vV;
import net.badlion.a.vW;
import net.badlion.a.vX;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class vP
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(vP.class);
    @aBV
    public static final String Qu = LC.b("Load Schematic", new Object[0]);
    @aBV
    public static final String Qv = LC.b("Select the schematic to load", new Object[0]);
    private static final FileFilter Qw = new vQ();
    private static final FileFilter Qx = new vR();
    private static final File Qf = new File(db.minecraft.UE() + "/schematics");
    private final File MO = Qf;
    private final AtomicReference<List<a>> Qy = new AtomicReference(new LinkedList());
    private final Executor Qz = aBu.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Schematica Thread %d").build());
    public a QA;

    public vP() {
        this.aM(true);
        HQ hQ2 = (HQ)new HQ(Qu, Qv).d(new zu[]{((zt)new zt().bT("schematica-menu-load-anchor")).l(this.xq()), ((Ab)new Ab().bT("schematica-menu-load-footer-container")).d(new zu[]{((AO)new AO(LC.b("Open Scheme Folder", new Object[0])).bT("schematica-menu-load-footer-button")).f(new vS(this)), ((AO)((AO)new AO(LC.b("Load Schematic", new Object[0])).bT("schematica-menu-load-footer-button")).bT("schematica-menu-load-footer-load-button")).f(new vT(this))})});
        this.p(hQ2);
        this.zy().v(hQ2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private List<zu<?>> xq() {
        this.xr();
        ArrayList arrayList = new ArrayList();
        for (a a2 : this.Qy.get()) {
            if (this.QA == null) {
                this.QA = a2;
            }
            arrayList.add(new HP(this, a2).s(new vU(this, a2)));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new HP(this));
        }
        return arrayList;
    }

    /*
     * WARNING - void declaration
     */
    private void xr() {
        String string;
        int n2;
        File[] fileArray;
        Object object2;
        LinkedList<Object> linkedList = new LinkedList<Object>();
        if (!this.MO.getAbsolutePath().equals(Qf.getAbsolutePath())) {
            object2 = new a(this.MO.getParentFile(), "..", true, null);
            ((a)object2).Nd = false;
            ((a)object2).itemStack = db.minecraft.UW().b(Vl.LAVA_BUCKET);
            linkedList.add(object2);
        }
        if ((object2 = this.MO.listFiles(Qw)) != null) {
            Arrays.sort(object2, new vV(this));
            fileArray = object2;
            int n22 = fileArray.length;
            for (n2 = 0; n2 < n22; ++n2) {
                File file = fileArray[n2];
                if (file == null) continue;
                string = file.getName();
                File[] fileArray2 = file.listFiles();
                Vl vl2 = fileArray2 == null || fileArray2.length == 0 ? Vl.BUCKET : Vl.WATER_BUCKET;
                a a2 = new a(file, string, file.isDirectory(), null);
                a2.Nd = false;
                a2.itemStack = db.minecraft.UW().b(vl2);
                linkedList.add(a2);
            }
        }
        if ((fileArray = this.MO.listFiles(Qx)) == null || fileArray.length == 0) {
            a object = new a(null, "-- " + LC.b("No schematic", new Object[0]) + " --", false, null);
            object.Nd = false;
            object.itemStack = db.minecraft.UW().b(UX.DIRT);
            linkedList.add(object);
        } else {
            void var8_17;
            Arrays.sort(fileArray, new vW(this));
            File[] fileArray3 = fileArray;
            n2 = fileArray3.length;
            boolean bl2 = false;
            while (var8_17 < n2) {
                File file = fileArray3[var8_17];
                string = file.getName();
                linkedList.add(new a(file, string, file.isDirectory(), null));
                ++var8_17;
            }
            this.Qz.execute(new vX(this, linkedList));
        }
        this.Qy.set(new ArrayList(linkedList));
        if (this.QA == null && !linkedList.isEmpty()) {
            void var6_10;
            Object var6_8 = null;
            for (a a3 : linkedList) {
                if (a3.QE || a3.file == null) continue;
                a a4 = a3;
                break;
            }
            this.QA = var6_10;
        }
    }

    static /* synthetic */ File xs() {
        return Qf;
    }

    static {
        if (!Qf.exists() && !Qf.mkdirs()) {
            LOGGER.warn("Failed to create schematic directory " + Qf.getAbsolutePath());
        }
    }

    public class a {
        private final File file;
        private final String name;
        private final String displayName;
        private final boolean QE;
        private Vg itemStack;
        private boolean Nd;

        private a(File file, String string, boolean bl2) {
            this.file = file;
            this.name = string;
            this.QE = bl2;
            this.displayName = bl2 ? string + "/" : FilenameUtils.getBaseName((String)string);
            this.itemStack = null;
            this.Nd = true;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        /* synthetic */ a(File file, String string, boolean bl2, vQ vQ2) {
            this(file, string, bl2);
        }

        static /* synthetic */ boolean c(a a2) {
            return a2.Nd;
        }
    }
}


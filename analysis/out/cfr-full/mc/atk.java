/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class atk
extends atn {
    private static final Logger b = LogManager.getLogger();

    public atk(File file) {
        super(file);
    }

    @Override
    public String a() {
        return "Anvil";
    }

    @Override
    public List<ats> b() throws atq {
        if (this.a == null || !this.a.exists() || !this.a.isDirectory()) {
            throw new atq("Unable to read or access folder where game worlds are saved!");
        }
        ArrayList arrayList = Lists.newArrayList();
        for (File file : cfr_renamed_1 = this.a.listFiles()) {
            if (!file.isDirectory() || (cfr_renamed_1 = this.c(cfr_renamed_1 = file.getName())) == null || cfr_renamed_1.l() != 19132 && cfr_renamed_1.l() != 19133) continue;
            boolean bl2 = cfr_renamed_1.l() != this.c();
            String cfr_renamed_0 = cfr_renamed_1.k();
            if (StringUtils.isEmpty((CharSequence)cfr_renamed_0)) {
                cfr_renamed_0 = cfr_renamed_1;
            }
            long cfr_renamed_2 = 0L;
            arrayList.add(new ats(cfr_renamed_1, cfr_renamed_0, cfr_renamed_1.m(), cfr_renamed_2, cfr_renamed_1.r(), bl2, cfr_renamed_1.t(), cfr_renamed_1.v()));
        }
        return arrayList;
    }

    protected int c() {
        return 19133;
    }

    @Override
    public void d() {
        ani.a();
    }

    @Override
    public atp a(String string, boolean bl2) {
        return new atj(this.a, string, bl2);
    }

    @Override
    public boolean a(String string) {
        ato ato2 = this.c(string);
        return ato2 != null && ato2.l() == 19132;
    }

    @Override
    public boolean b(String string) {
        ato ato2 = this.c(string);
        return ato2 != null && ato2.l() != this.c();
    }

    @Override
    public boolean a(String string, nu nu2) {
        nu2.a(0);
        ArrayList arrayList = Lists.newArrayList();
        cfr_renamed_1 = Lists.newArrayList();
        cfr_renamed_1 = Lists.newArrayList();
        File cfr_renamed_0 = new File(this.a, string);
        File cfr_renamed_2 = new File(cfr_renamed_0, "DIM-1");
        File cfr_renamed_4 = new File(cfr_renamed_0, "DIM1");
        b.info("Scanning folders...");
        this.a(cfr_renamed_0, arrayList);
        if (cfr_renamed_2.exists()) {
            this.a(cfr_renamed_2, cfr_renamed_1);
        }
        if (cfr_renamed_4.exists()) {
            this.a(cfr_renamed_4, cfr_renamed_1);
        }
        int cfr_renamed_5 = arrayList.size() + cfr_renamed_1.size() + cfr_renamed_1.size();
        b.info("Total conversion count is " + cfr_renamed_5);
        ato cfr_renamed_6 = this.c(string);
        aec cfr_renamed_7 = null;
        cfr_renamed_7 = cfr_renamed_6.u() == adr.c ? new aef(ady.q, 0.5f) : new aec(cfr_renamed_6.b(), cfr_renamed_6.u(), cfr_renamed_6.B());
        this.a(new File(cfr_renamed_0, "region"), arrayList, cfr_renamed_7, 0, cfr_renamed_5, nu2);
        this.a(new File(cfr_renamed_2, "region"), cfr_renamed_1, (aec)new aef(ady.x, 0.0f), arrayList.size(), cfr_renamed_5, nu2);
        this.a(new File(cfr_renamed_4, "region"), cfr_renamed_1, (aec)new aef(ady.y, 0.0f), arrayList.size() + cfr_renamed_1.size(), cfr_renamed_5, nu2);
        cfr_renamed_6.e(19133);
        if (cfr_renamed_6.u() == adr.h) {
            cfr_renamed_6.a(adr.b);
        }
        this.g(string);
        atp cfr_renamed_8 = this.a(string, false);
        cfr_renamed_8.a(cfr_renamed_6);
        return true;
    }

    private void g(String string) {
        File file = new File(this.a, string);
        if (!file.exists()) {
            b.warn("Unable to create level.dat_mcr backup");
            return;
        }
        cfr_renamed_1 = new File(file, "level.dat");
        if (!cfr_renamed_1.exists()) {
            b.warn("Unable to create level.dat_mcr backup");
            return;
        }
        cfr_renamed_1 = new File(file, "level.dat_mcr");
        if (!cfr_renamed_1.renameTo(cfr_renamed_1)) {
            b.warn("Unable to create level.dat_mcr backup");
        }
    }

    private void a(File file, Iterable<File> iterable, aec aec2, int n2, int n3, nu nu2) {
        for (File file2 : iterable) {
            this.a(file, file2, aec2, n2, n3, nu2);
            int n4 = (int)Math.round(100.0 * (double)(++n2) / (double)n3);
            nu2.a(n4);
        }
    }

    private void a(File file, File file2, aec aec2, int n2, int n3, nu nu2) {
        try {
            String string = file2.getName();
            anh cfr_renamed_0 = new anh(file2);
            anh cfr_renamed_2 = new anh(new File(file, string.substring(0, string.length() - ".mcr".length()) + ".mca"));
            for (int i2 = 0; i2 < 32; ++i2) {
                for (n4 = 0; n4 < 32; ++n4) {
                    if (!cfr_renamed_0.c(i2, n4) || cfr_renamed_2.c(i2, n4)) continue;
                    DataInputStream dataInputStream = cfr_renamed_0.a(i2, n4);
                    if (dataInputStream == null) {
                        b.warn("Failed to fetch input stream");
                        continue;
                    }
                    dn cfr_renamed_4 = dx.a(dataInputStream);
                    dataInputStream.close();
                    dn cfr_renamed_5 = cfr_renamed_4.m("Level");
                    ang.a cfr_renamed_6 = ang.a(cfr_renamed_5);
                    dn cfr_renamed_7 = new dn();
                    dn cfr_renamed_8 = new dn();
                    cfr_renamed_7.a("Level", cfr_renamed_8);
                    ang.a(cfr_renamed_6, cfr_renamed_8, aec2);
                    DataOutputStream cfr_renamed_9 = cfr_renamed_2.b(i2, n4);
                    dx.a(cfr_renamed_7, (DataOutput)cfr_renamed_9);
                    cfr_renamed_9.close();
                }
                int n4 = (int)Math.round(100.0 * (double)(n2 * 1024) / (double)(n3 * 1024));
                cfr_renamed_1 = (int)Math.round(100.0 * (double)((i2 + 1) * 32 + n2 * 1024) / (double)(n3 * 1024));
                if (cfr_renamed_1 <= n4) continue;
                nu2.a(cfr_renamed_1);
            }
            cfr_renamed_0.c();
            cfr_renamed_2.c();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void a(File file, Collection<File> collection) {
        File file2 = new File(file, "region");
        File[] cfr_renamed_0 = file2.listFiles(new FilenameFilter(){

            @Override
            public boolean accept(File file, String string) {
                return string.endsWith(".mcr");
            }
        });
        if (cfr_renamed_0 != null) {
            Collections.addAll(collection, cfr_renamed_0);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class atn
implements atr {
    private static final Logger b = LogManager.getLogger();
    protected final File a;

    public atn(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        this.a = file;
    }

    @Override
    public String a() {
        return "Old Format";
    }

    @Override
    public List<ats> b() throws atq {
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < 5; ++i2) {
            String string = "World" + (i2 + 1);
            ato cfr_renamed_0 = this.c(string);
            if (cfr_renamed_0 == null) continue;
            arrayList.add(new ats(string, "", cfr_renamed_0.m(), cfr_renamed_0.h(), cfr_renamed_0.r(), false, cfr_renamed_0.t(), cfr_renamed_0.v()));
        }
        return arrayList;
    }

    @Override
    public void d() {
    }

    @Override
    public ato c(String string) {
        File file;
        File file2 = new File(this.a, string);
        if (!file2.exists()) {
            return null;
        }
        file = new File(file2, "level.dat");
        if (file.exists()) {
            try {
                dn dn2 = dx.a(new FileInputStream(file));
                cfr_renamed_1 = dn2.m("Data");
                return new ato(cfr_renamed_1);
            }
            catch (Exception exception) {
                b.error("Exception reading " + file, (Throwable)exception);
            }
        }
        if ((file = new File(file2, "level.dat_old")).exists()) {
            try {
                dn dn3 = dx.a(new FileInputStream(file));
                cfr_renamed_1 = dn3.m("Data");
                return new ato(cfr_renamed_1);
            }
            catch (Exception exception) {
                b.error("Exception reading " + file, (Throwable)exception);
            }
        }
        return null;
    }

    @Override
    public void a(String string, String string2) {
        File file = new File(this.a, string);
        if (!file.exists()) {
            return;
        }
        cfr_renamed_1 = new File(file, "level.dat");
        if (cfr_renamed_1.exists()) {
            try {
                dn dn2 = dx.a(new FileInputStream(cfr_renamed_1));
                cfr_renamed_1 = dn2.m("Data");
                cfr_renamed_1.a("LevelName", string2);
                dx.a(dn2, new FileOutputStream(cfr_renamed_1));
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    @Override
    public boolean d(String string) {
        File file = new File(this.a, string);
        if (file.exists()) {
            return false;
        }
        try {
            file.mkdir();
            file.delete();
        }
        catch (Throwable cfr_renamed_0) {
            b.warn("Couldn't make new level", cfr_renamed_0);
            return false;
        }
        return true;
    }

    @Override
    public boolean e(String string) {
        File file = new File(this.a, string);
        if (!file.exists()) {
            return true;
        }
        b.info("Deleting level " + string);
        for (int i2 = 1; i2 <= 5; ++i2) {
            b.info("Attempt " + i2 + "...");
            if (atn.a(file.listFiles())) break;
            b.warn("Unsuccessful in deleting contents.");
            if (i2 >= 5) continue;
            try {
                Thread.sleep(500L);
                continue;
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
        }
        return file.delete();
    }

    protected static boolean a(File[] fileArray) {
        for (int i2 = 0; i2 < fileArray.length; ++i2) {
            File file = fileArray[i2];
            b.debug("Deleting " + file);
            if (file.isDirectory() && !atn.a(file.listFiles())) {
                b.warn("Couldn't delete directory " + file);
                return false;
            }
            if (file.delete()) continue;
            b.warn("Couldn't delete file " + file);
            return false;
        }
        return true;
    }

    @Override
    public atp a(String string, boolean bl2) {
        return new atm(this.a, string, bl2);
    }

    @Override
    public boolean a(String string) {
        return false;
    }

    @Override
    public boolean b(String string) {
        return false;
    }

    @Override
    public boolean a(String string, nu nu2) {
        return false;
    }

    @Override
    public boolean f(String string) {
        File file = new File(this.a, string);
        return file.isDirectory();
    }
}


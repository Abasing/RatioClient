/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.exception.ExceptionUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bs
extends i {
    private static final Logger a = LogManager.getLogger();

    @Override
    public String c() {
        return "title";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.title.usage";
    }

    @Override
    public void a(m m22, String[] stringArray2) throws bz {
        m m22;
        if (stringArray2.length < 2) {
            throw new cf("commands.title.usage", new Object[0]);
        }
        if (stringArray2.length < 3) {
            if ("title".equals(stringArray2[1]) || "subtitle".equals(stringArray2[1])) {
                throw new cf("commands.title.usage.title", new Object[0]);
            }
            if ("times".equals(stringArray2[1])) {
                throw new cf("commands.title.usage.times", new Object[0]);
            }
        }
        lf lf2 = bs.a(m22, stringArray2[0]);
        hv.a cfr_renamed_0 = hv.a.a(stringArray2[1]);
        if (cfr_renamed_0 == hv.a.d || cfr_renamed_0 == hv.a.e) {
            if (stringArray2.length != 2) {
                throw new cf("commands.title.usage", new Object[0]);
            }
            hv hv2 = new hv(cfr_renamed_0, null);
            lf2.a.a(hv2);
            bs.a(m22, (k)this, "commands.title.success", new Object[0]);
            return;
        }
        if (cfr_renamed_0 == hv.a.c) {
            String[] stringArray2;
            if (stringArray2.length != 5) {
                throw new cf("commands.title.usage", new Object[0]);
            }
            int cfr_renamed_2 = bs.a(stringArray2[2]);
            int cfr_renamed_4 = bs.a(stringArray2[3]);
            int cfr_renamed_5 = bs.a(stringArray2[4]);
            hv cfr_renamed_6 = new hv(cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
            lf2.a.a(cfr_renamed_6);
            bs.a(m22, (k)this, "commands.title.success", new Object[0]);
            return;
        }
        if (stringArray2.length < 3) {
            throw new cf("commands.title.usage", new Object[0]);
        }
        String string = bs.a(stringArray2, 2);
        try {
            eu eu2 = eu.a.a(string);
        }
        catch (JsonParseException jsonParseException) {
            Throwable throwable = ExceptionUtils.getRootCause((Throwable)jsonParseException);
            throw new cc("commands.tellraw.jsonException", throwable == null ? "" : throwable.getMessage());
        }
        hv cfr_renamed_7 = new hv(cfr_renamed_0, ev.a(m22, eu2, lf2));
        lf2.a.a(cfr_renamed_7);
        bs.a(m22, (k)this, "commands.title.success", new Object[0]);
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return bs.a(stringArray, MinecraftServer.N().K());
        }
        if (stringArray.length == 2) {
            return bs.a(stringArray, hv.a.a());
        }
        return null;
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 0;
    }
}


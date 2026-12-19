/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bmk
 *  bmm
 *  bmn
 *  bnj
 *  c
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  e
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.clientcommon.util.bB;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmj
implements bmm,
bnj {
    private static final Logger a = LogManager.getLogger();
    public final Map<jy, bmk> b = new ConcurrentHashMap<jy, bmk>();
    private final List<bmm> c = Lists.newArrayList();
    public final Map<String, Integer> d = Maps.newHashMap();
    private bni e;

    public bmj(bni bni2) {
        this.e = bni2;
    }

    public void a(jy jy2) {
        bmk bmk2 = this.b.get(jy2);
        if (bmk2 == null) {
            bmk2 = new bme(jy2);
            this.a(jy2, bmk2);
        }
        bml.b(bmk2.b());
    }

    public boolean a(jy jy2, bmn bmn2) {
        if (this.a(jy2, (bmk)bmn2)) {
            this.c.add((bmm)bmn2);
            return true;
        }
        return false;
    }

    public boolean a(jy jy2, bmk bmk2) {
        boolean bl2 = true;
        try {
            if (jy2.a().contains("skins/")) {
                ++bB.cHK;
            }
            bmk2.a(this.e);
        }
        catch (IOException iOException) {
            a.warn("Failed to load texture: " + jy2, (Throwable)iOException);
            bmk2 = bml.a;
            this.b.put(jy2, bmk2);
            bl2 = false;
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Registering texture");
            c c2 = b2.a("Resource location being registered");
            c2.a("Resource location", (Object)jy2);
            final bmk bmk3 = bmk2;
            c2.a("Texture object class", (Callable)new Callable<String>(){

                public String a() {
                    return bmk3.getClass().getName();
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            throw new e(b2);
        }
        this.b.put(jy2, bmk2);
        return bl2;
    }

    public bmk b(jy jy2) {
        return this.b.get(jy2);
    }

    public jy a(String string, blz blz2) {
        Integer n2 = this.d.get(string);
        n2 = n2 == null ? Integer.valueOf(1) : Integer.valueOf(n2 + 1);
        this.d.put(string, n2);
        jy jy2 = new jy(String.format("dynamic/%s_%d", string, n2));
        this.a(jy2, (bmk)blz2);
        return jy2;
    }

    public void e() {
        for (bmm bmm2 : this.c) {
            bmm2.e();
        }
    }

    public void c(jy jy2) {
        bmk bmk2 = this.b(jy2);
        if (bmk2 != null) {
            bml.a(bmk2.b());
            this.b.remove(jy2);
        }
    }

    public void a(bni bni2) {
        for (Map.Entry<jy, bmk> entry : this.b.entrySet()) {
            this.a(entry.getKey(), entry.getValue());
        }
    }
}


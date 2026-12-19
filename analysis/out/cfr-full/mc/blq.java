/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class blq {
    private static final Logger a = LogManager.getLogger();
    private static final blp b = new blp();
    private static blq c = null;
    private static int d = -1;
    private static boolean e = true;
    private final Map<String, Object> f = Maps.newHashMap();
    private final List<String> g = Lists.newArrayList();
    private final List<Integer> h = Lists.newArrayList();
    private final List<blv> i = Lists.newArrayList();
    private final List<Integer> j = Lists.newArrayList();
    private final Map<String, blv> k = Maps.newHashMap();
    private final int l;
    private final String m;
    private final boolean n;
    private boolean o;
    private final blo p;
    private final List<Integer> q;
    private final List<String> r;
    private final blt s;
    private final blt t;

    public blq(bni bni2, String string) throws IOException {
        JsonParser jsonParser = new JsonParser();
        jy cfr_renamed_0 = new jy("shaders/program/" + string + ".json");
        this.m = string;
        InputStream cfr_renamed_2 = null;
        try {
            JsonArray jsonArray;
            JsonArray jsonArray2;
            cfr_renamed_2 = bni2.a(cfr_renamed_0).b();
            JsonObject jsonObject = jsonParser.parse(IOUtils.toString((InputStream)cfr_renamed_2, (Charset)Charsets.UTF_8)).getAsJsonObject();
            String cfr_renamed_4 = ni.h(jsonObject, "vertex");
            String cfr_renamed_5 = ni.h(jsonObject, "fragment");
            JsonArray cfr_renamed_6 = ni.a(jsonObject, "samplers", null);
            if (cfr_renamed_6 != null) {
                int n2 = 0;
                for (JsonElement object : cfr_renamed_6) {
                    try {
                        this.a(object);
                    }
                    catch (Exception exception) {
                        kc kc2 = kc.a(exception);
                        kc2.a("samplers[" + n2 + "]");
                        throw kc2;
                    }
                    ++n2;
                }
            }
            if ((jsonArray2 = ni.a(jsonObject, "attributes", null)) != null) {
                int n3 = 0;
                this.q = Lists.newArrayListWithCapacity((int)jsonArray2.size());
                this.r = Lists.newArrayListWithCapacity((int)jsonArray2.size());
                for (JsonElement jsonElement : jsonArray2) {
                    try {
                        this.r.add(ni.a(jsonElement, "attribute"));
                    }
                    catch (Exception exception) {
                        kc kc3 = kc.a(exception);
                        kc3.a("attributes[" + n3 + "]");
                        throw kc3;
                    }
                    ++n3;
                }
            } else {
                this.q = null;
                this.r = null;
            }
            if ((jsonArray = ni.a(jsonObject, "uniforms", null)) != null) {
                int n4 = 0;
                for (JsonElement jsonElement : jsonArray) {
                    try {
                        this.b(jsonElement);
                    }
                    catch (Exception exception) {
                        kc kc4 = kc.a(exception);
                        kc4.a("uniforms[" + n4 + "]");
                        throw kc4;
                    }
                    ++n4;
                }
            }
            this.p = blo.a(ni.a(jsonObject, "blend", null));
            this.n = ni.a(jsonObject, "cull", true);
            this.s = blt.a(bni2, blt.a.a, cfr_renamed_4);
            this.t = blt.a(bni2, blt.a.b, cfr_renamed_5);
            this.l = blu.b().c();
            blu.b().b(this);
            this.i();
            if (this.r != null) {
                for (String string2 : this.r) {
                    int n5 = bqs.b(this.l, string2);
                    this.q.add(n5);
                }
            }
        }
        catch (Exception exception) {
            try {
                kc kc5 = kc.a(exception);
                kc5.b(cfr_renamed_0.a());
                throw kc5;
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(cfr_renamed_2);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((InputStream)cfr_renamed_2);
        this.d();
    }

    public void a() {
        blu.b().a(this);
    }

    public void b() {
        bqs.d(0);
        d = -1;
        c = null;
        e = true;
        for (int i2 = 0; i2 < this.h.size(); ++i2) {
            if (this.f.get(this.g.get(i2)) == null) continue;
            bfl.g(bqs.q + i2);
            bfl.i(0);
        }
    }

    public void c() {
        this.o = false;
        c = this;
        this.p.a();
        if (this.l != d) {
            bqs.d(this.l);
            d = this.l;
        }
        if (this.n) {
            bfl.o();
        } else {
            bfl.p();
        }
        for (int i2 = 0; i2 < this.h.size(); ++i2) {
            if (this.f.get(this.g.get(i2)) == null) continue;
            bfl.g(bqs.q + i2);
            bfl.w();
            Object object = this.f.get(this.g.get(i2));
            int cfr_renamed_0 = -1;
            if (object instanceof bfw) {
                cfr_renamed_0 = ((bfw)object).g;
            } else if (object instanceof bmk) {
                cfr_renamed_0 = ((bmk)object).b();
            } else if (object instanceof Integer) {
                cfr_renamed_0 = (Integer)object;
            }
            if (cfr_renamed_0 == -1) continue;
            bfl.i(cfr_renamed_0);
            bqs.f(bqs.a(this.l, this.g.get(i2)), i2);
        }
        for (blv blv2 : this.i) {
            blv2.b();
        }
    }

    public void d() {
        this.o = true;
    }

    public blv a(String string) {
        if (this.k.containsKey(string)) {
            return this.k.get(string);
        }
        return null;
    }

    public blv b(String string) {
        if (this.k.containsKey(string)) {
            return this.k.get(string);
        }
        return b;
    }

    private void i() {
        int cfr_renamed_0;
        int n2 = 0;
        cfr_renamed_1 = 0;
        while (n2 < this.g.size()) {
            String string = this.g.get(n2);
            cfr_renamed_0 = bqs.a(this.l, string);
            if (cfr_renamed_0 == -1) {
                a.warn("Shader " + this.m + "could not find sampler named " + string + " in the specified shader program.");
                this.f.remove(string);
                this.g.remove(cfr_renamed_1);
                --cfr_renamed_1;
            } else {
                this.h.add(cfr_renamed_0);
            }
            ++n2;
            ++cfr_renamed_1;
        }
        for (blv cfr_renamed_2 : this.i) {
            string = cfr_renamed_2.a();
            cfr_renamed_0 = bqs.a(this.l, string);
            if (cfr_renamed_0 == -1) {
                a.warn("Could not find uniform named " + string + " in the specified" + " shader program.");
                continue;
            }
            this.j.add(cfr_renamed_0);
            cfr_renamed_2.b(cfr_renamed_0);
            this.k.put(string, cfr_renamed_2);
        }
    }

    private void a(JsonElement jsonElement) throws kc {
        JsonObject jsonObject = ni.l(jsonElement, "sampler");
        String cfr_renamed_0 = ni.h(jsonObject, "name");
        if (!ni.a(jsonObject, "file")) {
            this.f.put(cfr_renamed_0, null);
            this.g.add(cfr_renamed_0);
            return;
        }
        this.g.add(cfr_renamed_0);
    }

    public void a(String string, Object object) {
        if (this.f.containsKey(string)) {
            this.f.remove(string);
        }
        this.f.put(string, object);
        this.d();
    }

    private void b(JsonElement jsonElement) throws kc {
        Object cfr_renamed_50;
        JsonObject jsonObject = ni.l(jsonElement, "uniform");
        String cfr_renamed_0 = ni.h(jsonObject, "name");
        int cfr_renamed_2 = blv.a(ni.h(jsonObject, "type"));
        int cfr_renamed_4 = ni.m(jsonObject, "count");
        float[] cfr_renamed_5 = new float[Math.max(cfr_renamed_4, 16)];
        JsonArray cfr_renamed_6 = ni.t(jsonObject, "values");
        if (cfr_renamed_6.size() != cfr_renamed_4 && cfr_renamed_6.size() > 1) {
            throw new kc("Invalid amount of values specified (expected " + cfr_renamed_4 + ", found " + cfr_renamed_6.size() + ")");
        }
        int cfr_renamed_7 = 0;
        for (Object cfr_renamed_50 : cfr_renamed_6) {
            try {
                cfr_renamed_5[cfr_renamed_7] = ni.d((JsonElement)cfr_renamed_50, "value");
            }
            catch (Exception exception) {
                kc kc2 = kc.a(exception);
                kc2.a("values[" + cfr_renamed_7 + "]");
                throw kc2;
            }
            ++cfr_renamed_7;
        }
        if (cfr_renamed_4 > 1 && cfr_renamed_6.size() == 1) {
            while (cfr_renamed_7 < cfr_renamed_4) {
                cfr_renamed_5[cfr_renamed_7] = cfr_renamed_5[0];
                ++cfr_renamed_7;
            }
        }
        int n2 = cfr_renamed_4 > 1 && cfr_renamed_4 <= 4 && cfr_renamed_2 < 8 ? cfr_renamed_4 - 1 : 0;
        cfr_renamed_50 = new blv(cfr_renamed_0, cfr_renamed_2 + n2, cfr_renamed_4, this);
        if (cfr_renamed_2 <= 3) {
            ((blv)cfr_renamed_50).a((int)cfr_renamed_5[0], (int)cfr_renamed_5[1], (int)cfr_renamed_5[2], (int)cfr_renamed_5[3]);
        } else if (cfr_renamed_2 <= 7) {
            ((blv)cfr_renamed_50).b(cfr_renamed_5[0], cfr_renamed_5[1], cfr_renamed_5[2], cfr_renamed_5[3]);
        } else {
            ((blv)cfr_renamed_50).a(cfr_renamed_5);
        }
        this.i.add((blv)cfr_renamed_50);
    }

    public blt e() {
        return this.s;
    }

    public blt f() {
        return this.t;
    }

    public int h() {
        return this.l;
    }
}


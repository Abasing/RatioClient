/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  blo
 *  blp
 *  blt
 *  blt$a
 *  blu
 *  blv
 *  bmk
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  jy
 *  kc
 *  ni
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

    public blq(bni bni2, String string) {
        JsonParser jsonParser = new JsonParser();
        jy jy2 = new jy("shaders/program/" + string + ".json");
        this.m = string;
        InputStream inputStream = null;
        try {
            JsonArray jsonArray;
            JsonArray jsonArray2;
            inputStream = bni2.a(jy2).b();
            JsonObject jsonObject = jsonParser.parse(IOUtils.toString((InputStream)inputStream, (Charset)Charsets.UTF_8)).getAsJsonObject();
            String string2 = ni.h((JsonObject)jsonObject, (String)"vertex");
            String string3 = ni.h((JsonObject)jsonObject, (String)"fragment");
            JsonArray jsonArray3 = ni.a((JsonObject)jsonObject, (String)"samplers", (JsonArray)null);
            if (jsonArray3 != null) {
                int n2 = 0;
                for (Object object : jsonArray3) {
                    try {
                        this.a((JsonElement)object);
                    }
                    catch (Exception exception) {
                        kc kc2 = kc.a((Exception)exception);
                        kc2.a("samplers[" + n2 + "]");
                        throw kc2;
                    }
                    ++n2;
                }
            }
            if ((jsonArray2 = ni.a((JsonObject)jsonObject, (String)"attributes", (JsonArray)null)) != null) {
                int n3 = 0;
                this.q = Lists.newArrayListWithCapacity((int)jsonArray2.size());
                this.r = Lists.newArrayListWithCapacity((int)jsonArray2.size());
                for (JsonElement object : jsonArray2) {
                    try {
                        this.r.add(ni.a((JsonElement)object, (String)"attribute"));
                    }
                    catch (Exception exception) {
                        kc kc3 = kc.a((Exception)exception);
                        kc3.a("attributes[" + n3 + "]");
                        throw kc3;
                    }
                    ++n3;
                }
            } else {
                this.q = null;
                this.r = null;
            }
            if ((jsonArray = ni.a((JsonObject)jsonObject, (String)"uniforms", (JsonArray)null)) != null) {
                int n4 = 0;
                for (JsonElement jsonElement : jsonArray) {
                    try {
                        this.b(jsonElement);
                    }
                    catch (Exception exception) {
                        kc kc4 = kc.a((Exception)exception);
                        kc4.a("uniforms[" + n4 + "]");
                        throw kc4;
                    }
                    ++n4;
                }
            }
            this.p = blo.a((JsonObject)ni.a((JsonObject)jsonObject, (String)"blend", (JsonObject)null));
            this.n = ni.a((JsonObject)jsonObject, (String)"cull", (boolean)true);
            this.s = blt.a((bni)bni2, (blt.a)blt.a.a, (String)string2);
            this.t = blt.a((bni)bni2, (blt.a)blt.a.b, (String)string3);
            this.l = blu.b().c();
            blu.b().b(this);
            this.i();
            if (this.r != null) {
                for (String string4 : this.r) {
                    int n2 = bqs.b(this.l, string4);
                    this.q.add(n2);
                }
            }
        }
        catch (Exception exception) {
            try {
                kc kc5 = kc.a((Exception)exception);
                kc5.b(jy2.a());
                throw kc5;
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(inputStream);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((InputStream)inputStream);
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
            int n2 = -1;
            if (object instanceof bfw) {
                n2 = ((bfw)object).g;
            } else if (object instanceof bmk) {
                n2 = ((bmk)object).b();
            } else if (object instanceof Integer) {
                n2 = (Integer)object;
            }
            if (n2 == -1) continue;
            bfl.i(n2);
            bqs.f(bqs.a(this.l, this.g.get(i2)), i2);
        }
        for (Object object : this.i) {
            object.b();
        }
    }

    public void d() {
        this.o = true;
    }

    public blv a(String string) {
        return this.k.containsKey(string) ? this.k.get(string) : null;
    }

    public blv b(String string) {
        return this.k.containsKey(string) ? this.k.get(string) : b;
    }

    private void i() {
        int n2 = 0;
        int n3 = 0;
        while (n2 < this.g.size()) {
            String string = this.g.get(n2);
            int n4 = bqs.a(this.l, string);
            if (n4 == -1) {
                a.warn("Shader " + this.m + "could not find sampler named " + string + " in the specified shader program.");
                this.f.remove(string);
                this.g.remove(n3);
                --n3;
            } else {
                this.h.add(n4);
            }
            ++n2;
            ++n3;
        }
        for (blv blv2 : this.i) {
            String string = blv2.a();
            int n5 = bqs.a(this.l, string);
            if (n5 == -1) {
                a.warn("Could not find uniform named " + string + " in the specified shader program.");
                continue;
            }
            this.j.add(n5);
            blv2.b(n5);
            this.k.put(string, blv2);
        }
    }

    private void a(JsonElement jsonElement) {
        JsonObject jsonObject = ni.l((JsonElement)jsonElement, (String)"sampler");
        String string = ni.h((JsonObject)jsonObject, (String)"name");
        if (!ni.a((JsonObject)jsonObject, (String)"file")) {
            this.f.put(string, null);
            this.g.add(string);
        } else {
            this.g.add(string);
        }
    }

    public void a(String string, Object object) {
        if (this.f.containsKey(string)) {
            this.f.remove(string);
        }
        this.f.put(string, object);
        this.d();
    }

    private void b(JsonElement jsonElement) {
        JsonElement jsonElement22;
        JsonObject jsonObject = ni.l((JsonElement)jsonElement, (String)"uniform");
        String string = ni.h((JsonObject)jsonObject, (String)"name");
        int n2 = blv.a((String)ni.h((JsonObject)jsonObject, (String)"type"));
        int n3 = ni.m((JsonObject)jsonObject, (String)"count");
        float[] fArray = new float[Math.max(n3, 16)];
        JsonArray jsonArray = ni.t((JsonObject)jsonObject, (String)"values");
        if (jsonArray.size() != n3 && jsonArray.size() > 1) {
            throw new kc("Invalid amount of values specified (expected " + n3 + ", found " + jsonArray.size() + ")");
        }
        int n4 = 0;
        for (JsonElement jsonElement22 : jsonArray) {
            try {
                fArray[n4] = ni.d((JsonElement)jsonElement22, (String)"value");
            }
            catch (Exception exception) {
                kc kc2 = kc.a((Exception)exception);
                kc2.a("values[" + n4 + "]");
                throw kc2;
            }
            ++n4;
        }
        if (n3 > 1 && jsonArray.size() == 1) {
            while (n4 < n3) {
                fArray[n4] = fArray[0];
                ++n4;
            }
        }
        int n5 = n3 > 1 && n3 <= 4 && n2 < 8 ? n3 - 1 : 0;
        jsonElement22 = new blv(string, n2 + n5, n3, this);
        if (n2 <= 3) {
            jsonElement22.a((int)fArray[0], (int)fArray[1], (int)fArray[2], (int)fArray[3]);
        } else if (n2 <= 7) {
            jsonElement22.b(fArray[0], fArray[1], fArray[2], fArray[3]);
        } else {
            jsonElement22.a(fArray);
        }
        this.i.add((blv)jsonElement22);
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

    public String getProgramFilename() {
        return this.m;
    }
}


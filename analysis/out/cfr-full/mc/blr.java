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
 *  com.google.gson.JsonSyntaxException
 *  org.apache.commons.io.IOUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.vector.Matrix4f
 */
import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class blr {
    private bfw a;
    private bni b;
    private String c;
    private final List<bls> d = Lists.newArrayList();
    private final Map<String, bfw> e = Maps.newHashMap();
    private final List<bfw> f = Lists.newArrayList();
    private Matrix4f g;
    private int h;
    private int i;
    private float j;
    private float k;

    public blr(bmj bmj2, bni bni2, bfw bfw2, jy jy2) throws IOException, JsonSyntaxException {
        this.b = bni2;
        this.a = bfw2;
        this.j = 0.0f;
        this.k = 0.0f;
        this.h = bfw2.c;
        this.i = bfw2.d;
        this.c = jy2.toString();
        this.c();
        this.a(bmj2, jy2);
    }

    public void a(bmj bmj2, jy jy2) throws IOException, JsonSyntaxException {
        InputStream cfr_renamed_0;
        block11: {
            JsonParser jsonParser = new JsonParser();
            cfr_renamed_0 = null;
            try {
                int cfr_renamed_4;
                JsonArray jsonArray;
                bnh bnh2 = this.b.a(jy2);
                cfr_renamed_0 = bnh2.b();
                JsonObject cfr_renamed_2 = jsonParser.parse(IOUtils.toString((InputStream)cfr_renamed_0, (Charset)Charsets.UTF_8)).getAsJsonObject();
                if (ni.d(cfr_renamed_2, "targets")) {
                    jsonArray = cfr_renamed_2.getAsJsonArray("targets");
                    cfr_renamed_4 = 0;
                    for (JsonElement jsonElement : jsonArray) {
                        try {
                            this.a(jsonElement);
                        }
                        catch (Exception exception) {
                            kc kc2 = kc.a(exception);
                            kc2.a("targets[" + cfr_renamed_4 + "]");
                            throw kc2;
                        }
                        ++cfr_renamed_4;
                    }
                }
                if (!ni.d(cfr_renamed_2, "passes")) break block11;
                jsonArray = cfr_renamed_2.getAsJsonArray("passes");
                cfr_renamed_4 = 0;
                for (JsonElement jsonElement : jsonArray) {
                    try {
                        this.a(bmj2, jsonElement);
                    }
                    catch (Exception exception) {
                        kc kc3 = kc.a(exception);
                        kc3.a("passes[" + cfr_renamed_4 + "]");
                        throw kc3;
                    }
                    ++cfr_renamed_4;
                }
            }
            catch (Exception exception) {
                try {
                    kc kc4 = kc.a(exception);
                    kc4.b(jy2.a());
                    throw kc4;
                }
                catch (Throwable throwable) {
                    IOUtils.closeQuietly(cfr_renamed_0);
                    throw throwable;
                }
            }
        }
        IOUtils.closeQuietly((InputStream)cfr_renamed_0);
    }

    private void a(JsonElement jsonElement) throws kc {
        if (ni.a(jsonElement)) {
            this.a(jsonElement.getAsString(), this.h, this.i);
        } else {
            JsonObject jsonObject = ni.l(jsonElement, "target");
            String cfr_renamed_0 = ni.h(jsonObject, "name");
            int cfr_renamed_2 = ni.a(jsonObject, "width", this.h);
            int cfr_renamed_4 = ni.a(jsonObject, "height", this.i);
            if (this.e.containsKey(cfr_renamed_0)) {
                throw new kc(cfr_renamed_0 + " is already defined");
            }
            this.a(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
        }
    }

    private void a(bmj bmj2, JsonElement jsonElement) throws IOException {
        JsonArray jsonArray;
        Object cfr_renamed_10;
        JsonObject jsonObject = ni.l(jsonElement, "pass");
        String cfr_renamed_0 = ni.h(jsonObject, "name");
        String cfr_renamed_2 = ni.h(jsonObject, "intarget");
        String cfr_renamed_4 = ni.h(jsonObject, "outtarget");
        bfw cfr_renamed_5 = this.b(cfr_renamed_2);
        bfw cfr_renamed_6 = this.b(cfr_renamed_4);
        if (cfr_renamed_5 == null) {
            throw new kc("Input target '" + cfr_renamed_2 + "' does not exist");
        }
        if (cfr_renamed_6 == null) {
            throw new kc("Output target '" + cfr_renamed_4 + "' does not exist");
        }
        bls cfr_renamed_7 = this.a(cfr_renamed_0, cfr_renamed_5, cfr_renamed_6);
        JsonArray cfr_renamed_8 = ni.a(jsonObject, "auxtargets", null);
        if (cfr_renamed_8 != null) {
            int n2 = 0;
            for (Object object : cfr_renamed_8) {
                block15: {
                    Object cfr_renamed_9;
                    try {
                        JsonObject jsonObject2 = ni.l((JsonElement)object, "auxtarget");
                        cfr_renamed_9 = ni.h(jsonObject2, "name");
                        cfr_renamed_10 = ni.h(jsonObject2, "id");
                        bfw cfr_renamed_11 = this.b((String)cfr_renamed_10);
                        if (cfr_renamed_11 == null) {
                            jy jy2 = new jy("textures/effect/" + (String)cfr_renamed_10 + ".png");
                            try {
                                this.b.a(jy2);
                            }
                            catch (FileNotFoundException cfr_renamed_12) {
                                throw new kc("Render target or texture '" + (String)cfr_renamed_10 + "' does not exist");
                            }
                            bmj2.a(jy2);
                            bmk cfr_renamed_3 = bmj2.b(jy2);
                            int cfr_renamed_13 = ni.m(jsonObject2, "width");
                            int cfr_renamed_14 = ni.m(jsonObject2, "height");
                            boolean cfr_renamed_15 = ni.i(jsonObject2, "bilinear");
                            if (cfr_renamed_15) {
                                GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
                                GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
                            } else {
                                GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
                                GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
                            }
                            cfr_renamed_7.a((String)cfr_renamed_9, cfr_renamed_3.b(), cfr_renamed_13, cfr_renamed_14);
                            break block15;
                        }
                        cfr_renamed_7.a((String)cfr_renamed_9, cfr_renamed_11, cfr_renamed_11.a, cfr_renamed_11.b);
                    }
                    catch (Exception exception) {
                        cfr_renamed_9 = kc.a(exception);
                        ((kc)cfr_renamed_9).a("auxtargets[" + n2 + "]");
                        throw cfr_renamed_9;
                    }
                }
                ++n2;
            }
        }
        if ((jsonArray = ni.a(jsonObject, "uniforms", null)) != null) {
            int n3 = 0;
            for (JsonObject jsonObject2 : jsonArray) {
                try {
                    this.b((JsonElement)jsonObject2);
                }
                catch (Exception exception) {
                    cfr_renamed_10 = kc.a(exception);
                    ((kc)cfr_renamed_10).a("uniforms[" + n3 + "]");
                    throw cfr_renamed_10;
                }
                ++n3;
            }
        }
    }

    private void b(JsonElement jsonElement) throws kc {
        JsonObject jsonObject = ni.l(jsonElement, "uniform");
        String cfr_renamed_0 = ni.h(jsonObject, "name");
        blv cfr_renamed_2 = this.d.get(this.d.size() - 1).c().a(cfr_renamed_0);
        if (cfr_renamed_2 == null) {
            throw new kc("Uniform '" + cfr_renamed_0 + "' does not exist");
        }
        float[] cfr_renamed_4 = new float[4];
        int cfr_renamed_5 = 0;
        JsonArray cfr_renamed_6 = ni.t(jsonObject, "values");
        for (JsonElement jsonElement2 : cfr_renamed_6) {
            try {
                cfr_renamed_4[cfr_renamed_5] = ni.d(jsonElement2, "value");
            }
            catch (Exception exception) {
                kc kc2 = kc.a(exception);
                kc2.a("values[" + cfr_renamed_5 + "]");
                throw kc2;
            }
            ++cfr_renamed_5;
        }
        switch (cfr_renamed_5) {
            case 0: {
                break;
            }
            case 1: {
                cfr_renamed_2.a(cfr_renamed_4[0]);
                break;
            }
            case 2: {
                cfr_renamed_2.a(cfr_renamed_4[0], cfr_renamed_4[1]);
                break;
            }
            case 3: {
                cfr_renamed_2.a(cfr_renamed_4[0], cfr_renamed_4[1], cfr_renamed_4[2]);
                break;
            }
            case 4: {
                cfr_renamed_2.a(cfr_renamed_4[0], cfr_renamed_4[1], cfr_renamed_4[2], cfr_renamed_4[3]);
            }
        }
    }

    public bfw a(String string) {
        return this.e.get(string);
    }

    public void a(String string, int n2, int n3) {
        bfw bfw2 = new bfw(n2, n3, true);
        bfw2.a(0.0f, 0.0f, 0.0f, 0.0f);
        this.e.put(string, bfw2);
        if (n2 == this.h && n3 == this.i) {
            this.f.add(bfw2);
        }
    }

    public void a() {
        for (bfw bfw2 : this.e.values()) {
            bfw2.a();
        }
        for (bls bls2 : this.d) {
            bls2.b();
        }
        this.d.clear();
    }

    public bls a(String string, bfw bfw2, bfw bfw3) throws IOException {
        bls bls2 = new bls(this.b, string, bfw2, bfw3);
        this.d.add(this.d.size(), bls2);
        return bls2;
    }

    private void c() {
        this.g = new Matrix4f();
        this.g.setIdentity();
        this.g.m00 = 2.0f / (float)this.a.a;
        this.g.m11 = 2.0f / (float)(-this.a.b);
        this.g.m22 = -0.0020001999f;
        this.g.m33 = 1.0f;
        this.g.m03 = -1.0f;
        this.g.m13 = 1.0f;
        this.g.m23 = -1.0001999f;
    }

    public void a(int n2, int n3) {
        this.h = this.a.a;
        this.i = this.a.b;
        this.c();
        for (bls bls2 : this.d) {
            bls2.a(this.g);
        }
        for (bfw bfw2 : this.f) {
            bfw2.a(n2, n3);
        }
    }

    public void a(float f2) {
        if (f2 < this.k) {
            this.j += 1.0f - this.k;
            this.j += f2;
        } else {
            this.j += f2 - this.k;
        }
        this.k = f2;
        while (this.j > 20.0f) {
            this.j -= 20.0f;
        }
        for (bls bls2 : this.d) {
            bls2.a(this.j / 20.0f);
        }
    }

    public final String b() {
        return this.c;
    }

    private bfw b(String string) {
        if (string == null) {
            return null;
        }
        if (string.equals("minecraft:main")) {
            return this.a;
        }
        return this.e.get(string);
    }
}


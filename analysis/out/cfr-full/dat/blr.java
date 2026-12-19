/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bls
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
import java.io.FileNotFoundException;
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

    public blr(bmj bmj2, bni bni2, bfw bfw2, jy jy2) {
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

    public void a(bmj bmj2, jy jy2) {
        InputStream inputStream;
        block11: {
            JsonParser jsonParser = new JsonParser();
            inputStream = null;
            try {
                int n2;
                JsonArray jsonArray;
                bnh bnh2 = this.b.a(jy2);
                inputStream = bnh2.b();
                JsonObject jsonObject = jsonParser.parse(IOUtils.toString((InputStream)inputStream, (Charset)Charsets.UTF_8)).getAsJsonObject();
                if (ni.d((JsonObject)jsonObject, (String)"targets")) {
                    jsonArray = jsonObject.getAsJsonArray("targets");
                    n2 = 0;
                    for (JsonElement jsonElement : jsonArray) {
                        try {
                            this.a(jsonElement);
                        }
                        catch (Exception exception) {
                            kc kc2 = kc.a((Exception)exception);
                            kc2.a("targets[" + n2 + "]");
                            throw kc2;
                        }
                        ++n2;
                    }
                }
                if (!ni.d((JsonObject)jsonObject, (String)"passes")) break block11;
                jsonArray = jsonObject.getAsJsonArray("passes");
                n2 = 0;
                for (JsonElement jsonElement : jsonArray) {
                    try {
                        this.a(bmj2, jsonElement);
                    }
                    catch (Exception exception) {
                        kc kc3 = kc.a((Exception)exception);
                        kc3.a("passes[" + n2 + "]");
                        throw kc3;
                    }
                    ++n2;
                }
            }
            catch (Exception exception) {
                try {
                    kc kc4 = kc.a((Exception)exception);
                    kc4.b(jy2.a());
                    throw kc4;
                }
                catch (Throwable throwable) {
                    IOUtils.closeQuietly(inputStream);
                    throw throwable;
                }
            }
        }
        IOUtils.closeQuietly((InputStream)inputStream);
    }

    private void a(JsonElement jsonElement) {
        if (ni.a((JsonElement)jsonElement)) {
            this.a(jsonElement.getAsString(), this.h, this.i);
        } else {
            JsonObject jsonObject = ni.l((JsonElement)jsonElement, (String)"target");
            String string = ni.h((JsonObject)jsonObject, (String)"name");
            int n2 = ni.a((JsonObject)jsonObject, (String)"width", (int)this.h);
            int n3 = ni.a((JsonObject)jsonObject, (String)"height", (int)this.i);
            if (this.e.containsKey(string)) {
                throw new kc(string + " is already defined");
            }
            this.a(string, n2, n3);
        }
    }

    private void a(bmj bmj2, JsonElement jsonElement) {
        JsonArray jsonArray;
        String string;
        JsonObject jsonObject = ni.l((JsonElement)jsonElement, (String)"pass");
        String string2 = ni.h((JsonObject)jsonObject, (String)"name");
        String string3 = ni.h((JsonObject)jsonObject, (String)"intarget");
        String string4 = ni.h((JsonObject)jsonObject, (String)"outtarget");
        bfw bfw2 = this.b(string3);
        bfw bfw3 = this.b(string4);
        if (bfw2 == null) {
            throw new kc("Input target '" + string3 + "' does not exist");
        }
        if (bfw3 == null) {
            throw new kc("Output target '" + string4 + "' does not exist");
        }
        bls bls2 = this.a(string2, bfw2, bfw3);
        JsonArray jsonArray2 = ni.a((JsonObject)jsonObject, (String)"auxtargets", (JsonArray)null);
        if (jsonArray2 != null) {
            int n2 = 0;
            for (Object object : jsonArray2) {
                block15: {
                    Object object2;
                    try {
                        JsonObject jsonObject2 = ni.l((JsonElement)object, (String)"auxtarget");
                        object2 = ni.h((JsonObject)jsonObject2, (String)"name");
                        string = ni.h((JsonObject)jsonObject2, (String)"id");
                        bfw bfw4 = this.b(string);
                        if (bfw4 == null) {
                            jy jy2 = new jy("textures/effect/" + string + ".png");
                            try {
                                this.b.a(jy2);
                            }
                            catch (FileNotFoundException fileNotFoundException) {
                                throw new kc("Render target or texture '" + string + "' does not exist");
                            }
                            bmj2.a(jy2);
                            bmk bmk2 = bmj2.b(jy2);
                            int n3 = ni.m((JsonObject)jsonObject2, (String)"width");
                            int n4 = ni.m((JsonObject)jsonObject2, (String)"height");
                            boolean bl2 = ni.i((JsonObject)jsonObject2, (String)"bilinear");
                            if (bl2) {
                                GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
                                GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
                            } else {
                                GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
                                GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
                            }
                            bls2.a((String)object2, (Object)bmk2.b(), n3, n4);
                            break block15;
                        }
                        bls2.a((String)object2, (Object)bfw4, bfw4.a, bfw4.b);
                    }
                    catch (Exception exception) {
                        object2 = kc.a((Exception)exception);
                        object2.a("auxtargets[" + n2 + "]");
                        throw object2;
                    }
                }
                ++n2;
            }
        }
        if ((jsonArray = ni.a((JsonObject)jsonObject, (String)"uniforms", (JsonArray)null)) != null) {
            int n5 = 0;
            for (JsonObject jsonObject2 : jsonArray) {
                try {
                    this.b((JsonElement)jsonObject2);
                }
                catch (Exception exception) {
                    string = kc.a((Exception)exception);
                    string.a("uniforms[" + n5 + "]");
                    throw string;
                }
                ++n5;
            }
        }
    }

    private void b(JsonElement jsonElement) {
        JsonObject jsonObject = ni.l((JsonElement)jsonElement, (String)"uniform");
        String string = ni.h((JsonObject)jsonObject, (String)"name");
        blv blv2 = this.d.get(this.d.size() - 1).c().a(string);
        if (blv2 == null) {
            throw new kc("Uniform '" + string + "' does not exist");
        }
        float[] fArray = new float[4];
        int n2 = 0;
        for (JsonElement jsonElement2 : ni.t((JsonObject)jsonObject, (String)"values")) {
            try {
                fArray[n2] = ni.d((JsonElement)jsonElement2, (String)"value");
            }
            catch (Exception exception) {
                kc kc2 = kc.a((Exception)exception);
                kc2.a("values[" + n2 + "]");
                throw kc2;
            }
            ++n2;
        }
        switch (n2) {
            default: {
                break;
            }
            case 1: {
                blv2.a(fArray[0]);
                break;
            }
            case 2: {
                blv2.a(fArray[0], fArray[1]);
                break;
            }
            case 3: {
                blv2.a(fArray[0], fArray[1], fArray[2]);
                break;
            }
            case 4: {
                blv2.a(fArray[0], fArray[1], fArray[2], fArray[3]);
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

    public bls a(String string, bfw bfw2, bfw bfw3) {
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
        for (bls object : this.d) {
            object.a(this.g);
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
        return string == null ? null : (string.equals("minecraft:main") ? this.a : this.e.get(string));
    }

    public List<bls> getListShaders() {
        return this.d;
    }
}


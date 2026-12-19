/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class ant {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final int q;
    public final boolean r;
    public final boolean s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;
    public final boolean A;
    public final int B;
    public final boolean C;
    public final int D;
    public final boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public final int Z;
    public final int aa;
    public final int ab;
    public final int ac;
    public final int ad;
    public final int ae;
    public final int af;
    public final int ag;
    public final int ah;
    public final int ai;
    public final int aj;
    public final int ak;
    public final int al;
    public final int am;
    public final int an;
    public final int ao;
    public final int ap;
    public final int aq;
    public final int ar;
    public final int as;
    public final int at;
    public final int au;
    public final int av;
    public final int aw;
    public final int ax;
    public final int ay;
    public final int az;

    private ant(a a2) {
        this.a = a2.b;
        this.b = a2.c;
        this.c = a2.d;
        this.d = a2.e;
        this.e = a2.f;
        this.f = a2.g;
        this.g = a2.h;
        this.h = a2.i;
        this.i = a2.j;
        this.j = a2.k;
        this.k = a2.l;
        this.l = a2.m;
        this.m = a2.n;
        this.n = a2.o;
        this.o = a2.p;
        this.p = a2.q;
        this.q = a2.r;
        this.r = a2.s;
        this.s = a2.t;
        this.t = a2.u;
        this.u = a2.v;
        this.v = a2.w;
        this.w = a2.x;
        this.x = a2.y;
        this.y = a2.z;
        this.z = a2.A;
        this.A = a2.B;
        this.B = a2.C;
        this.C = a2.D;
        this.D = a2.E;
        this.E = a2.F;
        this.F = a2.G;
        this.G = a2.H;
        this.H = a2.I;
        this.I = a2.J;
        this.J = a2.K;
        this.K = a2.L;
        this.L = a2.M;
        this.M = a2.N;
        this.N = a2.O;
        this.O = a2.P;
        this.P = a2.Q;
        this.Q = a2.R;
        this.R = a2.S;
        this.S = a2.T;
        this.T = a2.U;
        this.U = a2.V;
        this.V = a2.W;
        this.W = a2.X;
        this.X = a2.Y;
        this.Y = a2.Z;
        this.Z = a2.aa;
        this.aa = a2.ab;
        this.ab = a2.ac;
        this.ac = a2.ad;
        this.ad = a2.ae;
        this.ae = a2.af;
        this.af = a2.ag;
        this.ag = a2.ah;
        this.ah = a2.ai;
        this.ai = a2.aj;
        this.aj = a2.ak;
        this.ak = a2.al;
        this.al = a2.am;
        this.am = a2.an;
        this.an = a2.ao;
        this.ao = a2.ap;
        this.ap = a2.aq;
        this.aq = a2.ar;
        this.ar = a2.as;
        this.as = a2.at;
        this.at = a2.au;
        this.au = a2.av;
        this.av = a2.aw;
        this.aw = a2.ax;
        this.ax = a2.ay;
        this.ay = a2.az;
        this.az = a2.aA;
    }

    public static class b
    implements JsonDeserializer<a>,
    JsonSerializer<a> {
        public a a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            a cfr_renamed_0 = new a();
            try {
                cfr_renamed_0.b = ni.a(jsonObject, "coordinateScale", cfr_renamed_0.b);
                cfr_renamed_0.c = ni.a(jsonObject, "heightScale", cfr_renamed_0.c);
                cfr_renamed_0.e = ni.a(jsonObject, "lowerLimitScale", cfr_renamed_0.e);
                cfr_renamed_0.d = ni.a(jsonObject, "upperLimitScale", cfr_renamed_0.d);
                cfr_renamed_0.f = ni.a(jsonObject, "depthNoiseScaleX", cfr_renamed_0.f);
                cfr_renamed_0.g = ni.a(jsonObject, "depthNoiseScaleZ", cfr_renamed_0.g);
                cfr_renamed_0.h = ni.a(jsonObject, "depthNoiseScaleExponent", cfr_renamed_0.h);
                cfr_renamed_0.i = ni.a(jsonObject, "mainNoiseScaleX", cfr_renamed_0.i);
                cfr_renamed_0.j = ni.a(jsonObject, "mainNoiseScaleY", cfr_renamed_0.j);
                cfr_renamed_0.k = ni.a(jsonObject, "mainNoiseScaleZ", cfr_renamed_0.k);
                cfr_renamed_0.l = ni.a(jsonObject, "baseSize", cfr_renamed_0.l);
                cfr_renamed_0.m = ni.a(jsonObject, "stretchY", cfr_renamed_0.m);
                cfr_renamed_0.n = ni.a(jsonObject, "biomeDepthWeight", cfr_renamed_0.n);
                cfr_renamed_0.o = ni.a(jsonObject, "biomeDepthOffset", cfr_renamed_0.o);
                cfr_renamed_0.p = ni.a(jsonObject, "biomeScaleWeight", cfr_renamed_0.p);
                cfr_renamed_0.q = ni.a(jsonObject, "biomeScaleOffset", cfr_renamed_0.q);
                cfr_renamed_0.r = ni.a(jsonObject, "seaLevel", cfr_renamed_0.r);
                cfr_renamed_0.s = ni.a(jsonObject, "useCaves", cfr_renamed_0.s);
                cfr_renamed_0.t = ni.a(jsonObject, "useDungeons", cfr_renamed_0.t);
                cfr_renamed_0.u = ni.a(jsonObject, "dungeonChance", cfr_renamed_0.u);
                cfr_renamed_0.v = ni.a(jsonObject, "useStrongholds", cfr_renamed_0.v);
                cfr_renamed_0.w = ni.a(jsonObject, "useVillages", cfr_renamed_0.w);
                cfr_renamed_0.x = ni.a(jsonObject, "useMineShafts", cfr_renamed_0.x);
                cfr_renamed_0.y = ni.a(jsonObject, "useTemples", cfr_renamed_0.y);
                cfr_renamed_0.z = ni.a(jsonObject, "useMonuments", cfr_renamed_0.z);
                cfr_renamed_0.A = ni.a(jsonObject, "useRavines", cfr_renamed_0.A);
                cfr_renamed_0.B = ni.a(jsonObject, "useWaterLakes", cfr_renamed_0.B);
                cfr_renamed_0.C = ni.a(jsonObject, "waterLakeChance", cfr_renamed_0.C);
                cfr_renamed_0.D = ni.a(jsonObject, "useLavaLakes", cfr_renamed_0.D);
                cfr_renamed_0.E = ni.a(jsonObject, "lavaLakeChance", cfr_renamed_0.E);
                cfr_renamed_0.F = ni.a(jsonObject, "useLavaOceans", cfr_renamed_0.F);
                cfr_renamed_0.G = ni.a(jsonObject, "fixedBiome", cfr_renamed_0.G);
                if (cfr_renamed_0.G >= 38 || cfr_renamed_0.G < -1) {
                    cfr_renamed_0.G = -1;
                } else if (cfr_renamed_0.G >= ady.x.az) {
                    cfr_renamed_0.G += 2;
                }
                cfr_renamed_0.H = ni.a(jsonObject, "biomeSize", cfr_renamed_0.H);
                cfr_renamed_0.I = ni.a(jsonObject, "riverSize", cfr_renamed_0.I);
                cfr_renamed_0.J = ni.a(jsonObject, "dirtSize", cfr_renamed_0.J);
                cfr_renamed_0.K = ni.a(jsonObject, "dirtCount", cfr_renamed_0.K);
                cfr_renamed_0.L = ni.a(jsonObject, "dirtMinHeight", cfr_renamed_0.L);
                cfr_renamed_0.M = ni.a(jsonObject, "dirtMaxHeight", cfr_renamed_0.M);
                cfr_renamed_0.N = ni.a(jsonObject, "gravelSize", cfr_renamed_0.N);
                cfr_renamed_0.O = ni.a(jsonObject, "gravelCount", cfr_renamed_0.O);
                cfr_renamed_0.P = ni.a(jsonObject, "gravelMinHeight", cfr_renamed_0.P);
                cfr_renamed_0.Q = ni.a(jsonObject, "gravelMaxHeight", cfr_renamed_0.Q);
                cfr_renamed_0.R = ni.a(jsonObject, "graniteSize", cfr_renamed_0.R);
                cfr_renamed_0.S = ni.a(jsonObject, "graniteCount", cfr_renamed_0.S);
                cfr_renamed_0.T = ni.a(jsonObject, "graniteMinHeight", cfr_renamed_0.T);
                cfr_renamed_0.U = ni.a(jsonObject, "graniteMaxHeight", cfr_renamed_0.U);
                cfr_renamed_0.V = ni.a(jsonObject, "dioriteSize", cfr_renamed_0.V);
                cfr_renamed_0.W = ni.a(jsonObject, "dioriteCount", cfr_renamed_0.W);
                cfr_renamed_0.X = ni.a(jsonObject, "dioriteMinHeight", cfr_renamed_0.X);
                cfr_renamed_0.Y = ni.a(jsonObject, "dioriteMaxHeight", cfr_renamed_0.Y);
                cfr_renamed_0.Z = ni.a(jsonObject, "andesiteSize", cfr_renamed_0.Z);
                cfr_renamed_0.aa = ni.a(jsonObject, "andesiteCount", cfr_renamed_0.aa);
                cfr_renamed_0.ab = ni.a(jsonObject, "andesiteMinHeight", cfr_renamed_0.ab);
                cfr_renamed_0.ac = ni.a(jsonObject, "andesiteMaxHeight", cfr_renamed_0.ac);
                cfr_renamed_0.ad = ni.a(jsonObject, "coalSize", cfr_renamed_0.ad);
                cfr_renamed_0.ae = ni.a(jsonObject, "coalCount", cfr_renamed_0.ae);
                cfr_renamed_0.af = ni.a(jsonObject, "coalMinHeight", cfr_renamed_0.af);
                cfr_renamed_0.ag = ni.a(jsonObject, "coalMaxHeight", cfr_renamed_0.ag);
                cfr_renamed_0.ah = ni.a(jsonObject, "ironSize", cfr_renamed_0.ah);
                cfr_renamed_0.ai = ni.a(jsonObject, "ironCount", cfr_renamed_0.ai);
                cfr_renamed_0.aj = ni.a(jsonObject, "ironMinHeight", cfr_renamed_0.aj);
                cfr_renamed_0.ak = ni.a(jsonObject, "ironMaxHeight", cfr_renamed_0.ak);
                cfr_renamed_0.al = ni.a(jsonObject, "goldSize", cfr_renamed_0.al);
                cfr_renamed_0.am = ni.a(jsonObject, "goldCount", cfr_renamed_0.am);
                cfr_renamed_0.an = ni.a(jsonObject, "goldMinHeight", cfr_renamed_0.an);
                cfr_renamed_0.ao = ni.a(jsonObject, "goldMaxHeight", cfr_renamed_0.ao);
                cfr_renamed_0.ap = ni.a(jsonObject, "redstoneSize", cfr_renamed_0.ap);
                cfr_renamed_0.aq = ni.a(jsonObject, "redstoneCount", cfr_renamed_0.aq);
                cfr_renamed_0.ar = ni.a(jsonObject, "redstoneMinHeight", cfr_renamed_0.ar);
                cfr_renamed_0.as = ni.a(jsonObject, "redstoneMaxHeight", cfr_renamed_0.as);
                cfr_renamed_0.at = ni.a(jsonObject, "diamondSize", cfr_renamed_0.at);
                cfr_renamed_0.au = ni.a(jsonObject, "diamondCount", cfr_renamed_0.au);
                cfr_renamed_0.av = ni.a(jsonObject, "diamondMinHeight", cfr_renamed_0.av);
                cfr_renamed_0.aw = ni.a(jsonObject, "diamondMaxHeight", cfr_renamed_0.aw);
                cfr_renamed_0.ax = ni.a(jsonObject, "lapisSize", cfr_renamed_0.ax);
                cfr_renamed_0.ay = ni.a(jsonObject, "lapisCount", cfr_renamed_0.ay);
                cfr_renamed_0.az = ni.a(jsonObject, "lapisCenterHeight", cfr_renamed_0.az);
                cfr_renamed_0.aA = ni.a(jsonObject, "lapisSpread", cfr_renamed_0.aA);
            }
            catch (Exception exception) {
                // empty catch block
            }
            return cfr_renamed_0;
        }

        public JsonElement a(a a2, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("coordinateScale", (Number)Float.valueOf(a2.b));
            jsonObject.addProperty("heightScale", (Number)Float.valueOf(a2.c));
            jsonObject.addProperty("lowerLimitScale", (Number)Float.valueOf(a2.e));
            jsonObject.addProperty("upperLimitScale", (Number)Float.valueOf(a2.d));
            jsonObject.addProperty("depthNoiseScaleX", (Number)Float.valueOf(a2.f));
            jsonObject.addProperty("depthNoiseScaleZ", (Number)Float.valueOf(a2.g));
            jsonObject.addProperty("depthNoiseScaleExponent", (Number)Float.valueOf(a2.h));
            jsonObject.addProperty("mainNoiseScaleX", (Number)Float.valueOf(a2.i));
            jsonObject.addProperty("mainNoiseScaleY", (Number)Float.valueOf(a2.j));
            jsonObject.addProperty("mainNoiseScaleZ", (Number)Float.valueOf(a2.k));
            jsonObject.addProperty("baseSize", (Number)Float.valueOf(a2.l));
            jsonObject.addProperty("stretchY", (Number)Float.valueOf(a2.m));
            jsonObject.addProperty("biomeDepthWeight", (Number)Float.valueOf(a2.n));
            jsonObject.addProperty("biomeDepthOffset", (Number)Float.valueOf(a2.o));
            jsonObject.addProperty("biomeScaleWeight", (Number)Float.valueOf(a2.p));
            jsonObject.addProperty("biomeScaleOffset", (Number)Float.valueOf(a2.q));
            jsonObject.addProperty("seaLevel", (Number)a2.r);
            jsonObject.addProperty("useCaves", Boolean.valueOf(a2.s));
            jsonObject.addProperty("useDungeons", Boolean.valueOf(a2.t));
            jsonObject.addProperty("dungeonChance", (Number)a2.u);
            jsonObject.addProperty("useStrongholds", Boolean.valueOf(a2.v));
            jsonObject.addProperty("useVillages", Boolean.valueOf(a2.w));
            jsonObject.addProperty("useMineShafts", Boolean.valueOf(a2.x));
            jsonObject.addProperty("useTemples", Boolean.valueOf(a2.y));
            jsonObject.addProperty("useMonuments", Boolean.valueOf(a2.z));
            jsonObject.addProperty("useRavines", Boolean.valueOf(a2.A));
            jsonObject.addProperty("useWaterLakes", Boolean.valueOf(a2.B));
            jsonObject.addProperty("waterLakeChance", (Number)a2.C);
            jsonObject.addProperty("useLavaLakes", Boolean.valueOf(a2.D));
            jsonObject.addProperty("lavaLakeChance", (Number)a2.E);
            jsonObject.addProperty("useLavaOceans", Boolean.valueOf(a2.F));
            jsonObject.addProperty("fixedBiome", (Number)a2.G);
            jsonObject.addProperty("biomeSize", (Number)a2.H);
            jsonObject.addProperty("riverSize", (Number)a2.I);
            jsonObject.addProperty("dirtSize", (Number)a2.J);
            jsonObject.addProperty("dirtCount", (Number)a2.K);
            jsonObject.addProperty("dirtMinHeight", (Number)a2.L);
            jsonObject.addProperty("dirtMaxHeight", (Number)a2.M);
            jsonObject.addProperty("gravelSize", (Number)a2.N);
            jsonObject.addProperty("gravelCount", (Number)a2.O);
            jsonObject.addProperty("gravelMinHeight", (Number)a2.P);
            jsonObject.addProperty("gravelMaxHeight", (Number)a2.Q);
            jsonObject.addProperty("graniteSize", (Number)a2.R);
            jsonObject.addProperty("graniteCount", (Number)a2.S);
            jsonObject.addProperty("graniteMinHeight", (Number)a2.T);
            jsonObject.addProperty("graniteMaxHeight", (Number)a2.U);
            jsonObject.addProperty("dioriteSize", (Number)a2.V);
            jsonObject.addProperty("dioriteCount", (Number)a2.W);
            jsonObject.addProperty("dioriteMinHeight", (Number)a2.X);
            jsonObject.addProperty("dioriteMaxHeight", (Number)a2.Y);
            jsonObject.addProperty("andesiteSize", (Number)a2.Z);
            jsonObject.addProperty("andesiteCount", (Number)a2.aa);
            jsonObject.addProperty("andesiteMinHeight", (Number)a2.ab);
            jsonObject.addProperty("andesiteMaxHeight", (Number)a2.ac);
            jsonObject.addProperty("coalSize", (Number)a2.ad);
            jsonObject.addProperty("coalCount", (Number)a2.ae);
            jsonObject.addProperty("coalMinHeight", (Number)a2.af);
            jsonObject.addProperty("coalMaxHeight", (Number)a2.ag);
            jsonObject.addProperty("ironSize", (Number)a2.ah);
            jsonObject.addProperty("ironCount", (Number)a2.ai);
            jsonObject.addProperty("ironMinHeight", (Number)a2.aj);
            jsonObject.addProperty("ironMaxHeight", (Number)a2.ak);
            jsonObject.addProperty("goldSize", (Number)a2.al);
            jsonObject.addProperty("goldCount", (Number)a2.am);
            jsonObject.addProperty("goldMinHeight", (Number)a2.an);
            jsonObject.addProperty("goldMaxHeight", (Number)a2.ao);
            jsonObject.addProperty("redstoneSize", (Number)a2.ap);
            jsonObject.addProperty("redstoneCount", (Number)a2.aq);
            jsonObject.addProperty("redstoneMinHeight", (Number)a2.ar);
            jsonObject.addProperty("redstoneMaxHeight", (Number)a2.as);
            jsonObject.addProperty("diamondSize", (Number)a2.at);
            jsonObject.addProperty("diamondCount", (Number)a2.au);
            jsonObject.addProperty("diamondMinHeight", (Number)a2.av);
            jsonObject.addProperty("diamondMaxHeight", (Number)a2.aw);
            jsonObject.addProperty("lapisSize", (Number)a2.ax);
            jsonObject.addProperty("lapisCount", (Number)a2.ay);
            jsonObject.addProperty("lapisCenterHeight", (Number)a2.az);
            jsonObject.addProperty("lapisSpread", (Number)a2.aA);
            return jsonObject;
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((a)object, type, jsonSerializationContext);
        }
    }

    public static class a {
        static final Gson a = new GsonBuilder().registerTypeAdapter(a.class, (Object)new b()).create();
        public float b = 684.412f;
        public float c = 684.412f;
        public float d = 512.0f;
        public float e = 512.0f;
        public float f = 200.0f;
        public float g = 200.0f;
        public float h = 0.5f;
        public float i = 80.0f;
        public float j = 160.0f;
        public float k = 80.0f;
        public float l = 8.5f;
        public float m = 12.0f;
        public float n = 1.0f;
        public float o = 0.0f;
        public float p = 1.0f;
        public float q = 0.0f;
        public int r = 63;
        public boolean s = true;
        public boolean t = true;
        public int u = 8;
        public boolean v = true;
        public boolean w = true;
        public boolean x = true;
        public boolean y = true;
        public boolean z = true;
        public boolean A = true;
        public boolean B = true;
        public int C = 4;
        public boolean D = true;
        public int E = 80;
        public boolean F = false;
        public int G = -1;
        public int H = 4;
        public int I = 4;
        public int J = 33;
        public int K = 10;
        public int L = 0;
        public int M = 256;
        public int N = 33;
        public int O = 8;
        public int P = 0;
        public int Q = 256;
        public int R = 33;
        public int S = 10;
        public int T = 0;
        public int U = 80;
        public int V = 33;
        public int W = 10;
        public int X = 0;
        public int Y = 80;
        public int Z = 33;
        public int aa = 10;
        public int ab = 0;
        public int ac = 80;
        public int ad = 17;
        public int ae = 20;
        public int af = 0;
        public int ag = 128;
        public int ah = 9;
        public int ai = 20;
        public int aj = 0;
        public int ak = 64;
        public int al = 9;
        public int am = 2;
        public int an = 0;
        public int ao = 32;
        public int ap = 8;
        public int aq = 8;
        public int ar = 0;
        public int as = 16;
        public int at = 8;
        public int au = 1;
        public int av = 0;
        public int aw = 16;
        public int ax = 7;
        public int ay = 1;
        public int az = 16;
        public int aA = 16;

        public static a a(String string) {
            if (string.length() == 0) {
                return new a();
            }
            try {
                return (a)a.fromJson(string, a.class);
            }
            catch (Exception exception) {
                return new a();
            }
        }

        public String toString() {
            return a.toJson((Object)this);
        }

        public a() {
            this.a();
        }

        public void a() {
            this.b = 684.412f;
            this.c = 684.412f;
            this.d = 512.0f;
            this.e = 512.0f;
            this.f = 200.0f;
            this.g = 200.0f;
            this.h = 0.5f;
            this.i = 80.0f;
            this.j = 160.0f;
            this.k = 80.0f;
            this.l = 8.5f;
            this.m = 12.0f;
            this.n = 1.0f;
            this.o = 0.0f;
            this.p = 1.0f;
            this.q = 0.0f;
            this.r = 63;
            this.s = true;
            this.t = true;
            this.u = 8;
            this.v = true;
            this.w = true;
            this.x = true;
            this.y = true;
            this.z = true;
            this.A = true;
            this.B = true;
            this.C = 4;
            this.D = true;
            this.E = 80;
            this.F = false;
            this.G = -1;
            this.H = 4;
            this.I = 4;
            this.J = 33;
            this.K = 10;
            this.L = 0;
            this.M = 256;
            this.N = 33;
            this.O = 8;
            this.P = 0;
            this.Q = 256;
            this.R = 33;
            this.S = 10;
            this.T = 0;
            this.U = 80;
            this.V = 33;
            this.W = 10;
            this.X = 0;
            this.Y = 80;
            this.Z = 33;
            this.aa = 10;
            this.ab = 0;
            this.ac = 80;
            this.ad = 17;
            this.ae = 20;
            this.af = 0;
            this.ag = 128;
            this.ah = 9;
            this.ai = 20;
            this.aj = 0;
            this.ak = 64;
            this.al = 9;
            this.am = 2;
            this.an = 0;
            this.ao = 32;
            this.ap = 8;
            this.aq = 8;
            this.ar = 0;
            this.as = 16;
            this.at = 8;
            this.au = 1;
            this.av = 0;
            this.aw = 16;
            this.ax = 7;
            this.ay = 1;
            this.az = 16;
            this.aA = 16;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            if (this.aa != a2.aa) {
                return false;
            }
            if (this.ac != a2.ac) {
                return false;
            }
            if (this.ab != a2.ab) {
                return false;
            }
            if (this.Z != a2.Z) {
                return false;
            }
            if (Float.compare(a2.l, this.l) != 0) {
                return false;
            }
            if (Float.compare(a2.o, this.o) != 0) {
                return false;
            }
            if (Float.compare(a2.n, this.n) != 0) {
                return false;
            }
            if (Float.compare(a2.q, this.q) != 0) {
                return false;
            }
            if (Float.compare(a2.p, this.p) != 0) {
                return false;
            }
            if (this.H != a2.H) {
                return false;
            }
            if (this.ae != a2.ae) {
                return false;
            }
            if (this.ag != a2.ag) {
                return false;
            }
            if (this.af != a2.af) {
                return false;
            }
            if (this.ad != a2.ad) {
                return false;
            }
            if (Float.compare(a2.b, this.b) != 0) {
                return false;
            }
            if (Float.compare(a2.h, this.h) != 0) {
                return false;
            }
            if (Float.compare(a2.f, this.f) != 0) {
                return false;
            }
            if (Float.compare(a2.g, this.g) != 0) {
                return false;
            }
            if (this.au != a2.au) {
                return false;
            }
            if (this.aw != a2.aw) {
                return false;
            }
            if (this.av != a2.av) {
                return false;
            }
            if (this.at != a2.at) {
                return false;
            }
            if (this.W != a2.W) {
                return false;
            }
            if (this.Y != a2.Y) {
                return false;
            }
            if (this.X != a2.X) {
                return false;
            }
            if (this.V != a2.V) {
                return false;
            }
            if (this.K != a2.K) {
                return false;
            }
            if (this.M != a2.M) {
                return false;
            }
            if (this.L != a2.L) {
                return false;
            }
            if (this.J != a2.J) {
                return false;
            }
            if (this.u != a2.u) {
                return false;
            }
            if (this.G != a2.G) {
                return false;
            }
            if (this.am != a2.am) {
                return false;
            }
            if (this.ao != a2.ao) {
                return false;
            }
            if (this.an != a2.an) {
                return false;
            }
            if (this.al != a2.al) {
                return false;
            }
            if (this.S != a2.S) {
                return false;
            }
            if (this.U != a2.U) {
                return false;
            }
            if (this.T != a2.T) {
                return false;
            }
            if (this.R != a2.R) {
                return false;
            }
            if (this.O != a2.O) {
                return false;
            }
            if (this.Q != a2.Q) {
                return false;
            }
            if (this.P != a2.P) {
                return false;
            }
            if (this.N != a2.N) {
                return false;
            }
            if (Float.compare(a2.c, this.c) != 0) {
                return false;
            }
            if (this.ai != a2.ai) {
                return false;
            }
            if (this.ak != a2.ak) {
                return false;
            }
            if (this.aj != a2.aj) {
                return false;
            }
            if (this.ah != a2.ah) {
                return false;
            }
            if (this.az != a2.az) {
                return false;
            }
            if (this.ay != a2.ay) {
                return false;
            }
            if (this.ax != a2.ax) {
                return false;
            }
            if (this.aA != a2.aA) {
                return false;
            }
            if (this.E != a2.E) {
                return false;
            }
            if (Float.compare(a2.e, this.e) != 0) {
                return false;
            }
            if (Float.compare(a2.i, this.i) != 0) {
                return false;
            }
            if (Float.compare(a2.j, this.j) != 0) {
                return false;
            }
            if (Float.compare(a2.k, this.k) != 0) {
                return false;
            }
            if (this.aq != a2.aq) {
                return false;
            }
            if (this.as != a2.as) {
                return false;
            }
            if (this.ar != a2.ar) {
                return false;
            }
            if (this.ap != a2.ap) {
                return false;
            }
            if (this.I != a2.I) {
                return false;
            }
            if (this.r != a2.r) {
                return false;
            }
            if (Float.compare(a2.m, this.m) != 0) {
                return false;
            }
            if (Float.compare(a2.d, this.d) != 0) {
                return false;
            }
            if (this.s != a2.s) {
                return false;
            }
            if (this.t != a2.t) {
                return false;
            }
            if (this.D != a2.D) {
                return false;
            }
            if (this.F != a2.F) {
                return false;
            }
            if (this.x != a2.x) {
                return false;
            }
            if (this.A != a2.A) {
                return false;
            }
            if (this.v != a2.v) {
                return false;
            }
            if (this.y != a2.y) {
                return false;
            }
            if (this.z != a2.z) {
                return false;
            }
            if (this.w != a2.w) {
                return false;
            }
            if (this.B != a2.B) {
                return false;
            }
            return this.C == a2.C;
        }

        public int hashCode() {
            int n2 = this.b != 0.0f ? Float.floatToIntBits(this.b) : 0;
            n2 = 31 * n2 + (this.c != 0.0f ? Float.floatToIntBits(this.c) : 0);
            n2 = 31 * n2 + (this.d != 0.0f ? Float.floatToIntBits(this.d) : 0);
            n2 = 31 * n2 + (this.e != 0.0f ? Float.floatToIntBits(this.e) : 0);
            n2 = 31 * n2 + (this.f != 0.0f ? Float.floatToIntBits(this.f) : 0);
            n2 = 31 * n2 + (this.g != 0.0f ? Float.floatToIntBits(this.g) : 0);
            n2 = 31 * n2 + (this.h != 0.0f ? Float.floatToIntBits(this.h) : 0);
            n2 = 31 * n2 + (this.i != 0.0f ? Float.floatToIntBits(this.i) : 0);
            n2 = 31 * n2 + (this.j != 0.0f ? Float.floatToIntBits(this.j) : 0);
            n2 = 31 * n2 + (this.k != 0.0f ? Float.floatToIntBits(this.k) : 0);
            n2 = 31 * n2 + (this.l != 0.0f ? Float.floatToIntBits(this.l) : 0);
            n2 = 31 * n2 + (this.m != 0.0f ? Float.floatToIntBits(this.m) : 0);
            n2 = 31 * n2 + (this.n != 0.0f ? Float.floatToIntBits(this.n) : 0);
            n2 = 31 * n2 + (this.o != 0.0f ? Float.floatToIntBits(this.o) : 0);
            n2 = 31 * n2 + (this.p != 0.0f ? Float.floatToIntBits(this.p) : 0);
            n2 = 31 * n2 + (this.q != 0.0f ? Float.floatToIntBits(this.q) : 0);
            n2 = 31 * n2 + this.r;
            n2 = 31 * n2 + (this.s ? 1 : 0);
            n2 = 31 * n2 + (this.t ? 1 : 0);
            n2 = 31 * n2 + this.u;
            n2 = 31 * n2 + (this.v ? 1 : 0);
            n2 = 31 * n2 + (this.w ? 1 : 0);
            n2 = 31 * n2 + (this.x ? 1 : 0);
            n2 = 31 * n2 + (this.y ? 1 : 0);
            n2 = 31 * n2 + (this.z ? 1 : 0);
            n2 = 31 * n2 + (this.A ? 1 : 0);
            n2 = 31 * n2 + (this.B ? 1 : 0);
            n2 = 31 * n2 + this.C;
            n2 = 31 * n2 + (this.D ? 1 : 0);
            n2 = 31 * n2 + this.E;
            n2 = 31 * n2 + (this.F ? 1 : 0);
            n2 = 31 * n2 + this.G;
            n2 = 31 * n2 + this.H;
            n2 = 31 * n2 + this.I;
            n2 = 31 * n2 + this.J;
            n2 = 31 * n2 + this.K;
            n2 = 31 * n2 + this.L;
            n2 = 31 * n2 + this.M;
            n2 = 31 * n2 + this.N;
            n2 = 31 * n2 + this.O;
            n2 = 31 * n2 + this.P;
            n2 = 31 * n2 + this.Q;
            n2 = 31 * n2 + this.R;
            n2 = 31 * n2 + this.S;
            n2 = 31 * n2 + this.T;
            n2 = 31 * n2 + this.U;
            n2 = 31 * n2 + this.V;
            n2 = 31 * n2 + this.W;
            n2 = 31 * n2 + this.X;
            n2 = 31 * n2 + this.Y;
            n2 = 31 * n2 + this.Z;
            n2 = 31 * n2 + this.aa;
            n2 = 31 * n2 + this.ab;
            n2 = 31 * n2 + this.ac;
            n2 = 31 * n2 + this.ad;
            n2 = 31 * n2 + this.ae;
            n2 = 31 * n2 + this.af;
            n2 = 31 * n2 + this.ag;
            n2 = 31 * n2 + this.ah;
            n2 = 31 * n2 + this.ai;
            n2 = 31 * n2 + this.aj;
            n2 = 31 * n2 + this.ak;
            n2 = 31 * n2 + this.al;
            n2 = 31 * n2 + this.am;
            n2 = 31 * n2 + this.an;
            n2 = 31 * n2 + this.ao;
            n2 = 31 * n2 + this.ap;
            n2 = 31 * n2 + this.aq;
            n2 = 31 * n2 + this.ar;
            n2 = 31 * n2 + this.as;
            n2 = 31 * n2 + this.at;
            n2 = 31 * n2 + this.au;
            n2 = 31 * n2 + this.av;
            n2 = 31 * n2 + this.aw;
            n2 = 31 * n2 + this.ax;
            n2 = 31 * n2 + this.ay;
            n2 = 31 * n2 + this.az;
            n2 = 31 * n2 + this.aA;
            return n2;
        }

        public ant b() {
            return new ant(this);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ady
 *  ant$a
 *  avx
 *  avx$a
 *  awb
 *  awg
 *  awg$a
 *  awg$b
 *  awg$c
 *  awg$d
 *  awg$e
 *  awg$f
 *  awg$g
 *  axb
 *  axc
 *  bms
 *  bnq
 *  com.google.common.base.Predicate
 *  com.google.common.primitives.Floats
 *  ns
 */
import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;
import java.util.Random;

public class axd
extends axu
implements avx.a,
awg.b {
    private axb i;
    protected String a = "Customize World Settings";
    protected String f = "Page 1 of 3";
    protected String g = "Basic Settings";
    protected String[] h = new String[4];
    private awg r;
    private avs s;
    private avs t;
    private avs u;
    private avs v;
    private avs w;
    private avs x;
    private avs y;
    private avs z;
    private boolean A = false;
    private int B = 0;
    private boolean C = false;
    private Predicate<String> D = new Predicate<String>(){

        public boolean a(String string) {
            Float f2 = Floats.tryParse((String)string);
            return string.length() == 0 || f2 != null && Floats.isFinite((float)f2.floatValue()) && f2.floatValue() >= 0.0f;
        }

        public /* synthetic */ boolean apply(Object object) {
            return this.a((String)object);
        }
    };
    private ant.a E = new ant.a();
    private ant.a F;
    private Random G = new Random();

    public axd(axu axu2, String string) {
        this.i = (axb)axu2;
        this.a(string);
    }

    @Override
    public void b() {
        int n2 = 0;
        int n3 = 0;
        if (this.r != null) {
            n2 = this.r.e();
            n3 = this.r.n();
        }
        this.a = bnq.a((String)"options.customizeTitle", (Object[])new Object[0]);
        this.n.clear();
        this.v = new avs(302, 20, 5, 80, 20, bnq.a((String)"createWorld.customize.custom.prev", (Object[])new Object[0]));
        this.n.add(this.v);
        this.w = new avs(303, this.l - 100, 5, 80, 20, bnq.a((String)"createWorld.customize.custom.next", (Object[])new Object[0]));
        this.n.add(this.w);
        this.u = new avs(304, this.l / 2 - 187, this.m - 27, 90, 20, bnq.a((String)"createWorld.customize.custom.defaults", (Object[])new Object[0]));
        this.n.add(this.u);
        this.t = new avs(301, this.l / 2 - 92, this.m - 27, 90, 20, bnq.a((String)"createWorld.customize.custom.randomize", (Object[])new Object[0]));
        this.n.add(this.t);
        this.z = new avs(305, this.l / 2 + 3, this.m - 27, 90, 20, bnq.a((String)"createWorld.customize.custom.presets", (Object[])new Object[0]));
        this.n.add(this.z);
        this.s = new avs(300, this.l / 2 + 98, this.m - 27, 90, 20, bnq.a((String)"gui.done", (Object[])new Object[0]));
        this.n.add(this.s);
        this.u.l = this.A;
        this.x = new avs(306, this.l / 2 - 55, 160, 50, 20, bnq.a((String)"gui.yes", (Object[])new Object[0]));
        this.x.m = false;
        this.n.add(this.x);
        this.y = new avs(307, this.l / 2 + 5, 160, 50, 20, bnq.a((String)"gui.no", (Object[])new Object[0]));
        this.y.m = false;
        this.n.add(this.y);
        if (this.B != 0) {
            this.x.m = true;
            this.y.m = true;
        }
        this.f();
        if (n2 != 0) {
            this.r.c(n2);
            this.r.h(n3);
            this.i();
        }
    }

    @Override
    public void k() {
        super.k();
        this.r.p();
    }

    private void f() {
        awg.f[] fArray = new awg.f[]{new awg.g(160, bnq.a((String)"createWorld.customize.custom.seaLevel", (Object[])new Object[0]), true, (avx.a)this, 1.0f, 255.0f, (float)this.F.r), new awg.a(148, bnq.a((String)"createWorld.customize.custom.useCaves", (Object[])new Object[0]), true, this.F.s), new awg.a(150, bnq.a((String)"createWorld.customize.custom.useStrongholds", (Object[])new Object[0]), true, this.F.v), new awg.a(151, bnq.a((String)"createWorld.customize.custom.useVillages", (Object[])new Object[0]), true, this.F.w), new awg.a(152, bnq.a((String)"createWorld.customize.custom.useMineShafts", (Object[])new Object[0]), true, this.F.x), new awg.a(153, bnq.a((String)"createWorld.customize.custom.useTemples", (Object[])new Object[0]), true, this.F.y), new awg.a(210, bnq.a((String)"createWorld.customize.custom.useMonuments", (Object[])new Object[0]), true, this.F.z), new awg.a(154, bnq.a((String)"createWorld.customize.custom.useRavines", (Object[])new Object[0]), true, this.F.A), new awg.a(149, bnq.a((String)"createWorld.customize.custom.useDungeons", (Object[])new Object[0]), true, this.F.t), new awg.g(157, bnq.a((String)"createWorld.customize.custom.dungeonChance", (Object[])new Object[0]), true, (avx.a)this, 1.0f, 100.0f, (float)this.F.u), new awg.a(155, bnq.a((String)"createWorld.customize.custom.useWaterLakes", (Object[])new Object[0]), true, this.F.B), new awg.g(158, bnq.a((String)"createWorld.customize.custom.waterLakeChance", (Object[])new Object[0]), true, (avx.a)this, 1.0f, 100.0f, (float)this.F.C), new awg.a(156, bnq.a((String)"createWorld.customize.custom.useLavaLakes", (Object[])new Object[0]), true, this.F.D), new awg.g(159, bnq.a((String)"createWorld.customize.custom.lavaLakeChance", (Object[])new Object[0]), true, (avx.a)this, 10.0f, 100.0f, (float)this.F.E), new awg.a(161, bnq.a((String)"createWorld.customize.custom.useLavaOceans", (Object[])new Object[0]), true, this.F.F), new awg.g(162, bnq.a((String)"createWorld.customize.custom.fixedBiome", (Object[])new Object[0]), true, (avx.a)this, -1.0f, 37.0f, (float)this.F.G), new awg.g(163, bnq.a((String)"createWorld.customize.custom.biomeSize", (Object[])new Object[0]), true, (avx.a)this, 1.0f, 8.0f, (float)this.F.H), new awg.g(164, bnq.a((String)"createWorld.customize.custom.riverSize", (Object[])new Object[0]), true, (avx.a)this, 1.0f, 5.0f, (float)this.F.I)};
        awg.f[] fArray2 = new awg.f[]{new awg.e(416, bnq.a((String)"tile.dirt.name", (Object[])new Object[0]), false), null, new awg.g(165, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.J), new awg.g(166, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.K), new awg.g(167, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.L), new awg.g(168, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.M), new awg.e(417, bnq.a((String)"tile.gravel.name", (Object[])new Object[0]), false), null, new awg.g(169, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.N), new awg.g(170, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.O), new awg.g(171, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.P), new awg.g(172, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.Q), new awg.e(418, bnq.a((String)"tile.stone.granite.name", (Object[])new Object[0]), false), null, new awg.g(173, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.R), new awg.g(174, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.S), new awg.g(175, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.T), new awg.g(176, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.U), new awg.e(419, bnq.a((String)"tile.stone.diorite.name", (Object[])new Object[0]), false), null, new awg.g(177, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.V), new awg.g(178, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.W), new awg.g(179, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.X), new awg.g(180, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.Y), new awg.e(420, bnq.a((String)"tile.stone.andesite.name", (Object[])new Object[0]), false), null, new awg.g(181, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.Z), new awg.g(182, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.aa), new awg.g(183, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.ab), new awg.g(184, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.ac), new awg.e(421, bnq.a((String)"tile.oreCoal.name", (Object[])new Object[0]), false), null, new awg.g(185, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.ad), new awg.g(186, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.ae), new awg.g(187, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.af), new awg.g(189, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.ag), new awg.e(422, bnq.a((String)"tile.oreIron.name", (Object[])new Object[0]), false), null, new awg.g(190, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.ah), new awg.g(191, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.ai), new awg.g(192, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.aj), new awg.g(193, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.ak), new awg.e(423, bnq.a((String)"tile.oreGold.name", (Object[])new Object[0]), false), null, new awg.g(194, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.al), new awg.g(195, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.am), new awg.g(196, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.an), new awg.g(197, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.ao), new awg.e(424, bnq.a((String)"tile.oreRedstone.name", (Object[])new Object[0]), false), null, new awg.g(198, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.ap), new awg.g(199, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.aq), new awg.g(200, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.ar), new awg.g(201, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.as), new awg.e(425, bnq.a((String)"tile.oreDiamond.name", (Object[])new Object[0]), false), null, new awg.g(202, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.at), new awg.g(203, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.au), new awg.g(204, bnq.a((String)"createWorld.customize.custom.minHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.av), new awg.g(205, bnq.a((String)"createWorld.customize.custom.maxHeight", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.aw), new awg.e(426, bnq.a((String)"tile.oreLapis.name", (Object[])new Object[0]), false), null, new awg.g(206, bnq.a((String)"createWorld.customize.custom.size", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 50.0f, (float)this.F.ax), new awg.g(207, bnq.a((String)"createWorld.customize.custom.count", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 40.0f, (float)this.F.ay), new awg.g(208, bnq.a((String)"createWorld.customize.custom.center", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.az), new awg.g(209, bnq.a((String)"createWorld.customize.custom.spread", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 255.0f, (float)this.F.aA)};
        awg.f[] fArray3 = new awg.f[]{new awg.g(100, bnq.a((String)"createWorld.customize.custom.mainNoiseScaleX", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 5000.0f, this.F.i), new awg.g(101, bnq.a((String)"createWorld.customize.custom.mainNoiseScaleY", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 5000.0f, this.F.j), new awg.g(102, bnq.a((String)"createWorld.customize.custom.mainNoiseScaleZ", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 5000.0f, this.F.k), new awg.g(103, bnq.a((String)"createWorld.customize.custom.depthNoiseScaleX", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 2000.0f, this.F.f), new awg.g(104, bnq.a((String)"createWorld.customize.custom.depthNoiseScaleZ", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 2000.0f, this.F.g), new awg.g(105, bnq.a((String)"createWorld.customize.custom.depthNoiseScaleExponent", (Object[])new Object[0]), false, (avx.a)this, 0.01f, 20.0f, this.F.h), new awg.g(106, bnq.a((String)"createWorld.customize.custom.baseSize", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 25.0f, this.F.l), new awg.g(107, bnq.a((String)"createWorld.customize.custom.coordinateScale", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 6000.0f, this.F.b), new awg.g(108, bnq.a((String)"createWorld.customize.custom.heightScale", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 6000.0f, this.F.c), new awg.g(109, bnq.a((String)"createWorld.customize.custom.stretchY", (Object[])new Object[0]), false, (avx.a)this, 0.01f, 50.0f, this.F.m), new awg.g(110, bnq.a((String)"createWorld.customize.custom.upperLimitScale", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 5000.0f, this.F.d), new awg.g(111, bnq.a((String)"createWorld.customize.custom.lowerLimitScale", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 5000.0f, this.F.e), new awg.g(112, bnq.a((String)"createWorld.customize.custom.biomeDepthWeight", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 20.0f, this.F.n), new awg.g(113, bnq.a((String)"createWorld.customize.custom.biomeDepthOffset", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 20.0f, this.F.o), new awg.g(114, bnq.a((String)"createWorld.customize.custom.biomeScaleWeight", (Object[])new Object[0]), false, (avx.a)this, 1.0f, 20.0f, this.F.p), new awg.g(115, bnq.a((String)"createWorld.customize.custom.biomeScaleOffset", (Object[])new Object[0]), false, (avx.a)this, 0.0f, 20.0f, this.F.q)};
        awg.f[] fArray4 = new awg.f[]{new awg.e(400, bnq.a((String)"createWorld.customize.custom.mainNoiseScaleX", (Object[])new Object[0]) + ":", false), new awg.c(132, String.format("%5.3f", Float.valueOf(this.F.i)), false, this.D), new awg.e(401, bnq.a((String)"createWorld.customize.custom.mainNoiseScaleY", (Object[])new Object[0]) + ":", false), new awg.c(133, String.format("%5.3f", Float.valueOf(this.F.j)), false, this.D), new awg.e(402, bnq.a((String)"createWorld.customize.custom.mainNoiseScaleZ", (Object[])new Object[0]) + ":", false), new awg.c(134, String.format("%5.3f", Float.valueOf(this.F.k)), false, this.D), new awg.e(403, bnq.a((String)"createWorld.customize.custom.depthNoiseScaleX", (Object[])new Object[0]) + ":", false), new awg.c(135, String.format("%5.3f", Float.valueOf(this.F.f)), false, this.D), new awg.e(404, bnq.a((String)"createWorld.customize.custom.depthNoiseScaleZ", (Object[])new Object[0]) + ":", false), new awg.c(136, String.format("%5.3f", Float.valueOf(this.F.g)), false, this.D), new awg.e(405, bnq.a((String)"createWorld.customize.custom.depthNoiseScaleExponent", (Object[])new Object[0]) + ":", false), new awg.c(137, String.format("%2.3f", Float.valueOf(this.F.h)), false, this.D), new awg.e(406, bnq.a((String)"createWorld.customize.custom.baseSize", (Object[])new Object[0]) + ":", false), new awg.c(138, String.format("%2.3f", Float.valueOf(this.F.l)), false, this.D), new awg.e(407, bnq.a((String)"createWorld.customize.custom.coordinateScale", (Object[])new Object[0]) + ":", false), new awg.c(139, String.format("%5.3f", Float.valueOf(this.F.b)), false, this.D), new awg.e(408, bnq.a((String)"createWorld.customize.custom.heightScale", (Object[])new Object[0]) + ":", false), new awg.c(140, String.format("%5.3f", Float.valueOf(this.F.c)), false, this.D), new awg.e(409, bnq.a((String)"createWorld.customize.custom.stretchY", (Object[])new Object[0]) + ":", false), new awg.c(141, String.format("%2.3f", Float.valueOf(this.F.m)), false, this.D), new awg.e(410, bnq.a((String)"createWorld.customize.custom.upperLimitScale", (Object[])new Object[0]) + ":", false), new awg.c(142, String.format("%5.3f", Float.valueOf(this.F.d)), false, this.D), new awg.e(411, bnq.a((String)"createWorld.customize.custom.lowerLimitScale", (Object[])new Object[0]) + ":", false), new awg.c(143, String.format("%5.3f", Float.valueOf(this.F.e)), false, this.D), new awg.e(412, bnq.a((String)"createWorld.customize.custom.biomeDepthWeight", (Object[])new Object[0]) + ":", false), new awg.c(144, String.format("%2.3f", Float.valueOf(this.F.n)), false, this.D), new awg.e(413, bnq.a((String)"createWorld.customize.custom.biomeDepthOffset", (Object[])new Object[0]) + ":", false), new awg.c(145, String.format("%2.3f", Float.valueOf(this.F.o)), false, this.D), new awg.e(414, bnq.a((String)"createWorld.customize.custom.biomeScaleWeight", (Object[])new Object[0]) + ":", false), new awg.c(146, String.format("%2.3f", Float.valueOf(this.F.p)), false, this.D), new awg.e(415, bnq.a((String)"createWorld.customize.custom.biomeScaleOffset", (Object[])new Object[0]) + ":", false), new awg.c(147, String.format("%2.3f", Float.valueOf(this.F.q)), false, this.D)};
        this.r = new awg(this.j, this.l, this.m, 32, this.m - 32, 25, (awg.b)this, (awg.f[][])new awg.f[][]{fArray, fArray2, fArray3, fArray4});
        for (int i2 = 0; i2 < 4; ++i2) {
            this.h[i2] = bnq.a((String)("createWorld.customize.custom.page" + i2), (Object[])new Object[0]);
        }
        this.i();
    }

    public String a() {
        return this.F.toString().replace("\n", "");
    }

    public void a(String string) {
        this.F = string != null && string.length() != 0 ? ant.a.a((String)string) : new ant.a();
    }

    public void a(int n2, String string) {
        float f2 = 0.0f;
        try {
            f2 = Float.parseFloat(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        float f3 = 0.0f;
        switch (n2) {
            case 132: {
                f3 = this.F.i = ns.a((float)f2, (float)1.0f, (float)5000.0f);
                break;
            }
            case 133: {
                f3 = this.F.j = ns.a((float)f2, (float)1.0f, (float)5000.0f);
                break;
            }
            case 134: {
                f3 = this.F.k = ns.a((float)f2, (float)1.0f, (float)5000.0f);
                break;
            }
            case 135: {
                f3 = this.F.f = ns.a((float)f2, (float)1.0f, (float)2000.0f);
                break;
            }
            case 136: {
                f3 = this.F.g = ns.a((float)f2, (float)1.0f, (float)2000.0f);
                break;
            }
            case 137: {
                f3 = this.F.h = ns.a((float)f2, (float)0.01f, (float)20.0f);
                break;
            }
            case 138: {
                f3 = this.F.l = ns.a((float)f2, (float)1.0f, (float)25.0f);
                break;
            }
            case 139: {
                f3 = this.F.b = ns.a((float)f2, (float)1.0f, (float)6000.0f);
                break;
            }
            case 140: {
                f3 = this.F.c = ns.a((float)f2, (float)1.0f, (float)6000.0f);
                break;
            }
            case 141: {
                f3 = this.F.m = ns.a((float)f2, (float)0.01f, (float)50.0f);
                break;
            }
            case 142: {
                f3 = this.F.d = ns.a((float)f2, (float)1.0f, (float)5000.0f);
                break;
            }
            case 143: {
                f3 = this.F.e = ns.a((float)f2, (float)1.0f, (float)5000.0f);
                break;
            }
            case 144: {
                f3 = this.F.n = ns.a((float)f2, (float)1.0f, (float)20.0f);
                break;
            }
            case 145: {
                f3 = this.F.o = ns.a((float)f2, (float)0.0f, (float)20.0f);
                break;
            }
            case 146: {
                f3 = this.F.p = ns.a((float)f2, (float)1.0f, (float)20.0f);
                break;
            }
            case 147: {
                f3 = this.F.q = ns.a((float)f2, (float)0.0f, (float)20.0f);
            }
        }
        if (f3 != f2 && f2 != 0.0f) {
            ((avw)this.r.d(n2)).a(this.b(n2, f3));
        }
        ((avx)this.r.d(n2 - 132 + 100)).a(f3, false);
        if (!this.F.equals((Object)this.E)) {
            this.a(true);
        }
    }

    private void a(boolean bl2) {
        this.A = bl2;
        this.u.l = bl2;
    }

    public String a(int n2, String string, float f2) {
        return string + ": " + this.b(n2, f2);
    }

    private String b(int n2, float f2) {
        switch (n2) {
            case 100: 
            case 101: 
            case 102: 
            case 103: 
            case 104: 
            case 107: 
            case 108: 
            case 110: 
            case 111: 
            case 132: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 139: 
            case 140: 
            case 142: 
            case 143: {
                return String.format("%5.3f", Float.valueOf(f2));
            }
            case 105: 
            case 106: 
            case 109: 
            case 112: 
            case 113: 
            case 114: 
            case 115: 
            case 137: 
            case 138: 
            case 141: 
            case 144: 
            case 145: 
            case 146: 
            case 147: {
                return String.format("%2.3f", Float.valueOf(f2));
            }
            default: {
                return String.format("%d", (int)f2);
            }
            case 162: 
        }
        if (f2 < 0.0f) {
            return bnq.a((String)"gui.all", (Object[])new Object[0]);
        }
        if ((int)f2 >= ady.x.az) {
            ady ady2 = ady.n()[(int)f2 + 2];
            return ady2 != null ? ady2.ah : "?";
        }
        ady ady3 = ady.n()[(int)f2];
        return ady3 != null ? ady3.ah : "?";
    }

    public void a(int n2, boolean bl2) {
        switch (n2) {
            case 148: {
                this.F.s = bl2;
                break;
            }
            case 149: {
                this.F.t = bl2;
                break;
            }
            case 150: {
                this.F.v = bl2;
                break;
            }
            case 151: {
                this.F.w = bl2;
                break;
            }
            case 152: {
                this.F.x = bl2;
                break;
            }
            case 153: {
                this.F.y = bl2;
                break;
            }
            case 154: {
                this.F.A = bl2;
                break;
            }
            case 155: {
                this.F.B = bl2;
                break;
            }
            case 156: {
                this.F.D = bl2;
                break;
            }
            case 161: {
                this.F.F = bl2;
                break;
            }
            case 210: {
                this.F.z = bl2;
            }
        }
        if (!this.F.equals((Object)this.E)) {
            this.a(true);
        }
    }

    public void a(int n2, float f2) {
        avp avp2;
        switch (n2) {
            case 100: {
                this.F.i = f2;
                break;
            }
            case 101: {
                this.F.j = f2;
                break;
            }
            case 102: {
                this.F.k = f2;
                break;
            }
            case 103: {
                this.F.f = f2;
                break;
            }
            case 104: {
                this.F.g = f2;
                break;
            }
            case 105: {
                this.F.h = f2;
                break;
            }
            case 106: {
                this.F.l = f2;
                break;
            }
            case 107: {
                this.F.b = f2;
                break;
            }
            case 108: {
                this.F.c = f2;
                break;
            }
            case 109: {
                this.F.m = f2;
                break;
            }
            case 110: {
                this.F.d = f2;
                break;
            }
            case 111: {
                this.F.e = f2;
                break;
            }
            case 112: {
                this.F.n = f2;
                break;
            }
            case 113: {
                this.F.o = f2;
                break;
            }
            case 114: {
                this.F.p = f2;
                break;
            }
            case 115: {
                this.F.q = f2;
            }
            default: {
                break;
            }
            case 157: {
                this.F.u = (int)f2;
                break;
            }
            case 158: {
                this.F.C = (int)f2;
                break;
            }
            case 159: {
                this.F.E = (int)f2;
                break;
            }
            case 160: {
                this.F.r = (int)f2;
                break;
            }
            case 162: {
                this.F.G = (int)f2;
                break;
            }
            case 163: {
                this.F.H = (int)f2;
                break;
            }
            case 164: {
                this.F.I = (int)f2;
                break;
            }
            case 165: {
                this.F.J = (int)f2;
                break;
            }
            case 166: {
                this.F.K = (int)f2;
                break;
            }
            case 167: {
                this.F.L = (int)f2;
                break;
            }
            case 168: {
                this.F.M = (int)f2;
                break;
            }
            case 169: {
                this.F.N = (int)f2;
                break;
            }
            case 170: {
                this.F.O = (int)f2;
                break;
            }
            case 171: {
                this.F.P = (int)f2;
                break;
            }
            case 172: {
                this.F.Q = (int)f2;
                break;
            }
            case 173: {
                this.F.R = (int)f2;
                break;
            }
            case 174: {
                this.F.S = (int)f2;
                break;
            }
            case 175: {
                this.F.T = (int)f2;
                break;
            }
            case 176: {
                this.F.U = (int)f2;
                break;
            }
            case 177: {
                this.F.V = (int)f2;
                break;
            }
            case 178: {
                this.F.W = (int)f2;
                break;
            }
            case 179: {
                this.F.X = (int)f2;
                break;
            }
            case 180: {
                this.F.Y = (int)f2;
                break;
            }
            case 181: {
                this.F.Z = (int)f2;
                break;
            }
            case 182: {
                this.F.aa = (int)f2;
                break;
            }
            case 183: {
                this.F.ab = (int)f2;
                break;
            }
            case 184: {
                this.F.ac = (int)f2;
                break;
            }
            case 185: {
                this.F.ad = (int)f2;
                break;
            }
            case 186: {
                this.F.ae = (int)f2;
                break;
            }
            case 187: {
                this.F.af = (int)f2;
                break;
            }
            case 189: {
                this.F.ag = (int)f2;
                break;
            }
            case 190: {
                this.F.ah = (int)f2;
                break;
            }
            case 191: {
                this.F.ai = (int)f2;
                break;
            }
            case 192: {
                this.F.aj = (int)f2;
                break;
            }
            case 193: {
                this.F.ak = (int)f2;
                break;
            }
            case 194: {
                this.F.al = (int)f2;
                break;
            }
            case 195: {
                this.F.am = (int)f2;
                break;
            }
            case 196: {
                this.F.an = (int)f2;
                break;
            }
            case 197: {
                this.F.ao = (int)f2;
                break;
            }
            case 198: {
                this.F.ap = (int)f2;
                break;
            }
            case 199: {
                this.F.aq = (int)f2;
                break;
            }
            case 200: {
                this.F.ar = (int)f2;
                break;
            }
            case 201: {
                this.F.as = (int)f2;
                break;
            }
            case 202: {
                this.F.at = (int)f2;
                break;
            }
            case 203: {
                this.F.au = (int)f2;
                break;
            }
            case 204: {
                this.F.av = (int)f2;
                break;
            }
            case 205: {
                this.F.aw = (int)f2;
                break;
            }
            case 206: {
                this.F.ax = (int)f2;
                break;
            }
            case 207: {
                this.F.ay = (int)f2;
                break;
            }
            case 208: {
                this.F.az = (int)f2;
                break;
            }
            case 209: {
                this.F.aA = (int)f2;
            }
        }
        if (n2 >= 100 && n2 < 116 && (avp2 = this.r.d(n2 - 100 + 132)) != null) {
            ((avw)avp2).a(this.b(n2, f2));
        }
        if (!this.F.equals((Object)this.E)) {
            this.a(true);
        }
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l) {
            switch (avs2.k) {
                case 300: {
                    this.i.a = this.F.toString();
                    this.j.a((axu)this.i);
                    break;
                }
                case 301: {
                    for (int i2 = 0; i2 < this.r.b(); ++i2) {
                        avp avp2;
                        awg.d d2 = this.r.e(i2);
                        avp avp3 = d2.a();
                        if (avp3 instanceof avs) {
                            avp2 = (avs)avp3;
                            if (avp2 instanceof avx) {
                                float f2 = ((avx)avp2).d() * (0.75f + this.G.nextFloat() * 0.5f) + (this.G.nextFloat() * 0.1f - 0.05f);
                                ((avx)avp2).a(ns.a((float)f2, (float)0.0f, (float)1.0f));
                            } else if (avp2 instanceof awb) {
                                ((awb)avp2).b(this.G.nextBoolean());
                            }
                        }
                        if (!((avp2 = d2.b()) instanceof avs)) continue;
                        avp avp4 = avp2;
                        if (avp4 instanceof avx) {
                            float f3 = ((avx)avp4).d() * (0.75f + this.G.nextFloat() * 0.5f) + (this.G.nextFloat() * 0.1f - 0.05f);
                            ((avx)avp4).a(ns.a((float)f3, (float)0.0f, (float)1.0f));
                            continue;
                        }
                        if (!(avp4 instanceof awb)) continue;
                        ((awb)avp4).b(this.G.nextBoolean());
                    }
                    return;
                }
                case 302: {
                    this.r.h();
                    this.i();
                    break;
                }
                case 303: {
                    this.r.i();
                    this.i();
                    break;
                }
                case 304: {
                    if (!this.A) break;
                    this.b(304);
                    break;
                }
                case 305: {
                    this.j.a((axu)new axc(this));
                    break;
                }
                case 306: {
                    this.h();
                    break;
                }
                case 307: {
                    this.B = 0;
                    this.h();
                }
            }
        }
    }

    private void g() {
        this.F.a();
        this.f();
        this.a(false);
    }

    private void b(int n2) {
        this.B = n2;
        this.b(true);
    }

    private void h() {
        switch (this.B) {
            case 300: {
                this.a((avs)((awb)this.r.d(300)));
                break;
            }
            case 304: {
                this.g();
            }
        }
        this.B = 0;
        this.C = true;
        this.b(false);
    }

    private void b(boolean bl2) {
        this.x.m = bl2;
        this.y.m = bl2;
        this.t.l = !bl2;
        this.s.l = !bl2;
        this.v.l = !bl2;
        this.w.l = !bl2;
        this.u.l = this.A && !bl2;
        this.z.l = !bl2;
        this.r.a(!bl2);
    }

    private void i() {
        this.v.l = this.r.e() != 0;
        this.w.l = this.r.e() != this.r.f() - 1;
        this.f = bnq.a((String)"book.pageIndicator", (Object[])new Object[]{this.r.e() + 1, this.r.f()});
        this.g = this.h[this.r.e()];
        this.t.l = this.r.e() != this.r.f() - 1;
    }

    @Override
    protected void a(char c2, int n2) {
        super.a(c2, n2);
        if (this.B == 0) {
            switch (n2) {
                case 200: {
                    this.a(1.0f);
                    break;
                }
                case 208: {
                    this.a(-1.0f);
                    break;
                }
                default: {
                    this.r.a(c2, n2);
                }
            }
        }
    }

    private void a(float f2) {
        avp avp2 = this.r.g();
        if (avp2 instanceof avw) {
            avw avw2;
            Float f3;
            float f4 = f2;
            if (axu.r()) {
                f4 = f2 * 0.1f;
                if (axu.q()) {
                    f4 *= 0.1f;
                }
            } else if (axu.q()) {
                f4 = f2 * 10.0f;
                if (axu.s()) {
                    f4 *= 10.0f;
                }
            }
            if ((f3 = Floats.tryParse((String)(avw2 = (avw)avp2).b())) != null) {
                f3 = Float.valueOf(f3.floatValue() + f4);
                int n2 = avw2.d();
                String string = this.b(avw2.d(), f3.floatValue());
                avw2.a(string);
                this.a(n2, string);
            }
        }
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        if (this.B == 0 && !this.C) {
            this.r.b(n2, n3, n4);
        }
    }

    @Override
    protected void b(int n2, int n3, int n4) {
        super.b(n2, n3, n4);
        if (this.C) {
            this.C = false;
        } else if (this.B == 0) {
            this.r.c(n2, n3, n4);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        this.c();
        this.r.a(n2, n3, f2);
        this.a(this.q, this.a, this.l / 2, 2, 0xFFFFFF);
        this.a(this.q, this.f, this.l / 2, 12, 0xFFFFFF);
        this.a(this.q, this.g, this.l / 2, 22, 0xFFFFFF);
        super.a(n2, n3, f2);
        if (this.B != 0) {
            axd.a(0, 0, this.l, this.m, Integer.MIN_VALUE);
            this.a(this.l / 2 - 91, this.l / 2 + 90, 99, -2039584);
            this.a(this.l / 2 - 91, this.l / 2 + 90, 185, -6250336);
            this.b(this.l / 2 - 91, 99, 185, -2039584);
            this.b(this.l / 2 + 90, 99, 185, -6250336);
            float f3 = 85.0f;
            float f4 = 180.0f;
            bfl.f();
            bfl.n();
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            this.j.P().a(b);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            float f5 = 32.0f;
            bfd2.a(7, bms.i);
            bfd2.b((double)(this.l / 2 - 90), 185.0, 0.0).a(0.0, 2.65625).b(64, 64, 64, 64).d();
            bfd2.b((double)(this.l / 2 + 90), 185.0, 0.0).a(5.625, 2.65625).b(64, 64, 64, 64).d();
            bfd2.b((double)(this.l / 2 + 90), 100.0, 0.0).a(5.625, 0.0).b(64, 64, 64, 64).d();
            bfd2.b((double)(this.l / 2 - 90), 100.0, 0.0).a(0.0, 0.0).b(64, 64, 64, 64).d();
            bfx2.b();
            this.a(this.q, bnq.a((String)"createWorld.customize.custom.confirmTitle", (Object[])new Object[0]), this.l / 2, 105, 0xFFFFFF);
            this.a(this.q, bnq.a((String)"createWorld.customize.custom.confirm1", (Object[])new Object[0]), this.l / 2, 125, 0xFFFFFF);
            this.a(this.q, bnq.a((String)"createWorld.customize.custom.confirm2", (Object[])new Object[0]), this.l / 2, 135, 0xFFFFFF);
            this.x.a(this.j, n2, n3);
            this.y.a(this.j, n2, n3);
        }
    }
}


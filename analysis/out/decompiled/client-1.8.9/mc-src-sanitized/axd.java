import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;
import java.util.Random;

public class axd extends axu implements avx.a, awg.b {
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
   private Predicate<String> D = new Predicate<String>() {
      public boolean a(String var1) {
         Float snowman = Floats.tryParse(snowman);
         return snowman.length() == 0 || snowman != null && Floats.isFinite(snowman) && snowman >= 0.0F;
      }
   };
   private ant.a E = new ant.a();
   private ant.a F;
   private Random G = new Random();

   public axd(axu var1, String var2) {
      this.i = (axb)snowman;
      this.a(snowman);
   }

   @Override
   public void b() {
      int snowman = 0;
      int snowmanx = 0;
      if (this.r != null) {
         snowman = this.r.e();
         snowmanx = this.r.n();
      }

      this.a = bnq.a("options.customizeTitle");
      this.n.clear();
      this.n.add(this.v = new avs(302, 20, 5, 80, 20, bnq.a("createWorld.customize.custom.prev")));
      this.n.add(this.w = new avs(303, this.l - 100, 5, 80, 20, bnq.a("createWorld.customize.custom.next")));
      this.n.add(this.u = new avs(304, this.l / 2 - 187, this.m - 27, 90, 20, bnq.a("createWorld.customize.custom.defaults")));
      this.n.add(this.t = new avs(301, this.l / 2 - 92, this.m - 27, 90, 20, bnq.a("createWorld.customize.custom.randomize")));
      this.n.add(this.z = new avs(305, this.l / 2 + 3, this.m - 27, 90, 20, bnq.a("createWorld.customize.custom.presets")));
      this.n.add(this.s = new avs(300, this.l / 2 + 98, this.m - 27, 90, 20, bnq.a("gui.done")));
      this.u.l = this.A;
      this.x = new avs(306, this.l / 2 - 55, 160, 50, 20, bnq.a("gui.yes"));
      this.x.m = false;
      this.n.add(this.x);
      this.y = new avs(307, this.l / 2 + 5, 160, 50, 20, bnq.a("gui.no"));
      this.y.m = false;
      this.n.add(this.y);
      if (this.B != 0) {
         this.x.m = true;
         this.y.m = true;
      }

      this.f();
      if (snowman != 0) {
         this.r.c(snowman);
         this.r.h(snowmanx);
         this.i();
      }
   }

   @Override
   public void k() {
      super.k();
      this.r.p();
   }

   private void f() {
      awg.f[] snowman = new awg.f[]{
         new awg.g(160, bnq.a("createWorld.customize.custom.seaLevel"), true, this, 1.0F, 255.0F, this.F.r),
         new awg.a(148, bnq.a("createWorld.customize.custom.useCaves"), true, this.F.s),
         new awg.a(150, bnq.a("createWorld.customize.custom.useStrongholds"), true, this.F.v),
         new awg.a(151, bnq.a("createWorld.customize.custom.useVillages"), true, this.F.w),
         new awg.a(152, bnq.a("createWorld.customize.custom.useMineShafts"), true, this.F.x),
         new awg.a(153, bnq.a("createWorld.customize.custom.useTemples"), true, this.F.y),
         new awg.a(210, bnq.a("createWorld.customize.custom.useMonuments"), true, this.F.z),
         new awg.a(154, bnq.a("createWorld.customize.custom.useRavines"), true, this.F.A),
         new awg.a(149, bnq.a("createWorld.customize.custom.useDungeons"), true, this.F.t),
         new awg.g(157, bnq.a("createWorld.customize.custom.dungeonChance"), true, this, 1.0F, 100.0F, this.F.u),
         new awg.a(155, bnq.a("createWorld.customize.custom.useWaterLakes"), true, this.F.B),
         new awg.g(158, bnq.a("createWorld.customize.custom.waterLakeChance"), true, this, 1.0F, 100.0F, this.F.C),
         new awg.a(156, bnq.a("createWorld.customize.custom.useLavaLakes"), true, this.F.D),
         new awg.g(159, bnq.a("createWorld.customize.custom.lavaLakeChance"), true, this, 10.0F, 100.0F, this.F.E),
         new awg.a(161, bnq.a("createWorld.customize.custom.useLavaOceans"), true, this.F.F),
         new awg.g(162, bnq.a("createWorld.customize.custom.fixedBiome"), true, this, -1.0F, 37.0F, this.F.G),
         new awg.g(163, bnq.a("createWorld.customize.custom.biomeSize"), true, this, 1.0F, 8.0F, this.F.H),
         new awg.g(164, bnq.a("createWorld.customize.custom.riverSize"), true, this, 1.0F, 5.0F, this.F.I)
      };
      awg.f[] snowmanx = new awg.f[]{
         new awg.e(416, bnq.a("tile.dirt.name"), false),
         null,
         new awg.g(165, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.J),
         new awg.g(166, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.K),
         new awg.g(167, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.L),
         new awg.g(168, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.M),
         new awg.e(417, bnq.a("tile.gravel.name"), false),
         null,
         new awg.g(169, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.N),
         new awg.g(170, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.O),
         new awg.g(171, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.P),
         new awg.g(172, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.Q),
         new awg.e(418, bnq.a("tile.stone.granite.name"), false),
         null,
         new awg.g(173, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.R),
         new awg.g(174, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.S),
         new awg.g(175, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.T),
         new awg.g(176, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.U),
         new awg.e(419, bnq.a("tile.stone.diorite.name"), false),
         null,
         new awg.g(177, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.V),
         new awg.g(178, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.W),
         new awg.g(179, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.X),
         new awg.g(180, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.Y),
         new awg.e(420, bnq.a("tile.stone.andesite.name"), false),
         null,
         new awg.g(181, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.Z),
         new awg.g(182, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.aa),
         new awg.g(183, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.ab),
         new awg.g(184, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.ac),
         new awg.e(421, bnq.a("tile.oreCoal.name"), false),
         null,
         new awg.g(185, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.ad),
         new awg.g(186, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.ae),
         new awg.g(187, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.af),
         new awg.g(189, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.ag),
         new awg.e(422, bnq.a("tile.oreIron.name"), false),
         null,
         new awg.g(190, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.ah),
         new awg.g(191, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.ai),
         new awg.g(192, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.aj),
         new awg.g(193, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.ak),
         new awg.e(423, bnq.a("tile.oreGold.name"), false),
         null,
         new awg.g(194, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.al),
         new awg.g(195, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.am),
         new awg.g(196, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.an),
         new awg.g(197, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.ao),
         new awg.e(424, bnq.a("tile.oreRedstone.name"), false),
         null,
         new awg.g(198, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.ap),
         new awg.g(199, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.aq),
         new awg.g(200, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.ar),
         new awg.g(201, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.as),
         new awg.e(425, bnq.a("tile.oreDiamond.name"), false),
         null,
         new awg.g(202, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.at),
         new awg.g(203, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.au),
         new awg.g(204, bnq.a("createWorld.customize.custom.minHeight"), false, this, 0.0F, 255.0F, this.F.av),
         new awg.g(205, bnq.a("createWorld.customize.custom.maxHeight"), false, this, 0.0F, 255.0F, this.F.aw),
         new awg.e(426, bnq.a("tile.oreLapis.name"), false),
         null,
         new awg.g(206, bnq.a("createWorld.customize.custom.size"), false, this, 1.0F, 50.0F, this.F.ax),
         new awg.g(207, bnq.a("createWorld.customize.custom.count"), false, this, 0.0F, 40.0F, this.F.ay),
         new awg.g(208, bnq.a("createWorld.customize.custom.center"), false, this, 0.0F, 255.0F, this.F.az),
         new awg.g(209, bnq.a("createWorld.customize.custom.spread"), false, this, 0.0F, 255.0F, this.F.aA)
      };
      awg.f[] snowmanxx = new awg.f[]{
         new awg.g(100, bnq.a("createWorld.customize.custom.mainNoiseScaleX"), false, this, 1.0F, 5000.0F, this.F.i),
         new awg.g(101, bnq.a("createWorld.customize.custom.mainNoiseScaleY"), false, this, 1.0F, 5000.0F, this.F.j),
         new awg.g(102, bnq.a("createWorld.customize.custom.mainNoiseScaleZ"), false, this, 1.0F, 5000.0F, this.F.k),
         new awg.g(103, bnq.a("createWorld.customize.custom.depthNoiseScaleX"), false, this, 1.0F, 2000.0F, this.F.f),
         new awg.g(104, bnq.a("createWorld.customize.custom.depthNoiseScaleZ"), false, this, 1.0F, 2000.0F, this.F.g),
         new awg.g(105, bnq.a("createWorld.customize.custom.depthNoiseScaleExponent"), false, this, 0.01F, 20.0F, this.F.h),
         new awg.g(106, bnq.a("createWorld.customize.custom.baseSize"), false, this, 1.0F, 25.0F, this.F.l),
         new awg.g(107, bnq.a("createWorld.customize.custom.coordinateScale"), false, this, 1.0F, 6000.0F, this.F.b),
         new awg.g(108, bnq.a("createWorld.customize.custom.heightScale"), false, this, 1.0F, 6000.0F, this.F.c),
         new awg.g(109, bnq.a("createWorld.customize.custom.stretchY"), false, this, 0.01F, 50.0F, this.F.m),
         new awg.g(110, bnq.a("createWorld.customize.custom.upperLimitScale"), false, this, 1.0F, 5000.0F, this.F.d),
         new awg.g(111, bnq.a("createWorld.customize.custom.lowerLimitScale"), false, this, 1.0F, 5000.0F, this.F.e),
         new awg.g(112, bnq.a("createWorld.customize.custom.biomeDepthWeight"), false, this, 1.0F, 20.0F, this.F.n),
         new awg.g(113, bnq.a("createWorld.customize.custom.biomeDepthOffset"), false, this, 0.0F, 20.0F, this.F.o),
         new awg.g(114, bnq.a("createWorld.customize.custom.biomeScaleWeight"), false, this, 1.0F, 20.0F, this.F.p),
         new awg.g(115, bnq.a("createWorld.customize.custom.biomeScaleOffset"), false, this, 0.0F, 20.0F, this.F.q)
      };
      awg.f[] snowmanxxx = new awg.f[]{
         new awg.e(400, bnq.a("createWorld.customize.custom.mainNoiseScaleX") + ":", false),
         new awg.c(132, String.format("%5.3f", this.F.i), false, this.D),
         new awg.e(401, bnq.a("createWorld.customize.custom.mainNoiseScaleY") + ":", false),
         new awg.c(133, String.format("%5.3f", this.F.j), false, this.D),
         new awg.e(402, bnq.a("createWorld.customize.custom.mainNoiseScaleZ") + ":", false),
         new awg.c(134, String.format("%5.3f", this.F.k), false, this.D),
         new awg.e(403, bnq.a("createWorld.customize.custom.depthNoiseScaleX") + ":", false),
         new awg.c(135, String.format("%5.3f", this.F.f), false, this.D),
         new awg.e(404, bnq.a("createWorld.customize.custom.depthNoiseScaleZ") + ":", false),
         new awg.c(136, String.format("%5.3f", this.F.g), false, this.D),
         new awg.e(405, bnq.a("createWorld.customize.custom.depthNoiseScaleExponent") + ":", false),
         new awg.c(137, String.format("%2.3f", this.F.h), false, this.D),
         new awg.e(406, bnq.a("createWorld.customize.custom.baseSize") + ":", false),
         new awg.c(138, String.format("%2.3f", this.F.l), false, this.D),
         new awg.e(407, bnq.a("createWorld.customize.custom.coordinateScale") + ":", false),
         new awg.c(139, String.format("%5.3f", this.F.b), false, this.D),
         new awg.e(408, bnq.a("createWorld.customize.custom.heightScale") + ":", false),
         new awg.c(140, String.format("%5.3f", this.F.c), false, this.D),
         new awg.e(409, bnq.a("createWorld.customize.custom.stretchY") + ":", false),
         new awg.c(141, String.format("%2.3f", this.F.m), false, this.D),
         new awg.e(410, bnq.a("createWorld.customize.custom.upperLimitScale") + ":", false),
         new awg.c(142, String.format("%5.3f", this.F.d), false, this.D),
         new awg.e(411, bnq.a("createWorld.customize.custom.lowerLimitScale") + ":", false),
         new awg.c(143, String.format("%5.3f", this.F.e), false, this.D),
         new awg.e(412, bnq.a("createWorld.customize.custom.biomeDepthWeight") + ":", false),
         new awg.c(144, String.format("%2.3f", this.F.n), false, this.D),
         new awg.e(413, bnq.a("createWorld.customize.custom.biomeDepthOffset") + ":", false),
         new awg.c(145, String.format("%2.3f", this.F.o), false, this.D),
         new awg.e(414, bnq.a("createWorld.customize.custom.biomeScaleWeight") + ":", false),
         new awg.c(146, String.format("%2.3f", this.F.p), false, this.D),
         new awg.e(415, bnq.a("createWorld.customize.custom.biomeScaleOffset") + ":", false),
         new awg.c(147, String.format("%2.3f", this.F.q), false, this.D)
      };
      this.r = new awg(this.j, this.l, this.m, 32, this.m - 32, 25, this, snowman, snowmanx, snowmanxx, snowmanxxx);

      for (int snowmanxxxx = 0; snowmanxxxx < 4; snowmanxxxx++) {
         this.h[snowmanxxxx] = bnq.a("createWorld.customize.custom.page" + snowmanxxxx);
      }

      this.i();
   }

   public String a() {
      return this.F.toString().replace("\n", "");
   }

   public void a(String var1) {
      if (snowman != null && snowman.length() != 0) {
         this.F = ant.a.a(snowman);
      } else {
         this.F = new ant.a();
      }
   }

   @Override
   public void a(int var1, String var2) {
      float snowman = 0.0F;

      try {
         snowman = Float.parseFloat(snowman);
      } catch (NumberFormatException var5) {
      }

      float snowmanx = 0.0F;
      switch (snowman) {
         case 132:
            snowmanx = this.F.i = ns.a(snowman, 1.0F, 5000.0F);
            break;
         case 133:
            snowmanx = this.F.j = ns.a(snowman, 1.0F, 5000.0F);
            break;
         case 134:
            snowmanx = this.F.k = ns.a(snowman, 1.0F, 5000.0F);
            break;
         case 135:
            snowmanx = this.F.f = ns.a(snowman, 1.0F, 2000.0F);
            break;
         case 136:
            snowmanx = this.F.g = ns.a(snowman, 1.0F, 2000.0F);
            break;
         case 137:
            snowmanx = this.F.h = ns.a(snowman, 0.01F, 20.0F);
            break;
         case 138:
            snowmanx = this.F.l = ns.a(snowman, 1.0F, 25.0F);
            break;
         case 139:
            snowmanx = this.F.b = ns.a(snowman, 1.0F, 6000.0F);
            break;
         case 140:
            snowmanx = this.F.c = ns.a(snowman, 1.0F, 6000.0F);
            break;
         case 141:
            snowmanx = this.F.m = ns.a(snowman, 0.01F, 50.0F);
            break;
         case 142:
            snowmanx = this.F.d = ns.a(snowman, 1.0F, 5000.0F);
            break;
         case 143:
            snowmanx = this.F.e = ns.a(snowman, 1.0F, 5000.0F);
            break;
         case 144:
            snowmanx = this.F.n = ns.a(snowman, 1.0F, 20.0F);
            break;
         case 145:
            snowmanx = this.F.o = ns.a(snowman, 0.0F, 20.0F);
            break;
         case 146:
            snowmanx = this.F.p = ns.a(snowman, 1.0F, 20.0F);
            break;
         case 147:
            snowmanx = this.F.q = ns.a(snowman, 0.0F, 20.0F);
      }

      if (snowmanx != snowman && snowman != 0.0F) {
         ((avw)this.r.d(snowman)).a(this.b(snowman, snowmanx));
      }

      ((avx)this.r.d(snowman - 132 + 100)).a(snowmanx, false);
      if (!this.F.equals(this.E)) {
         this.a(true);
      }
   }

   private void a(boolean var1) {
      this.A = snowman;
      this.u.l = snowman;
   }

   @Override
   public String a(int var1, String var2, float var3) {
      return snowman + ": " + this.b(snowman, snowman);
   }

   private String b(int var1, float var2) {
      switch (snowman) {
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
         case 143:
            return String.format("%5.3f", snowman);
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
         case 147:
            return String.format("%2.3f", snowman);
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 161:
         default:
            return String.format("%d", (int)snowman);
         case 162:
            if (snowman < 0.0F) {
               return bnq.a("gui.all");
            } else if ((int)snowman >= ady.x.az) {
               ady snowman = ady.n()[(int)snowman + 2];
               return snowman != null ? snowman.ah : "?";
            } else {
               ady snowman = ady.n()[(int)snowman];
               return snowman != null ? snowman.ah : "?";
            }
      }
   }

   @Override
   public void a(int var1, boolean var2) {
      switch (snowman) {
         case 148:
            this.F.s = snowman;
            break;
         case 149:
            this.F.t = snowman;
            break;
         case 150:
            this.F.v = snowman;
            break;
         case 151:
            this.F.w = snowman;
            break;
         case 152:
            this.F.x = snowman;
            break;
         case 153:
            this.F.y = snowman;
            break;
         case 154:
            this.F.A = snowman;
            break;
         case 155:
            this.F.B = snowman;
            break;
         case 156:
            this.F.D = snowman;
            break;
         case 161:
            this.F.F = snowman;
            break;
         case 210:
            this.F.z = snowman;
      }

      if (!this.F.equals(this.E)) {
         this.a(true);
      }
   }

   @Override
   public void a(int var1, float var2) {
      switch (snowman) {
         case 100:
            this.F.i = snowman;
            break;
         case 101:
            this.F.j = snowman;
            break;
         case 102:
            this.F.k = snowman;
            break;
         case 103:
            this.F.f = snowman;
            break;
         case 104:
            this.F.g = snowman;
            break;
         case 105:
            this.F.h = snowman;
            break;
         case 106:
            this.F.l = snowman;
            break;
         case 107:
            this.F.b = snowman;
            break;
         case 108:
            this.F.c = snowman;
            break;
         case 109:
            this.F.m = snowman;
            break;
         case 110:
            this.F.d = snowman;
            break;
         case 111:
            this.F.e = snowman;
            break;
         case 112:
            this.F.n = snowman;
            break;
         case 113:
            this.F.o = snowman;
            break;
         case 114:
            this.F.p = snowman;
            break;
         case 115:
            this.F.q = snowman;
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 161:
         case 188:
         default:
            break;
         case 157:
            this.F.u = (int)snowman;
            break;
         case 158:
            this.F.C = (int)snowman;
            break;
         case 159:
            this.F.E = (int)snowman;
            break;
         case 160:
            this.F.r = (int)snowman;
            break;
         case 162:
            this.F.G = (int)snowman;
            break;
         case 163:
            this.F.H = (int)snowman;
            break;
         case 164:
            this.F.I = (int)snowman;
            break;
         case 165:
            this.F.J = (int)snowman;
            break;
         case 166:
            this.F.K = (int)snowman;
            break;
         case 167:
            this.F.L = (int)snowman;
            break;
         case 168:
            this.F.M = (int)snowman;
            break;
         case 169:
            this.F.N = (int)snowman;
            break;
         case 170:
            this.F.O = (int)snowman;
            break;
         case 171:
            this.F.P = (int)snowman;
            break;
         case 172:
            this.F.Q = (int)snowman;
            break;
         case 173:
            this.F.R = (int)snowman;
            break;
         case 174:
            this.F.S = (int)snowman;
            break;
         case 175:
            this.F.T = (int)snowman;
            break;
         case 176:
            this.F.U = (int)snowman;
            break;
         case 177:
            this.F.V = (int)snowman;
            break;
         case 178:
            this.F.W = (int)snowman;
            break;
         case 179:
            this.F.X = (int)snowman;
            break;
         case 180:
            this.F.Y = (int)snowman;
            break;
         case 181:
            this.F.Z = (int)snowman;
            break;
         case 182:
            this.F.aa = (int)snowman;
            break;
         case 183:
            this.F.ab = (int)snowman;
            break;
         case 184:
            this.F.ac = (int)snowman;
            break;
         case 185:
            this.F.ad = (int)snowman;
            break;
         case 186:
            this.F.ae = (int)snowman;
            break;
         case 187:
            this.F.af = (int)snowman;
            break;
         case 189:
            this.F.ag = (int)snowman;
            break;
         case 190:
            this.F.ah = (int)snowman;
            break;
         case 191:
            this.F.ai = (int)snowman;
            break;
         case 192:
            this.F.aj = (int)snowman;
            break;
         case 193:
            this.F.ak = (int)snowman;
            break;
         case 194:
            this.F.al = (int)snowman;
            break;
         case 195:
            this.F.am = (int)snowman;
            break;
         case 196:
            this.F.an = (int)snowman;
            break;
         case 197:
            this.F.ao = (int)snowman;
            break;
         case 198:
            this.F.ap = (int)snowman;
            break;
         case 199:
            this.F.aq = (int)snowman;
            break;
         case 200:
            this.F.ar = (int)snowman;
            break;
         case 201:
            this.F.as = (int)snowman;
            break;
         case 202:
            this.F.at = (int)snowman;
            break;
         case 203:
            this.F.au = (int)snowman;
            break;
         case 204:
            this.F.av = (int)snowman;
            break;
         case 205:
            this.F.aw = (int)snowman;
            break;
         case 206:
            this.F.ax = (int)snowman;
            break;
         case 207:
            this.F.ay = (int)snowman;
            break;
         case 208:
            this.F.az = (int)snowman;
            break;
         case 209:
            this.F.aA = (int)snowman;
      }

      if (snowman >= 100 && snowman < 116) {
         avp snowman = this.r.d(snowman - 100 + 132);
         if (snowman != null) {
            ((avw)snowman).a(this.b(snowman, snowman));
         }
      }

      if (!this.F.equals(this.E)) {
         this.a(true);
      }
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         switch (snowman.k) {
            case 300:
               this.i.a = this.F.toString();
               this.j.a(this.i);
               break;
            case 301:
               for (int snowman = 0; snowman < this.r.b(); snowman++) {
                  awg.d snowmanx = this.r.e(snowman);
                  avp snowmanxx = snowmanx.a();
                  if (snowmanxx instanceof avs) {
                     avs snowmanxxx = (avs)snowmanxx;
                     if (snowmanxxx instanceof avx) {
                        float snowmanxxxx = ((avx)snowmanxxx).d() * (0.75F + this.G.nextFloat() * 0.5F) + (this.G.nextFloat() * 0.1F - 0.05F);
                        ((avx)snowmanxxx).a(ns.a(snowmanxxxx, 0.0F, 1.0F));
                     } else if (snowmanxxx instanceof awb) {
                        ((awb)snowmanxxx).b(this.G.nextBoolean());
                     }
                  }

                  avp snowmanxxx = snowmanx.b();
                  if (snowmanxxx instanceof avs) {
                     avs snowmanxxxx = (avs)snowmanxxx;
                     if (snowmanxxxx instanceof avx) {
                        float snowmanxxxxx = ((avx)snowmanxxxx).d() * (0.75F + this.G.nextFloat() * 0.5F) + (this.G.nextFloat() * 0.1F - 0.05F);
                        ((avx)snowmanxxxx).a(ns.a(snowmanxxxxx, 0.0F, 1.0F));
                     } else if (snowmanxxxx instanceof awb) {
                        ((awb)snowmanxxxx).b(this.G.nextBoolean());
                     }
                  }
               }
               break;
            case 302:
               this.r.h();
               this.i();
               break;
            case 303:
               this.r.i();
               this.i();
               break;
            case 304:
               if (this.A) {
                  this.b(304);
               }
               break;
            case 305:
               this.j.a(new axc(this));
               break;
            case 306:
               this.h();
               break;
            case 307:
               this.B = 0;
               this.h();
         }
      }
   }

   private void g() {
      this.F.a();
      this.f();
      this.a(false);
   }

   private void b(int var1) {
      this.B = snowman;
      this.b(true);
   }

   private void h() {
      switch (this.B) {
         case 300:
            this.a((awb)this.r.d(300));
            break;
         case 304:
            this.g();
      }

      this.B = 0;
      this.C = true;
      this.b(false);
   }

   private void b(boolean var1) {
      this.x.m = snowman;
      this.y.m = snowman;
      this.t.l = !snowman;
      this.s.l = !snowman;
      this.v.l = !snowman;
      this.w.l = !snowman;
      this.u.l = this.A && !snowman;
      this.z.l = !snowman;
      this.r.a(!snowman);
   }

   private void i() {
      this.v.l = this.r.e() != 0;
      this.w.l = this.r.e() != this.r.f() - 1;
      this.f = bnq.a("book.pageIndicator", this.r.e() + 1, this.r.f());
      this.g = this.h[this.r.e()];
      this.t.l = this.r.e() != this.r.f() - 1;
   }

   @Override
   protected void a(char var1, int var2) {
      super.a(snowman, snowman);
      if (this.B == 0) {
         switch (snowman) {
            case 200:
               this.a(1.0F);
               break;
            case 208:
               this.a(-1.0F);
               break;
            default:
               this.r.a(snowman, snowman);
         }
      }
   }

   private void a(float var1) {
      avp snowman = this.r.g();
      if (snowman instanceof avw) {
         float snowmanx = snowman;
         if (axu.r()) {
            snowmanx = snowman * 0.1F;
            if (axu.q()) {
               snowmanx *= 0.1F;
            }
         } else if (axu.q()) {
            snowmanx = snowman * 10.0F;
            if (axu.s()) {
               snowmanx *= 10.0F;
            }
         }

         avw snowmanxx = (avw)snowman;
         Float snowmanxxx = Floats.tryParse(snowmanxx.b());
         if (snowmanxxx != null) {
            snowmanxxx = snowmanxxx + snowmanx;
            int snowmanxxxx = snowmanxx.d();
            String snowmanxxxxx = this.b(snowmanxx.d(), snowmanxxx);
            snowmanxx.a(snowmanxxxxx);
            this.a(snowmanxxxx, snowmanxxxxx);
         }
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      if (this.B == 0 && !this.C) {
         this.r.b(snowman, snowman, snowman);
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(snowman, snowman, snowman);
      if (this.C) {
         this.C = false;
      } else if (this.B == 0) {
         this.r.c(snowman, snowman, snowman);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.r.a(snowman, snowman, snowman);
      this.a(this.q, this.a, this.l / 2, 2, 16777215);
      this.a(this.q, this.f, this.l / 2, 12, 16777215);
      this.a(this.q, this.g, this.l / 2, 22, 16777215);
      super.a(snowman, snowman, snowman);
      if (this.B != 0) {
         a(0, 0, this.l, this.m, Integer.MIN_VALUE);
         this.a(this.l / 2 - 91, this.l / 2 + 90, 99, -2039584);
         this.a(this.l / 2 - 91, this.l / 2 + 90, 185, -6250336);
         this.b(this.l / 2 - 91, 99, 185, -2039584);
         this.b(this.l / 2 + 90, 99, 185, -6250336);
         float snowman = 85.0F;
         float snowmanx = 180.0F;
         bfl.f();
         bfl.n();
         bfx snowmanxx = bfx.a();
         bfd snowmanxxx = snowmanxx.c();
         this.j.P().a(b);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         float snowmanxxxx = 32.0F;
         snowmanxxx.a(7, bms.i);
         snowmanxxx.b((double)(this.l / 2 - 90), 185.0, 0.0).a(0.0, 2.65625).b(64, 64, 64, 64).d();
         snowmanxxx.b((double)(this.l / 2 + 90), 185.0, 0.0).a(5.625, 2.65625).b(64, 64, 64, 64).d();
         snowmanxxx.b((double)(this.l / 2 + 90), 100.0, 0.0).a(5.625, 0.0).b(64, 64, 64, 64).d();
         snowmanxxx.b((double)(this.l / 2 - 90), 100.0, 0.0).a(0.0, 0.0).b(64, 64, 64, 64).d();
         snowmanxx.b();
         this.a(this.q, bnq.a("createWorld.customize.custom.confirmTitle"), this.l / 2, 105, 16777215);
         this.a(this.q, bnq.a("createWorld.customize.custom.confirm1"), this.l / 2, 125, 16777215);
         this.a(this.q, bnq.a("createWorld.customize.custom.confirm2"), this.l / 2, 135, 16777215);
         this.x.a(this.j, snowman, snowman);
         this.y.a(this.j, snowman, snowman);
      }
   }
}

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;

public class pe {
   public static final pe[] a = new pe[32];
   private static final Map<jy, pe> I = Maps.newHashMap();
   public static final pe b = null;
   public static final pe c = new pe(1, new jy("speed"), false, 8171462).c("potion.moveSpeed").b(0, 0).a(vy.d, "91AEAA56-376B-4498-935B-2F7F68070635", 0.2F, 2);
   public static final pe d = new pe(2, new jy("slowness"), true, 5926017)
      .c("potion.moveSlowdown")
      .b(1, 0)
      .a(vy.d, "7107DE5E-7CE8-4030-940E-514C1F160890", -0.15F, 2);
   public static final pe e = new pe(3, new jy("haste"), false, 14270531).c("potion.digSpeed").b(2, 0).a(1.5);
   public static final pe f = new pe(4, new jy("mining_fatigue"), true, 4866583).c("potion.digSlowDown").b(3, 0);
   public static final pe g = new pb(5, new jy("strength"), false, 9643043)
      .c("potion.damageBoost")
      .b(4, 0)
      .a(vy.e, "648D7064-6A60-4F59-8ABE-C2C23A6DD7A9", 2.5, 2);
   public static final pe h = new pd(6, new jy("instant_health"), false, 16262179).c("potion.heal");
   public static final pe i = new pd(7, new jy("instant_damage"), true, 4393481).c("potion.harm");
   public static final pe j = new pe(8, new jy("jump_boost"), false, 2293580).c("potion.jump").b(2, 1);
   public static final pe k = new pe(9, new jy("nausea"), true, 5578058).c("potion.confusion").b(3, 1).a(0.25);
   public static final pe l = new pe(10, new jy("regeneration"), false, 13458603).c("potion.regeneration").b(7, 0).a(0.25);
   public static final pe m = new pe(11, new jy("resistance"), false, 10044730).c("potion.resistance").b(6, 1);
   public static final pe n = new pe(12, new jy("fire_resistance"), false, 14981690).c("potion.fireResistance").b(7, 1);
   public static final pe o = new pe(13, new jy("water_breathing"), false, 3035801).c("potion.waterBreathing").b(0, 2);
   public static final pe p = new pe(14, new jy("invisibility"), false, 8356754).c("potion.invisibility").b(0, 1);
   public static final pe q = new pe(15, new jy("blindness"), true, 2039587).c("potion.blindness").b(5, 1).a(0.25);
   public static final pe r = new pe(16, new jy("night_vision"), false, 2039713).c("potion.nightVision").b(4, 1);
   public static final pe s = new pe(17, new jy("hunger"), true, 5797459).c("potion.hunger").b(1, 1);
   public static final pe t = new pb(18, new jy("weakness"), true, 4738376)
      .c("potion.weakness")
      .b(5, 0)
      .a(vy.e, "22653B89-116E-49DC-9B6B-9971489B5BE5", 2.0, 0);
   public static final pe u = new pe(19, new jy("poison"), true, 5149489).c("potion.poison").b(6, 0).a(0.25);
   public static final pe v = new pe(20, new jy("wither"), true, 3484199).c("potion.wither").b(1, 2).a(0.25);
   public static final pe w = new pc(21, new jy("health_boost"), false, 16284963)
      .c("potion.healthBoost")
      .b(2, 2)
      .a(vy.a, "5D6F0BA2-1186-46AC-B896-C61C5CEE99CC", 4.0, 0);
   public static final pe x = new pa(22, new jy("absorption"), false, 2445989).c("potion.absorption").b(2, 2);
   public static final pe y = new pd(23, new jy("saturation"), false, 16262179).c("potion.saturation");
   public static final pe z = null;
   public static final pe A = null;
   public static final pe B = null;
   public static final pe C = null;
   public static final pe D = null;
   public static final pe E = null;
   public static final pe F = null;
   public static final pe G = null;
   public final int H;
   private final Map<qb, qd> J = Maps.newHashMap();
   private final boolean K;
   private final int L;
   private String M = "";
   private int N = -1;
   private double O;
   private boolean P;

   protected pe(int var1, jy var2, boolean var3, int var4) {
      this.H = snowman;
      a[snowman] = this;
      I.put(snowman, this);
      this.K = snowman;
      if (snowman) {
         this.O = 0.5;
      } else {
         this.O = 1.0;
      }

      this.L = snowman;
   }

   public static pe b(String var0) {
      return I.get(new jy(snowman));
   }

   public static Set<jy> c() {
      return I.keySet();
   }

   protected pe b(int var1, int var2) {
      this.N = snowman + snowman * 8;
      return this;
   }

   public int d() {
      return this.H;
   }

   public void a(pr var1, int var2) {
      if (this.H == l.H) {
         if (snowman.bn() < snowman.bu()) {
            snowman.h(1.0F);
         }
      } else if (this.H == u.H) {
         if (snowman.bn() > 1.0F) {
            snowman.a(ow.l, 1.0F);
         }
      } else if (this.H == v.H) {
         snowman.a(ow.m, 1.0F);
      } else if (this.H == s.H && snowman instanceof wn) {
         ((wn)snowman).a(0.025F * (snowman + 1));
      } else if (this.H == y.H && snowman instanceof wn) {
         if (!snowman.o.D) {
            ((wn)snowman).cl().a(snowman + 1, 1.0F);
         }
      } else if ((this.H != h.H || snowman.bm()) && (this.H != i.H || !snowman.bm())) {
         if (this.H == i.H && !snowman.bm() || this.H == h.H && snowman.bm()) {
            snowman.a(ow.l, (float)(6 << snowman));
         }
      } else {
         snowman.h(Math.max(4 << snowman, 0));
      }
   }

   public void a(pk var1, pk var2, pr var3, int var4, double var5) {
      if ((this.H != h.H || snowman.bm()) && (this.H != i.H || !snowman.bm())) {
         if (this.H == i.H && !snowman.bm() || this.H == h.H && snowman.bm()) {
            int snowman = (int)(snowman * (6 << snowman) + 0.5);
            if (snowman == null) {
               snowman.a(ow.l, (float)snowman);
            } else {
               snowman.a(ow.b(snowman, snowman), (float)snowman);
            }
         }
      } else {
         int snowman = (int)(snowman * (4 << snowman) + 0.5);
         snowman.h(snowman);
      }
   }

   public boolean b() {
      return false;
   }

   public boolean a(int var1, int var2) {
      if (this.H == l.H) {
         int snowman = 50 >> snowman;
         return snowman > 0 ? snowman % snowman == 0 : true;
      } else if (this.H == u.H) {
         int snowman = 25 >> snowman;
         return snowman > 0 ? snowman % snowman == 0 : true;
      } else if (this.H == v.H) {
         int snowman = 40 >> snowman;
         return snowman > 0 ? snowman % snowman == 0 : true;
      } else {
         return this.H == s.H;
      }
   }

   public pe c(String var1) {
      this.M = snowman;
      return this;
   }

   public String a() {
      return this.M;
   }

   public boolean e() {
      return this.N >= 0;
   }

   public int f() {
      return this.N;
   }

   public boolean g() {
      return this.K;
   }

   public static String a(pf var0) {
      if (snowman.h()) {
         return "**:**";
      } else {
         int snowman = snowman.b();
         return nx.a(snowman);
      }
   }

   protected pe a(double var1) {
      this.O = snowman;
      return this;
   }

   public double h() {
      return this.O;
   }

   public boolean j() {
      return this.P;
   }

   public int k() {
      return this.L;
   }

   public pe a(qb var1, String var2, double var3, int var5) {
      qd snowman = new qd(UUID.fromString(snowman), this.a(), snowman, snowman);
      this.J.put(snowman, snowman);
      return this;
   }

   public Map<qb, qd> l() {
      return this.J;
   }

   public void a(pr var1, qf var2, int var3) {
      for (Entry<qb, qd> snowman : this.J.entrySet()) {
         qc snowmanx = snowman.a(snowman.getKey());
         if (snowmanx != null) {
            snowmanx.c(snowman.getValue());
         }
      }
   }

   public void b(pr var1, qf var2, int var3) {
      for (Entry<qb, qd> snowman : this.J.entrySet()) {
         qc snowmanx = snowman.a(snowman.getKey());
         if (snowmanx != null) {
            qd snowmanxx = snowman.getValue();
            snowmanx.c(snowmanxx);
            snowmanx.b(new qd(snowmanxx.a(), this.a() + " " + snowman, this.a(snowman, snowmanxx), snowmanxx.c()));
         }
      }
   }

   public double a(int var1, qd var2) {
      return snowman.d() * (snowman + 1);
   }
}

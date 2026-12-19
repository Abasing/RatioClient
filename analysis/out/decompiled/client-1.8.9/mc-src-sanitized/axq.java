import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Arrays;
import java.util.List;
import org.lwjgl.input.Keyboard;

public class axq extends axu {
   private static final List<axq.a> a = Lists.newArrayList();
   private final axa f;
   private String g;
   private String h;
   private String i;
   private axq.b r;
   private avs s;
   private avw t;

   public axq(axa var1) {
      this.f = snowman;
   }

   @Override
   public void b() {
      this.n.clear();
      Keyboard.enableRepeatEvents(true);
      this.g = bnq.a("createWorld.customize.presets.title");
      this.h = bnq.a("createWorld.customize.presets.share");
      this.i = bnq.a("createWorld.customize.presets.list");
      this.t = new avw(2, this.q, 50, 40, this.l - 100, 20);
      this.r = new axq.b();
      this.t.f(1230);
      this.t.a(this.f.a());
      this.n.add(this.s = new avs(0, this.l / 2 - 155, this.m - 28, 150, 20, bnq.a("createWorld.customize.presets.select")));
      this.n.add(new avs(1, this.l / 2 + 5, this.m - 28, 150, 20, bnq.a("gui.cancel")));
      this.a();
   }

   @Override
   public void k() {
      super.k();
      this.r.p();
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      this.t.a(snowman, snowman, snowman);
      super.a(snowman, snowman, snowman);
   }

   @Override
   protected void a(char var1, int var2) {
      if (!this.t.a(snowman, snowman)) {
         super.a(snowman, snowman);
      }
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 0 && this.g()) {
         this.f.a(this.t.b());
         this.j.a(this.f);
      } else if (snowman.k == 1) {
         this.j.a(this.f);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.r.a(snowman, snowman, snowman);
      this.a(this.q, this.g, this.l / 2, 8, 16777215);
      this.c(this.q, this.h, 50, 30, 10526880);
      this.c(this.q, this.i, 50, 70, 10526880);
      this.t.g();
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void e() {
      this.t.a();
      super.e();
   }

   public void a() {
      boolean snowman = this.g();
      this.s.l = snowman;
   }

   private boolean g() {
      return this.r.u > -1 && this.r.u < a.size() || this.t.b().length() > 1;
   }

   private static void a(String var0, zw var1, ady var2, aqa... var3) {
      a(snowman, snowman, 0, snowman, null, snowman);
   }

   private static void a(String var0, zw var1, ady var2, List<String> var3, aqa... var4) {
      a(snowman, snowman, 0, snowman, snowman, snowman);
   }

   private static void a(String var0, zw var1, int var2, ady var3, List<String> var4, aqa... var5) {
      apz snowman = new apz();

      for (int snowmanx = snowman.length - 1; snowmanx >= 0; snowmanx--) {
         snowman.c().add(snowman[snowmanx]);
      }

      snowman.a(snowman.az);
      snowman.d();
      if (snowman != null) {
         for (String snowmanx : snowman) {
            snowman.b().put(snowmanx, Maps.newHashMap());
         }
      }

      a.add(new axq.a(snowman, snowman, snowman, snowman.toString()));
   }

   static {
      a("Classic Flat", zw.a(afi.c), ady.q, Arrays.asList("village"), new aqa(1, afi.c), new aqa(2, afi.d), new aqa(1, afi.h));
      a(
         "Tunnelers' Dream",
         zw.a(afi.b),
         ady.s,
         Arrays.asList("biome_1", "dungeon", "decoration", "stronghold", "mineshaft"),
         new aqa(1, afi.c),
         new aqa(5, afi.d),
         new aqa(230, afi.b),
         new aqa(1, afi.h)
      );
      a(
         "Water World",
         zy.ax,
         ady.N,
         Arrays.asList("biome_1", "oceanmonument"),
         new aqa(90, afi.j),
         new aqa(5, afi.m),
         new aqa(5, afi.d),
         new aqa(5, afi.b),
         new aqa(1, afi.h)
      );
      a(
         "Overworld",
         zw.a(afi.H),
         akc.a.b.a(),
         ady.q,
         Arrays.asList("village", "biome_1", "decoration", "stronghold", "mineshaft", "dungeon", "lake", "lava_lake"),
         new aqa(1, afi.c),
         new aqa(3, afi.d),
         new aqa(59, afi.b),
         new aqa(1, afi.h)
      );
      a(
         "Snowy Kingdom",
         zw.a(afi.aH),
         ady.B,
         Arrays.asList("village", "biome_1"),
         new aqa(1, afi.aH),
         new aqa(1, afi.c),
         new aqa(3, afi.d),
         new aqa(59, afi.b),
         new aqa(1, afi.h)
      );
      a("Bottomless Pit", zy.G, ady.q, Arrays.asList("village", "biome_1"), new aqa(1, afi.c), new aqa(3, afi.d), new aqa(2, afi.e));
      a(
         "Desert",
         zw.a(afi.m),
         ady.r,
         Arrays.asList("village", "biome_1", "decoration", "stronghold", "mineshaft", "dungeon"),
         new aqa(8, afi.m),
         new aqa(52, afi.A),
         new aqa(3, afi.b),
         new aqa(1, afi.h)
      );
      a("Redstone Ready", zy.aC, ady.r, new aqa(52, afi.A), new aqa(3, afi.b), new aqa(1, afi.h));
   }

   static class a {
      public zw a;
      public int b;
      public String c;
      public String d;

      public a(zw var1, int var2, String var3, String var4) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
      }
   }

   class b extends awi {
      public int u = -1;

      public b() {
         super(axq.this.j, axq.this.l, axq.this.m, 80, axq.this.m - 37, 24);
      }

      private void a(int var1, int var2, zw var3, int var4) {
         this.e(snowman + 1, snowman + 1);
         bfl.B();
         avc.c();
         axq.this.k.a(new zx(snowman, 1, snowman), snowman + 2, snowman + 2);
         avc.a();
         bfl.C();
      }

      private void e(int var1, int var2) {
         this.d(snowman, snowman, 0, 0);
      }

      private void d(int var1, int var2, int var3, int var4) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.P().a(avp.c);
         float snowman = 0.0078125F;
         float snowmanx = 0.0078125F;
         int snowmanxx = 18;
         int snowmanxxx = 18;
         bfx snowmanxxxx = bfx.a();
         bfd snowmanxxxxx = snowmanxxxx.c();
         snowmanxxxxx.a(7, bms.g);
         snowmanxxxxx.b((double)(snowman + 0), (double)(snowman + 18), (double)axq.this.e).a((double)((snowman + 0) * 0.0078125F), (double)((snowman + 18) * 0.0078125F)).d();
         snowmanxxxxx.b((double)(snowman + 18), (double)(snowman + 18), (double)axq.this.e).a((double)((snowman + 18) * 0.0078125F), (double)((snowman + 18) * 0.0078125F)).d();
         snowmanxxxxx.b((double)(snowman + 18), (double)(snowman + 0), (double)axq.this.e).a((double)((snowman + 18) * 0.0078125F), (double)((snowman + 0) * 0.0078125F)).d();
         snowmanxxxxx.b((double)(snowman + 0), (double)(snowman + 0), (double)axq.this.e).a((double)((snowman + 0) * 0.0078125F), (double)((snowman + 0) * 0.0078125F)).d();
         snowmanxxxx.b();
      }

      @Override
      protected int b() {
         return axq.a.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.u = snowman;
         axq.this.a();
         axq.this.t.a(axq.a.get(axq.this.r.u).d);
      }

      @Override
      protected boolean a(int var1) {
         return snowman == this.u;
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         axq.a snowman = axq.a.get(snowman);
         this.a(snowman, snowman, snowman.a, snowman.b);
         axq.this.q.a(snowman.c, snowman + 18 + 5, snowman + 6, 16777215);
      }
   }
}

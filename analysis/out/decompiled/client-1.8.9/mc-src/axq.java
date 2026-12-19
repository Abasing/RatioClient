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
      this.f = ☃;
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
      this.t.a(☃, ☃, ☃);
      super.a(☃, ☃, ☃);
   }

   @Override
   protected void a(char var1, int var2) {
      if (!this.t.a(☃, ☃)) {
         super.a(☃, ☃);
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 0 && this.g()) {
         this.f.a(this.t.b());
         this.j.a(this.f);
      } else if (☃.k == 1) {
         this.j.a(this.f);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.r.a(☃, ☃, ☃);
      this.a(this.q, this.g, this.l / 2, 8, 16777215);
      this.c(this.q, this.h, 50, 30, 10526880);
      this.c(this.q, this.i, 50, 70, 10526880);
      this.t.g();
      super.a(☃, ☃, ☃);
   }

   @Override
   public void e() {
      this.t.a();
      super.e();
   }

   public void a() {
      boolean ☃ = this.g();
      this.s.l = ☃;
   }

   private boolean g() {
      return this.r.u > -1 && this.r.u < a.size() || this.t.b().length() > 1;
   }

   private static void a(String var0, zw var1, ady var2, aqa... var3) {
      a(☃, ☃, 0, ☃, null, ☃);
   }

   private static void a(String var0, zw var1, ady var2, List<String> var3, aqa... var4) {
      a(☃, ☃, 0, ☃, ☃, ☃);
   }

   private static void a(String var0, zw var1, int var2, ady var3, List<String> var4, aqa... var5) {
      apz ☃ = new apz();

      for (int ☃x = ☃.length - 1; ☃x >= 0; ☃x--) {
         ☃.c().add(☃[☃x]);
      }

      ☃.a(☃.az);
      ☃.d();
      if (☃ != null) {
         for (String ☃x : ☃) {
            ☃.b().put(☃x, Maps.newHashMap());
         }
      }

      a.add(new axq.a(☃, ☃, ☃, ☃.toString()));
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
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
      }
   }

   class b extends awi {
      public int u = -1;

      public b() {
         super(axq.this.j, axq.this.l, axq.this.m, 80, axq.this.m - 37, 24);
      }

      private void a(int var1, int var2, zw var3, int var4) {
         this.e(☃ + 1, ☃ + 1);
         bfl.B();
         avc.c();
         axq.this.k.a(new zx(☃, 1, ☃), ☃ + 2, ☃ + 2);
         avc.a();
         bfl.C();
      }

      private void e(int var1, int var2) {
         this.d(☃, ☃, 0, 0);
      }

      private void d(int var1, int var2, int var3, int var4) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.P().a(avp.c);
         float ☃ = 0.0078125F;
         float ☃x = 0.0078125F;
         int ☃xx = 18;
         int ☃xxx = 18;
         bfx ☃xxxx = bfx.a();
         bfd ☃xxxxx = ☃xxxx.c();
         ☃xxxxx.a(7, bms.g);
         ☃xxxxx.b((double)(☃ + 0), (double)(☃ + 18), (double)axq.this.e).a((double)((☃ + 0) * 0.0078125F), (double)((☃ + 18) * 0.0078125F)).d();
         ☃xxxxx.b((double)(☃ + 18), (double)(☃ + 18), (double)axq.this.e).a((double)((☃ + 18) * 0.0078125F), (double)((☃ + 18) * 0.0078125F)).d();
         ☃xxxxx.b((double)(☃ + 18), (double)(☃ + 0), (double)axq.this.e).a((double)((☃ + 18) * 0.0078125F), (double)((☃ + 0) * 0.0078125F)).d();
         ☃xxxxx.b((double)(☃ + 0), (double)(☃ + 0), (double)axq.this.e).a((double)((☃ + 0) * 0.0078125F), (double)((☃ + 0) * 0.0078125F)).d();
         ☃xxxx.b();
      }

      @Override
      protected int b() {
         return axq.a.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.u = ☃;
         axq.this.a();
         axq.this.t.a(axq.a.get(axq.this.r.u).d);
      }

      @Override
      protected boolean a(int var1) {
         return ☃ == this.u;
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         axq.a ☃ = axq.a.get(☃);
         this.a(☃, ☃, ☃.a, ☃.b);
         axq.this.q.a(☃.c, ☃ + 18 + 5, ☃ + 6, 16777215);
      }
   }
}

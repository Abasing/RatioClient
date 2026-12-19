import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import org.lwjgl.util.vector.Matrix4f;

public class bls {
   private final blq c;
   public final bfw a;
   public final bfw b;
   private final List<Object> d = Lists.newArrayList();
   private final List<String> e = Lists.newArrayList();
   private final List<Integer> f = Lists.newArrayList();
   private final List<Integer> g = Lists.newArrayList();
   private Matrix4f h;

   public bls(bni var1, String var2, bfw var3, bfw var4) throws IOException {
      this.c = new blq(snowman, snowman);
      this.a = snowman;
      this.b = snowman;
   }

   public void b() {
      this.c.a();
   }

   public void a(String var1, Object var2, int var3, int var4) {
      this.e.add(this.e.size(), snowman);
      this.d.add(this.d.size(), snowman);
      this.f.add(this.f.size(), snowman);
      this.g.add(this.g.size(), snowman);
   }

   private void d() {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.i();
      bfl.c();
      bfl.n();
      bfl.f();
      bfl.h();
      bfl.w();
      bfl.i(0);
   }

   public void a(Matrix4f var1) {
      this.h = snowman;
   }

   public void a(float var1) {
      this.d();
      this.a.e();
      float snowman = this.b.a;
      float snowmanx = this.b.b;
      bfl.b(0, 0, (int)snowman, (int)snowmanx);
      this.c.a("DiffuseSampler", this.a);

      for (int snowmanxx = 0; snowmanxx < this.d.size(); snowmanxx++) {
         this.c.a(this.e.get(snowmanxx), this.d.get(snowmanxx));
         this.c.b("AuxSize" + snowmanxx).a(this.f.get(snowmanxx).intValue(), this.g.get(snowmanxx).intValue());
      }

      this.c.b("ProjMat").a(this.h);
      this.c.b("InSize").a(this.a.a, this.a.b);
      this.c.b("OutSize").a(snowman, snowmanx);
      this.c.b("Time").a(snowman);
      ave snowmanxx = ave.A();
      this.c.b("ScreenSize").a(snowmanxx.d, snowmanxx.e);
      this.c.c();
      this.b.f();
      this.b.a(false);
      bfl.a(false);
      bfl.a(true, true, true, true);
      bfx snowmanxxx = bfx.a();
      bfd snowmanxxxx = snowmanxxx.c();
      snowmanxxxx.a(7, bms.f);
      snowmanxxxx.b(0.0, (double)snowmanx, 500.0).b(255, 255, 255, 255).d();
      snowmanxxxx.b((double)snowman, (double)snowmanx, 500.0).b(255, 255, 255, 255).d();
      snowmanxxxx.b((double)snowman, 0.0, 500.0).b(255, 255, 255, 255).d();
      snowmanxxxx.b(0.0, 0.0, 500.0).b(255, 255, 255, 255).d();
      snowmanxxx.b();
      bfl.a(true);
      bfl.a(true, true, true, true);
      this.c.b();
      this.b.e();
      this.a.d();

      for (Object snowmanxxxxx : this.d) {
         if (snowmanxxxxx instanceof bfw) {
            ((bfw)snowmanxxxxx).d();
         }
      }
   }

   public blq c() {
      return this.c;
   }
}

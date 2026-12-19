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
      this.c = new blq(☃, ☃);
      this.a = ☃;
      this.b = ☃;
   }

   public void b() {
      this.c.a();
   }

   public void a(String var1, Object var2, int var3, int var4) {
      this.e.add(this.e.size(), ☃);
      this.d.add(this.d.size(), ☃);
      this.f.add(this.f.size(), ☃);
      this.g.add(this.g.size(), ☃);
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
      this.h = ☃;
   }

   public void a(float var1) {
      this.d();
      this.a.e();
      float ☃ = this.b.a;
      float ☃x = this.b.b;
      bfl.b(0, 0, (int)☃, (int)☃x);
      this.c.a("DiffuseSampler", this.a);

      for (int ☃xx = 0; ☃xx < this.d.size(); ☃xx++) {
         this.c.a(this.e.get(☃xx), this.d.get(☃xx));
         this.c.b("AuxSize" + ☃xx).a(this.f.get(☃xx).intValue(), this.g.get(☃xx).intValue());
      }

      this.c.b("ProjMat").a(this.h);
      this.c.b("InSize").a(this.a.a, this.a.b);
      this.c.b("OutSize").a(☃, ☃x);
      this.c.b("Time").a(☃);
      ave ☃xx = ave.A();
      this.c.b("ScreenSize").a(☃xx.d, ☃xx.e);
      this.c.c();
      this.b.f();
      this.b.a(false);
      bfl.a(false);
      bfl.a(true, true, true, true);
      bfx ☃xxx = bfx.a();
      bfd ☃xxxx = ☃xxx.c();
      ☃xxxx.a(7, bms.f);
      ☃xxxx.b(0.0, (double)☃x, 500.0).b(255, 255, 255, 255).d();
      ☃xxxx.b((double)☃, (double)☃x, 500.0).b(255, 255, 255, 255).d();
      ☃xxxx.b((double)☃, 0.0, 500.0).b(255, 255, 255, 255).d();
      ☃xxxx.b(0.0, 0.0, 500.0).b(255, 255, 255, 255).d();
      ☃xxx.b();
      bfl.a(true);
      bfl.a(true, true, true, true);
      this.c.b();
      this.b.e();
      this.a.d();

      for (Object ☃xxxxx : this.d) {
         if (☃xxxxx instanceof bfw) {
            ((bfw)☃xxxxx).d();
         }
      }
   }

   public blq c() {
      return this.c;
   }
}

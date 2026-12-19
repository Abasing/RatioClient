import com.google.gson.JsonParseException;
import net.minecraft.server.MinecraftServer;

public class aln extends akw {
   public final eu[] a = new eu[]{new fa(""), new fa(""), new fa(""), new fa("")};
   public int f = -1;
   private boolean g = true;
   private wn h;
   private final n i = new n();

   @Override
   public void b(dn var1) {
      super.b(☃);

      for (int ☃ = 0; ☃ < 4; ☃++) {
         String ☃x = eu.a.a(this.a[☃]);
         ☃.a("Text" + (☃ + 1), ☃x);
      }

      this.i.b(☃);
   }

   @Override
   public void a(dn var1) {
      this.g = false;
      super.a(☃);
      m ☃ = new m() {
         @Override
         public String e_() {
            return "Sign";
         }

         @Override
         public eu f_() {
            return new fa(this.e_());
         }

         @Override
         public void a(eu var1) {
         }

         @Override
         public boolean a(int var1, String var2) {
            return true;
         }

         @Override
         public cj c() {
            return aln.this.c;
         }

         @Override
         public aui d() {
            return new aui(aln.this.c.n() + 0.5, aln.this.c.o() + 0.5, aln.this.c.p() + 0.5);
         }

         @Override
         public adm e() {
            return aln.this.b;
         }

         @Override
         public pk f() {
            return null;
         }

         @Override
         public boolean u_() {
            return false;
         }

         @Override
         public void a(n.a var1, int var2) {
         }
      };

      for (int ☃x = 0; ☃x < 4; ☃x++) {
         String ☃xx = ☃.j("Text" + (☃x + 1));

         try {
            eu ☃xxx = eu.a.a(☃xx);

            try {
               this.a[☃x] = ev.a(☃, ☃xxx, null);
            } catch (bz var7) {
               this.a[☃x] = ☃xxx;
            }
         } catch (JsonParseException var8) {
            this.a[☃x] = new fa(☃xx);
         }
      }

      this.i.a(☃);
   }

   @Override
   public ff y_() {
      eu[] ☃ = new eu[4];
      System.arraycopy(this.a, 0, ☃, 0, 4);
      return new hw(this.b, this.c, ☃);
   }

   @Override
   public boolean F() {
      return true;
   }

   public boolean b() {
      return this.g;
   }

   public void a(boolean var1) {
      this.g = ☃;
      if (!☃) {
         this.h = null;
      }
   }

   public void a(wn var1) {
      this.h = ☃;
   }

   public wn c() {
      return this.h;
   }

   public boolean b(final wn var1) {
      m ☃ = new m() {
         @Override
         public String e_() {
            return ☃.e_();
         }

         @Override
         public eu f_() {
            return ☃.f_();
         }

         @Override
         public void a(eu var1x) {
         }

         @Override
         public boolean a(int var1x, String var2) {
            return ☃ <= 2;
         }

         @Override
         public cj c() {
            return aln.this.c;
         }

         @Override
         public aui d() {
            return new aui(aln.this.c.n() + 0.5, aln.this.c.o() + 0.5, aln.this.c.p() + 0.5);
         }

         @Override
         public adm e() {
            return ☃.e();
         }

         @Override
         public pk f() {
            return ☃;
         }

         @Override
         public boolean u_() {
            return false;
         }

         @Override
         public void a(n.a var1x, int var2) {
            aln.this.i.a(this, ☃, ☃);
         }
      };

      for (int ☃x = 0; ☃x < this.a.length; ☃x++) {
         ez ☃xx = this.a[☃x] == null ? null : this.a[☃x].b();
         if (☃xx != null && ☃xx.h() != null) {
            et ☃xxx = ☃xx.h();
            if (☃xxx.a() == et.a.c) {
               MinecraftServer.N().P().a(☃, ☃xxx.b());
            }
         }
      }

      return true;
   }

   public n d() {
      return this.i;
   }
}

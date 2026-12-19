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
      super.b(snowman);

      for (int snowman = 0; snowman < 4; snowman++) {
         String snowmanx = eu.a.a(this.a[snowman]);
         snowman.a("Text" + (snowman + 1), snowmanx);
      }

      this.i.b(snowman);
   }

   @Override
   public void a(dn var1) {
      this.g = false;
      super.a(snowman);
      m snowman = new m() {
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

      for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
         String snowmanxx = snowman.j("Text" + (snowmanx + 1));

         try {
            eu snowmanxxx = eu.a.a(snowmanxx);

            try {
               this.a[snowmanx] = ev.a(snowman, snowmanxxx, null);
            } catch (bz var7) {
               this.a[snowmanx] = snowmanxxx;
            }
         } catch (JsonParseException var8) {
            this.a[snowmanx] = new fa(snowmanxx);
         }
      }

      this.i.a(snowman);
   }

   @Override
   public ff y_() {
      eu[] snowman = new eu[4];
      System.arraycopy(this.a, 0, snowman, 0, 4);
      return new hw(this.b, this.c, snowman);
   }

   @Override
   public boolean F() {
      return true;
   }

   public boolean b() {
      return this.g;
   }

   public void a(boolean var1) {
      this.g = snowman;
      if (!snowman) {
         this.h = null;
      }
   }

   public void a(wn var1) {
      this.h = snowman;
   }

   public wn c() {
      return this.h;
   }

   public boolean b(final wn var1) {
      m snowman = new m() {
         @Override
         public String e_() {
            return snowman.e_();
         }

         @Override
         public eu f_() {
            return snowman.f_();
         }

         @Override
         public void a(eu var1x) {
         }

         @Override
         public boolean a(int var1x, String var2) {
            return snowman <= 2;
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
            return snowman.e();
         }

         @Override
         public pk f() {
            return snowman;
         }

         @Override
         public boolean u_() {
            return false;
         }

         @Override
         public void a(n.a var1x, int var2) {
            aln.this.i.a(this, snowman, snowman);
         }
      };

      for (int snowmanx = 0; snowmanx < this.a.length; snowmanx++) {
         ez snowmanxx = this.a[snowmanx] == null ? null : this.a[snowmanx].b();
         if (snowmanxx != null && snowmanxx.h() != null) {
            et snowmanxxx = snowmanxx.h();
            if (snowmanxxx.a() == et.a.c) {
               MinecraftServer.N().P().a(snowman, snowmanxxx.b());
            }
         }
      }

      return true;
   }

   public n d() {
      return this.i;
   }
}

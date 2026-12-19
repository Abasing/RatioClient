import io.netty.buffer.ByteBuf;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public abstract class adc implements m {
   private static final SimpleDateFormat a = new SimpleDateFormat("HH:mm:ss");
   private int b;
   private boolean c = true;
   private eu d = null;
   private String e = "";
   private String f = "@";
   private final n g = new n();

   public int j() {
      return this.b;
   }

   public eu k() {
      return this.d;
   }

   public void a(dn var1) {
      ☃.a("Command", this.e);
      ☃.a("SuccessCount", this.b);
      ☃.a("CustomName", this.f);
      ☃.a("TrackOutput", this.c);
      if (this.d != null && this.c) {
         ☃.a("LastOutput", eu.a.a(this.d));
      }

      this.g.b(☃);
   }

   public void b(dn var1) {
      this.e = ☃.j("Command");
      this.b = ☃.f("SuccessCount");
      if (☃.b("CustomName", 8)) {
         this.f = ☃.j("CustomName");
      }

      if (☃.b("TrackOutput", 1)) {
         this.c = ☃.n("TrackOutput");
      }

      if (☃.b("LastOutput", 8) && this.c) {
         this.d = eu.a.a(☃.j("LastOutput"));
      }

      this.g.a(☃);
   }

   @Override
   public boolean a(int var1, String var2) {
      return ☃ <= 2;
   }

   public void a(String var1) {
      this.e = ☃;
      this.b = 0;
   }

   public String l() {
      return this.e;
   }

   public void a(adm var1) {
      if (☃.D) {
         this.b = 0;
      }

      MinecraftServer ☃ = MinecraftServer.N();
      if (☃ != null && ☃.O() && ☃.al()) {
         l ☃x = ☃.P();

         try {
            this.d = null;
            this.b = ☃x.a(this, this.e);
         } catch (Throwable var7) {
            b ☃xx = b.a(var7, "Executing command block");
            c ☃xxx = ☃xx.a("Command to be executed");
            ☃xxx.a("Command", new Callable<String>() {
               public String a() throws Exception {
                  return adc.this.l();
               }
            });
            ☃xxx.a("Name", new Callable<String>() {
               public String a() throws Exception {
                  return adc.this.e_();
               }
            });
            throw new e(☃xx);
         }
      } else {
         this.b = 0;
      }
   }

   @Override
   public String e_() {
      return this.f;
   }

   @Override
   public eu f_() {
      return new fa(this.e_());
   }

   public void b(String var1) {
      this.f = ☃;
   }

   @Override
   public void a(eu var1) {
      if (this.c && this.e() != null && !this.e().D) {
         this.d = new fa("[" + a.format(new Date()) + "] ").a(☃);
         this.h();
      }
   }

   @Override
   public boolean u_() {
      MinecraftServer ☃ = MinecraftServer.N();
      return ☃ == null || !☃.O() || ☃.d[0].Q().b("commandBlockOutput");
   }

   @Override
   public void a(n.a var1, int var2) {
      this.g.a(this, ☃, ☃);
   }

   public abstract void h();

   public abstract int i();

   public abstract void a(ByteBuf var1);

   public void b(eu var1) {
      this.d = ☃;
   }

   public void a(boolean var1) {
      this.c = ☃;
   }

   public boolean m() {
      return this.c;
   }

   public boolean a(wn var1) {
      if (!☃.bA.d) {
         return false;
      } else {
         if (☃.e().D) {
            ☃.a(this);
         }

         return true;
      }
   }

   public n n() {
      return this.g;
   }
}

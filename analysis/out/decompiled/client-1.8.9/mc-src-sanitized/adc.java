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
      snowman.a("Command", this.e);
      snowman.a("SuccessCount", this.b);
      snowman.a("CustomName", this.f);
      snowman.a("TrackOutput", this.c);
      if (this.d != null && this.c) {
         snowman.a("LastOutput", eu.a.a(this.d));
      }

      this.g.b(snowman);
   }

   public void b(dn var1) {
      this.e = snowman.j("Command");
      this.b = snowman.f("SuccessCount");
      if (snowman.b("CustomName", 8)) {
         this.f = snowman.j("CustomName");
      }

      if (snowman.b("TrackOutput", 1)) {
         this.c = snowman.n("TrackOutput");
      }

      if (snowman.b("LastOutput", 8) && this.c) {
         this.d = eu.a.a(snowman.j("LastOutput"));
      }

      this.g.a(snowman);
   }

   @Override
   public boolean a(int var1, String var2) {
      return snowman <= 2;
   }

   public void a(String var1) {
      this.e = snowman;
      this.b = 0;
   }

   public String l() {
      return this.e;
   }

   public void a(adm var1) {
      if (snowman.D) {
         this.b = 0;
      }

      MinecraftServer snowman = MinecraftServer.N();
      if (snowman != null && snowman.O() && snowman.al()) {
         l snowmanx = snowman.P();

         try {
            this.d = null;
            this.b = snowmanx.a(this, this.e);
         } catch (Throwable var7) {
            b snowmanxx = b.a(var7, "Executing command block");
            c snowmanxxx = snowmanxx.a("Command to be executed");
            snowmanxxx.a("Command", new Callable<String>() {
               public String a() throws Exception {
                  return adc.this.l();
               }
            });
            snowmanxxx.a("Name", new Callable<String>() {
               public String a() throws Exception {
                  return adc.this.e_();
               }
            });
            throw new e(snowmanxx);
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
      this.f = snowman;
   }

   @Override
   public void a(eu var1) {
      if (this.c && this.e() != null && !this.e().D) {
         this.d = new fa("[" + a.format(new Date()) + "] ").a(snowman);
         this.h();
      }
   }

   @Override
   public boolean u_() {
      MinecraftServer snowman = MinecraftServer.N();
      return snowman == null || !snowman.O() || snowman.d[0].Q().b("commandBlockOutput");
   }

   @Override
   public void a(n.a var1, int var2) {
      this.g.a(this, snowman, snowman);
   }

   public abstract void h();

   public abstract int i();

   public abstract void a(ByteBuf var1);

   public void b(eu var1) {
      this.d = snowman;
   }

   public void a(boolean var1) {
      this.c = snowman;
   }

   public boolean m() {
      return this.c;
   }

   public boolean a(wn var1) {
      if (!snowman.bA.d) {
         return false;
      } else {
         if (snowman.e().D) {
            snowman.a(this);
         }

         return true;
      }
   }

   public n n() {
      return this.g;
   }
}

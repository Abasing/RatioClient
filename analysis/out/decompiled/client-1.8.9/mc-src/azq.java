import com.google.gson.JsonParseException;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azq extends azp {
   private static final Logger c = LogManager.getLogger();
   private final bnk d = this.a.R().a;
   private final jy e;

   public azq(azo var1) {
      super(☃);

      blz ☃;
      try {
         ☃ = new blz(this.d.a());
      } catch (IOException var4) {
         ☃ = bml.a;
      }

      this.e = this.a.P().a("texturepackicon", ☃);
   }

   @Override
   protected int a() {
      return 1;
   }

   @Override
   protected String b() {
      try {
         boj ☃ = this.d.a(this.a.R().b, "pack");
         if (☃ != null) {
            return ☃.a().d();
         }
      } catch (JsonParseException var2) {
         c.error("Couldn't load metadata info", var2);
      } catch (IOException var3) {
         c.error("Couldn't load metadata info", var3);
      }

      return a.m + "Missing " + "pack.mcmeta" + " :(";
   }

   @Override
   protected boolean f() {
      return false;
   }

   @Override
   protected boolean g() {
      return false;
   }

   @Override
   protected boolean h() {
      return false;
   }

   @Override
   protected boolean i() {
      return false;
   }

   @Override
   protected String c() {
      return "Default";
   }

   @Override
   protected void d() {
      this.a.P().a(this.e);
   }

   @Override
   protected boolean e() {
      return false;
   }
}

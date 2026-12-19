import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import org.apache.commons.io.IOUtils;

public class bno implements bnh {
   private final Map<String, bnw> a = Maps.newHashMap();
   private final String b;
   private final jy c;
   private final InputStream d;
   private final InputStream e;
   private final bny f;
   private boolean g;
   private JsonObject h;

   public bno(String var1, jy var2, InputStream var3, InputStream var4, bny var5) {
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.f = ☃;
   }

   @Override
   public jy a() {
      return this.c;
   }

   @Override
   public InputStream b() {
      return this.d;
   }

   @Override
   public boolean c() {
      return this.e != null;
   }

   @Override
   public <T extends bnw> T a(String var1) {
      if (!this.c()) {
         return null;
      } else {
         if (this.h == null && !this.g) {
            this.g = true;
            BufferedReader ☃ = null;

            try {
               ☃ = new BufferedReader(new InputStreamReader(this.e));
               this.h = new JsonParser().parse(☃).getAsJsonObject();
            } finally {
               IOUtils.closeQuietly(☃);
            }
         }

         T ☃ = (T)this.a.get(☃);
         if (☃ == null) {
            ☃ = this.f.a(☃, this.h);
         }

         return ☃;
      }
   }

   @Override
   public String d() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof bno)) {
         return false;
      } else {
         bno ☃ = (bno)☃;
         if (this.c != null ? this.c.equals(☃.c) : ☃.c == null) {
            return this.b != null ? this.b.equals(☃.b) : ☃.b == null;
         } else {
            return false;
         }
      }
   }

   @Override
   public int hashCode() {
      int ☃ = this.b != null ? this.b.hashCode() : 0;
      return 31 * ☃ + (this.c != null ? this.c.hashCode() : 0);
   }
}

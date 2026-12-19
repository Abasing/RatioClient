import com.google.gson.JsonObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class ls<T> extends ma<T> {
   public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
   protected final Date b;
   protected final String c;
   protected final Date d;
   protected final String e;

   public ls(T var1, Date var2, String var3, Date var4, String var5) {
      super(☃);
      this.b = ☃ == null ? new Date() : ☃;
      this.c = ☃ == null ? "(Unknown)" : ☃;
      this.d = ☃;
      this.e = ☃ == null ? "Banned by an operator." : ☃;
   }

   protected ls(T var1, JsonObject var2) {
      super(☃, ☃);

      Date ☃;
      try {
         ☃ = ☃.has("created") ? a.parse(☃.get("created").getAsString()) : new Date();
      } catch (ParseException var7) {
         ☃ = new Date();
      }

      this.b = ☃;
      this.c = ☃.has("source") ? ☃.get("source").getAsString() : "(Unknown)";

      Date ☃x;
      try {
         ☃x = ☃.has("expires") ? a.parse(☃.get("expires").getAsString()) : null;
      } catch (ParseException var6) {
         ☃x = null;
      }

      this.d = ☃x;
      this.e = ☃.has("reason") ? ☃.get("reason").getAsString() : "Banned by an operator.";
   }

   public Date c() {
      return this.d;
   }

   public String d() {
      return this.e;
   }

   @Override
   boolean e() {
      return this.d == null ? false : this.d.before(new Date());
   }

   @Override
   protected void a(JsonObject var1) {
      ☃.addProperty("created", a.format(this.b));
      ☃.addProperty("source", this.c);
      ☃.addProperty("expires", this.d == null ? "forever" : a.format(this.d));
      ☃.addProperty("reason", this.e);
   }
}

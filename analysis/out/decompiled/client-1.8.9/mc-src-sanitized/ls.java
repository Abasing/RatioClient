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
      super(snowman);
      this.b = snowman == null ? new Date() : snowman;
      this.c = snowman == null ? "(Unknown)" : snowman;
      this.d = snowman;
      this.e = snowman == null ? "Banned by an operator." : snowman;
   }

   protected ls(T var1, JsonObject var2) {
      super(snowman, snowman);

      Date snowman;
      try {
         snowman = snowman.has("created") ? a.parse(snowman.get("created").getAsString()) : new Date();
      } catch (ParseException var7) {
         snowman = new Date();
      }

      this.b = snowman;
      this.c = snowman.has("source") ? snowman.get("source").getAsString() : "(Unknown)";

      Date snowmanx;
      try {
         snowmanx = snowman.has("expires") ? a.parse(snowman.get("expires").getAsString()) : null;
      } catch (ParseException var6) {
         snowmanx = null;
      }

      this.d = snowmanx;
      this.e = snowman.has("reason") ? snowman.get("reason").getAsString() : "Banned by an operator.";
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
      snowman.addProperty("created", a.format(this.b));
      snowman.addProperty("source", this.c);
      snowman.addProperty("expires", this.d == null ? "forever" : a.format(this.d));
      snowman.addProperty("reason", this.e);
   }
}

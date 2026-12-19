package mc;
import net.badlion.a.db;

public class ie implements ff<ic> {
   private String a;

   public ie() {
   }

   public ie(String var1) {
      int var2 = db.getInstance().getActiveModProfile().getChat().bdI();
      if (var1.length() > var2) {
         var1 = var1.substring(0, var2);
      }

      this.a = var1;
   }

   public void a(em var1) {
      this.a = var1.c(100);
   }

   public void b(em var1) {
      var1.a(this.a);
   }

   public void a(ic var1) {
      var1.a(this);
   }

   public String a() {
      return this.a;
   }
}

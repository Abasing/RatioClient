public class axr extends axu implements nu {
   private String a = "";
   private String f = "";
   private int g;
   private boolean h;

   @Override
   public void a(String var1) {
      this.b(snowman);
   }

   @Override
   public void b(String var1) {
      this.a = snowman;
      this.c("Working...");
   }

   @Override
   public void c(String var1) {
      this.f = snowman;
      this.a(0);
   }

   @Override
   public void a(int var1) {
      this.g = snowman;
   }

   @Override
   public void a() {
      this.h = true;
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.h) {
         if (!this.j.al()) {
            this.j.a(null);
         }
      } else {
         this.c();
         this.a(this.q, this.a, this.l / 2, 70, 16777215);
         this.a(this.q, this.f + " " + this.g + "%", this.l / 2, 90, 16777215);
         super.a(snowman, snowman, snowman);
      }
   }
}

package mc;
public class bou implements bnj {
   private db<bov, boq> a;
   private final bmh b;
   private final bgc c;
   private boq d;
   private boolean antiXray;
   public bot modelBakery;

   public bou(bmh var1) {
      this.b = var1;
      this.c = new bgc(this);
   }

   public void a(bni var1) {
      bot var2 = new bot(var1, this.b, this.c);
      this.modelBakery = var2;
      this.a = var2.a();
      this.d = (boq)this.a.a(bot.a);
      this.c.c();
   }

   public boq a(bov var1) {
      if (var1 == null) {
         return this.d;
      } else {
         boq var2 = null;
         if (this.antiXray) {
            var2 = (boq)this.a.a(new bov(new jy(var1.b(), var1.a() + "_antixray"), var1.c()));
         }

         if (var2 == null) {
            var2 = (boq)this.a.a(var1);
         }

         return var2 == null ? this.d : var2;
      }
   }

   public boq a() {
      return this.d;
   }

   public bmh b() {
      return this.b;
   }

   public bgc c() {
      return this.c;
   }

   public void setAntiXray(boolean var1) {
      if (this.antiXray != var1) {
         this.antiXray = var1;
         if (this.a != null) {
            this.c.c();
         }
      }
   }
}

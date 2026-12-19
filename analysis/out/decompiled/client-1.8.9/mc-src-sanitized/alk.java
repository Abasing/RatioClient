public abstract class alk extends akw implements ol, oo {
   private on a;

   public alk() {
      this.a = on.a;
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.a = on.b(snowman);
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      if (this.a != null) {
         this.a.a(snowman);
      }
   }

   @Override
   public boolean r_() {
      return this.a != null && !this.a.a();
   }

   @Override
   public on i() {
      return this.a;
   }

   @Override
   public void a(on var1) {
      this.a = snowman;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }
}

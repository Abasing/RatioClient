public abstract class alk extends akw implements ol, oo {
   private on a;

   public alk() {
      this.a = on.a;
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.a = on.b(☃);
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      if (this.a != null) {
         this.a.a(☃);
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
      this.a = ☃;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }
}

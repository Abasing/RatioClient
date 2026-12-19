public class xp implements og {
   private final zx[] a;
   private final int b;
   private final int c;
   private final xi d;

   public xp(xi var1, int var2, int var3) {
      int snowman = snowman * snowman;
      this.a = new zx[snowman];
      this.d = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public int o_() {
      return this.a.length;
   }

   @Override
   public zx a(int var1) {
      return snowman >= this.o_() ? null : this.a[snowman];
   }

   public zx c(int var1, int var2) {
      return snowman >= 0 && snowman < this.b && snowman >= 0 && snowman <= this.c ? this.a(snowman + snowman * this.b) : null;
   }

   @Override
   public String e_() {
      return "container.crafting";
   }

   @Override
   public boolean l_() {
      return false;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public zx b(int var1) {
      if (this.a[snowman] != null) {
         zx snowman = this.a[snowman];
         this.a[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.a[snowman] != null) {
         if (this.a[snowman].b <= snowman) {
            zx snowman = this.a[snowman];
            this.a[snowman] = null;
            this.d.a(this);
            return snowman;
         } else {
            zx snowman = this.a[snowman].a(snowman);
            if (this.a[snowman].b == 0) {
               this.a[snowman] = null;
            }

            this.d.a(this);
            return snowman;
         }
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.a[snowman] = snowman;
      this.d.a(this);
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public void p_() {
   }

   @Override
   public boolean a(wn var1) {
      return true;
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman] = null;
      }
   }

   public int h() {
      return this.c;
   }

   public int i() {
      return this.b;
   }
}

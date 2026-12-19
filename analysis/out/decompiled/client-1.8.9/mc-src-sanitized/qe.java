public abstract class qe implements qb {
   private final qb a;
   private final String b;
   private final double c;
   private boolean d;

   protected qe(qb var1, String var2, double var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      if (snowman == null) {
         throw new IllegalArgumentException("Name cannot be null!");
      }
   }

   @Override
   public String a() {
      return this.b;
   }

   @Override
   public double b() {
      return this.c;
   }

   @Override
   public boolean c() {
      return this.d;
   }

   public qe a(boolean var1) {
      this.d = snowman;
      return this;
   }

   @Override
   public qb d() {
      return this.a;
   }

   @Override
   public int hashCode() {
      return this.b.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return snowman instanceof qb && this.b.equals(((qb)snowman).a());
   }
}

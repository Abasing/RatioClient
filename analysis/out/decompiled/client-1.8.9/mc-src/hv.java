import java.io.IOException;

public class hv implements ff<fj> {
   private hv.a a;
   private eu b;
   private int c;
   private int d;
   private int e;

   public hv() {
   }

   public hv(hv.a var1, eu var2) {
      this(☃, ☃, -1, -1, -1);
   }

   public hv(int var1, int var2, int var3) {
      this(hv.a.c, null, ☃, ☃, ☃);
   }

   public hv(hv.a var1, eu var2, int var3, int var4, int var5) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.a(hv.a.class);
      if (this.a == hv.a.a || this.a == hv.a.b) {
         this.b = ☃.d();
      }

      if (this.a == hv.a.c) {
         this.c = ☃.readInt();
         this.d = ☃.readInt();
         this.e = ☃.readInt();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      if (this.a == hv.a.a || this.a == hv.a.b) {
         ☃.a(this.b);
      }

      if (this.a == hv.a.c) {
         ☃.writeInt(this.c);
         ☃.writeInt(this.d);
         ☃.writeInt(this.e);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public hv.a a() {
      return this.a;
   }

   public eu b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public int e() {
      return this.e;
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;

      public static hv.a a(String var0) {
         for (hv.a ☃ : values()) {
            if (☃.name().equalsIgnoreCase(☃)) {
               return ☃;
            }
         }

         return a;
      }

      public static String[] a() {
         String[] ☃ = new String[values().length];
         int ☃x = 0;

         for (hv.a ☃xx : values()) {
            ☃[☃x++] = ☃xx.name().toLowerCase();
         }

         return ☃;
      }
   }
}

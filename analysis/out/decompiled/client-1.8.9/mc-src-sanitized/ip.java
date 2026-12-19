import java.io.IOException;

public class ip implements ff<ic> {
   protected double a;
   protected double b;
   protected double c;
   protected float d;
   protected float e;
   protected boolean f;
   protected boolean g;
   protected boolean h;

   public ip() {
   }

   public ip(boolean var1) {
      this.f = snowman;
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.f = snowman.readUnsignedByte() != 0;
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.f ? 1 : 0);
   }

   public double a() {
      return this.a;
   }

   public double b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public float d() {
      return this.d;
   }

   public float e() {
      return this.e;
   }

   public boolean f() {
      return this.f;
   }

   public boolean g() {
      return this.g;
   }

   public boolean h() {
      return this.h;
   }

   public void a(boolean var1) {
      this.g = snowman;
   }

   public static class a extends ip {
      public a() {
         this.g = true;
      }

      public a(double var1, double var3, double var5, boolean var7) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.f = snowman;
         this.g = true;
      }

      @Override
      public void a(em var1) throws IOException {
         this.a = snowman.readDouble();
         this.b = snowman.readDouble();
         this.c = snowman.readDouble();
         super.a(snowman);
      }

      @Override
      public void b(em var1) throws IOException {
         snowman.writeDouble(this.a);
         snowman.writeDouble(this.b);
         snowman.writeDouble(this.c);
         super.b(snowman);
      }
   }

   public static class b extends ip {
      public b() {
         this.g = true;
         this.h = true;
      }

      public b(double var1, double var3, double var5, float var7, float var8, boolean var9) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
         this.h = true;
         this.g = true;
      }

      @Override
      public void a(em var1) throws IOException {
         this.a = snowman.readDouble();
         this.b = snowman.readDouble();
         this.c = snowman.readDouble();
         this.d = snowman.readFloat();
         this.e = snowman.readFloat();
         super.a(snowman);
      }

      @Override
      public void b(em var1) throws IOException {
         snowman.writeDouble(this.a);
         snowman.writeDouble(this.b);
         snowman.writeDouble(this.c);
         snowman.writeFloat(this.d);
         snowman.writeFloat(this.e);
         super.b(snowman);
      }
   }

   public static class c extends ip {
      public c() {
         this.h = true;
      }

      public c(float var1, float var2, boolean var3) {
         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
         this.h = true;
      }

      @Override
      public void a(em var1) throws IOException {
         this.d = snowman.readFloat();
         this.e = snowman.readFloat();
         super.a(snowman);
      }

      @Override
      public void b(em var1) throws IOException {
         snowman.writeFloat(this.d);
         snowman.writeFloat(this.e);
         super.b(snowman);
      }
   }
}

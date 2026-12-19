import java.io.IOException;

public class gr implements ff<fj> {
   private cy a;
   private float b;
   private float c;
   private float d;
   private float e;
   private float f;
   private float g;
   private float h;
   private int i;
   private boolean j;
   private int[] k;

   public gr() {
   }

   public gr(cy var1, boolean var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int... var11) {
      this.a = snowman;
      this.j = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
      this.k = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = cy.a(snowman.readInt());
      if (this.a == null) {
         this.a = cy.J;
      }

      this.j = snowman.readBoolean();
      this.b = snowman.readFloat();
      this.c = snowman.readFloat();
      this.d = snowman.readFloat();
      this.e = snowman.readFloat();
      this.f = snowman.readFloat();
      this.g = snowman.readFloat();
      this.h = snowman.readFloat();
      this.i = snowman.readInt();
      int snowman = this.a.d();
      this.k = new int[snowman];

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.k[snowmanx] = snowman.e();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a.c());
      snowman.writeBoolean(this.j);
      snowman.writeFloat(this.b);
      snowman.writeFloat(this.c);
      snowman.writeFloat(this.d);
      snowman.writeFloat(this.e);
      snowman.writeFloat(this.f);
      snowman.writeFloat(this.g);
      snowman.writeFloat(this.h);
      snowman.writeInt(this.i);
      int snowman = this.a.d();

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         snowman.b(this.k[snowmanx]);
      }
   }

   public cy a() {
      return this.a;
   }

   public boolean b() {
      return this.j;
   }

   public double c() {
      return this.b;
   }

   public double d() {
      return this.c;
   }

   public double e() {
      return this.d;
   }

   public float f() {
      return this.e;
   }

   public float g() {
      return this.f;
   }

   public float h() {
      return this.g;
   }

   public float i() {
      return this.h;
   }

   public int j() {
      return this.i;
   }

   public int[] k() {
      return this.k;
   }

   public void a(fj var1) {
      snowman.a(this);
   }
}

import java.io.IOException;

public class gt implements ff<fj> {
   private int a;
   private boolean b;
   private adp.a c;
   private int d;
   private oj e;
   private int f;
   private adr g;
   private boolean h;

   public gt() {
   }

   public gt(int var1, adp.a var2, boolean var3, int var4, oj var5, int var6, adr var7, boolean var8) {
      this.a = snowman;
      this.d = snowman;
      this.e = snowman;
      this.c = snowman;
      this.f = snowman;
      this.b = snowman;
      this.g = snowman;
      this.h = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readInt();
      int snowman = snowman.readUnsignedByte();
      this.b = (snowman & 8) == 8;
      snowman &= -9;
      this.c = adp.a.a(snowman);
      this.d = snowman.readByte();
      this.e = oj.a(snowman.readUnsignedByte());
      this.f = snowman.readUnsignedByte();
      this.g = adr.a(snowman.c(16));
      if (this.g == null) {
         this.g = adr.b;
      }

      this.h = snowman.readBoolean();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a);
      int snowman = this.c.a();
      if (this.b) {
         snowman |= 8;
      }

      snowman.writeByte(snowman);
      snowman.writeByte(this.d);
      snowman.writeByte(this.e.a());
      snowman.writeByte(this.f);
      snowman.a(this.g.a());
      snowman.writeBoolean(this.h);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public boolean b() {
      return this.b;
   }

   public adp.a c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public oj e() {
      return this.e;
   }

   public int f() {
      return this.f;
   }

   public adr g() {
      return this.g;
   }

   public boolean h() {
      return this.h;
   }
}

import java.io.IOException;
import java.util.List;

public class fn implements ff<fj> {
   private int a;
   private int b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;
   private int h;
   private byte i;
   private byte j;
   private byte k;
   private pz l;
   private List<pz.a> m;

   public fn() {
   }

   public fn(pr var1) {
      this.a = snowman.F();
      this.b = (byte)pm.a(snowman);
      this.c = ns.c(snowman.s * 32.0);
      this.d = ns.c(snowman.t * 32.0);
      this.e = ns.c(snowman.u * 32.0);
      this.i = (byte)(snowman.y * 256.0F / 360.0F);
      this.j = (byte)(snowman.z * 256.0F / 360.0F);
      this.k = (byte)(snowman.aK * 256.0F / 360.0F);
      double snowman = 3.9;
      double snowmanx = snowman.v;
      double snowmanxx = snowman.w;
      double snowmanxxx = snowman.x;
      if (snowmanx < -snowman) {
         snowmanx = -snowman;
      }

      if (snowmanxx < -snowman) {
         snowmanxx = -snowman;
      }

      if (snowmanxxx < -snowman) {
         snowmanxxx = -snowman;
      }

      if (snowmanx > snowman) {
         snowmanx = snowman;
      }

      if (snowmanxx > snowman) {
         snowmanxx = snowman;
      }

      if (snowmanxxx > snowman) {
         snowmanxxx = snowman;
      }

      this.f = (int)(snowmanx * 8000.0);
      this.g = (int)(snowmanxx * 8000.0);
      this.h = (int)(snowmanxxx * 8000.0);
      this.l = snowman.H();
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.readByte() & 255;
      this.c = snowman.readInt();
      this.d = snowman.readInt();
      this.e = snowman.readInt();
      this.i = snowman.readByte();
      this.j = snowman.readByte();
      this.k = snowman.readByte();
      this.f = snowman.readShort();
      this.g = snowman.readShort();
      this.h = snowman.readShort();
      this.m = pz.b(snowman);
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeByte(this.b & 0xFF);
      snowman.writeInt(this.c);
      snowman.writeInt(this.d);
      snowman.writeInt(this.e);
      snowman.writeByte(this.i);
      snowman.writeByte(this.j);
      snowman.writeByte(this.k);
      snowman.writeShort(this.f);
      snowman.writeShort(this.g);
      snowman.writeShort(this.h);
      this.l.a(snowman);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public List<pz.a> a() {
      if (this.m == null) {
         this.m = this.l.c();
      }

      return this.m;
   }

   public int b() {
      return this.a;
   }

   public int c() {
      return this.b;
   }

   public int d() {
      return this.c;
   }

   public int e() {
      return this.d;
   }

   public int f() {
      return this.e;
   }

   public int g() {
      return this.f;
   }

   public int h() {
      return this.g;
   }

   public int i() {
      return this.h;
   }

   public byte j() {
      return this.i;
   }

   public byte k() {
      return this.j;
   }

   public byte l() {
      return this.k;
   }
}

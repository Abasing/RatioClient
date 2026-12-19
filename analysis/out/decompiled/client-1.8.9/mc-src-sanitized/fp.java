import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class fp implements ff<fj> {
   private int a;
   private UUID b;
   private int c;
   private int d;
   private int e;
   private byte f;
   private byte g;
   private int h;
   private pz i;
   private List<pz.a> j;

   public fp() {
   }

   public fp(wn var1) {
      this.a = snowman.F();
      this.b = snowman.cd().getId();
      this.c = ns.c(snowman.s * 32.0);
      this.d = ns.c(snowman.t * 32.0);
      this.e = ns.c(snowman.u * 32.0);
      this.f = (byte)(snowman.y * 256.0F / 360.0F);
      this.g = (byte)(snowman.z * 256.0F / 360.0F);
      zx snowman = snowman.bi.h();
      this.h = snowman == null ? 0 : zw.b(snowman.b());
      this.i = snowman.H();
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.g();
      this.c = snowman.readInt();
      this.d = snowman.readInt();
      this.e = snowman.readInt();
      this.f = snowman.readByte();
      this.g = snowman.readByte();
      this.h = snowman.readShort();
      this.j = pz.b(snowman);
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.a(this.b);
      snowman.writeInt(this.c);
      snowman.writeInt(this.d);
      snowman.writeInt(this.e);
      snowman.writeByte(this.f);
      snowman.writeByte(this.g);
      snowman.writeShort(this.h);
      this.i.a(snowman);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public List<pz.a> a() {
      if (this.j == null) {
         this.j = this.i.c();
      }

      return this.j;
   }

   public int b() {
      return this.a;
   }

   public UUID c() {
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

   public byte g() {
      return this.f;
   }

   public byte h() {
      return this.g;
   }

   public int i() {
      return this.h;
   }
}

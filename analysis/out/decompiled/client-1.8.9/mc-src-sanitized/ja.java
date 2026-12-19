import java.io.IOException;

public class ja implements ff<ic> {
   private static final cj a = new cj(-1, -1, -1);
   private cj b;
   private int c;
   private zx d;
   private float e;
   private float f;
   private float g;

   public ja() {
   }

   public ja(zx var1) {
      this(a, 255, snowman, 0.0F, 0.0F, 0.0F);
   }

   public ja(cj var1, int var2, zx var3, float var4, float var5, float var6) {
      this.b = snowman;
      this.c = snowman;
      this.d = snowman != null ? snowman.k() : null;
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.b = snowman.c();
      this.c = snowman.readUnsignedByte();
      this.d = snowman.i();
      this.e = snowman.readUnsignedByte() / 16.0F;
      this.f = snowman.readUnsignedByte() / 16.0F;
      this.g = snowman.readUnsignedByte() / 16.0F;
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.b);
      snowman.writeByte(this.c);
      snowman.a(this.d);
      snowman.writeByte((int)(this.e * 16.0F));
      snowman.writeByte((int)(this.f * 16.0F));
      snowman.writeByte((int)(this.g * 16.0F));
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   public cj a() {
      return this.b;
   }

   public int b() {
      return this.c;
   }

   public zx c() {
      return this.d;
   }

   public float d() {
      return this.e;
   }

   public float e() {
      return this.f;
   }

   public float f() {
      return this.g;
   }
}

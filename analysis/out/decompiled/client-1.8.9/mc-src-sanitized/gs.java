import java.io.IOException;
import org.apache.commons.lang3.Validate;

public class gs implements ff<fj> {
   private String a;
   private int b;
   private int c = Integer.MAX_VALUE;
   private int d;
   private float e;
   private int f;

   public gs() {
   }

   public gs(String var1, double var2, double var4, double var6, float var8, float var9) {
      Validate.notNull(snowman, "name", new Object[0]);
      this.a = snowman;
      this.b = (int)(snowman * 8.0);
      this.c = (int)(snowman * 8.0);
      this.d = (int)(snowman * 8.0);
      this.e = snowman;
      this.f = (int)(snowman * 63.0F);
      snowman = ns.a(snowman, 0.0F, 255.0F);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(256);
      this.b = snowman.readInt();
      this.c = snowman.readInt();
      this.d = snowman.readInt();
      this.e = snowman.readFloat();
      this.f = snowman.readUnsignedByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeInt(this.b);
      snowman.writeInt(this.c);
      snowman.writeInt(this.d);
      snowman.writeFloat(this.e);
      snowman.writeByte(this.f);
   }

   public String a() {
      return this.a;
   }

   public double b() {
      return this.b / 8.0F;
   }

   public double c() {
      return this.c / 8.0F;
   }

   public double d() {
      return this.d / 8.0F;
   }

   public float e() {
      return this.e;
   }

   public float f() {
      return this.f / 63.0F;
   }

   public void a(fj var1) {
      snowman.a(this);
   }
}

import java.nio.Buffer;
import java.nio.FloatBuffer;

public class bib extends bid {
   private static bib e = new bib();
   private FloatBuffer f = avd.h(16);
   private FloatBuffer g = avd.h(16);
   private FloatBuffer h = avd.h(16);

   public static bid a() {
      e.b();
      return e;
   }

   private void a(float[] var1) {
      float ☃ = ns.c(☃[0] * ☃[0] + ☃[1] * ☃[1] + ☃[2] * ☃[2]);
      ☃[0] /= ☃;
      ☃[1] /= ☃;
      ☃[2] /= ☃;
      ☃[3] /= ☃;
   }

   public void b() {
      ((Buffer)this.f).clear();
      ((Buffer)this.g).clear();
      ((Buffer)this.h).clear();
      bfl.a(2983, this.f);
      bfl.a(2982, this.g);
      float[] ☃ = this.b;
      float[] ☃x = this.c;
      ((Buffer)this.f).flip().limit(16);
      this.f.get(☃);
      ((Buffer)this.g).flip().limit(16);
      this.g.get(☃x);
      this.d[0] = ☃x[0] * ☃[0] + ☃x[1] * ☃[4] + ☃x[2] * ☃[8] + ☃x[3] * ☃[12];
      this.d[1] = ☃x[0] * ☃[1] + ☃x[1] * ☃[5] + ☃x[2] * ☃[9] + ☃x[3] * ☃[13];
      this.d[2] = ☃x[0] * ☃[2] + ☃x[1] * ☃[6] + ☃x[2] * ☃[10] + ☃x[3] * ☃[14];
      this.d[3] = ☃x[0] * ☃[3] + ☃x[1] * ☃[7] + ☃x[2] * ☃[11] + ☃x[3] * ☃[15];
      this.d[4] = ☃x[4] * ☃[0] + ☃x[5] * ☃[4] + ☃x[6] * ☃[8] + ☃x[7] * ☃[12];
      this.d[5] = ☃x[4] * ☃[1] + ☃x[5] * ☃[5] + ☃x[6] * ☃[9] + ☃x[7] * ☃[13];
      this.d[6] = ☃x[4] * ☃[2] + ☃x[5] * ☃[6] + ☃x[6] * ☃[10] + ☃x[7] * ☃[14];
      this.d[7] = ☃x[4] * ☃[3] + ☃x[5] * ☃[7] + ☃x[6] * ☃[11] + ☃x[7] * ☃[15];
      this.d[8] = ☃x[8] * ☃[0] + ☃x[9] * ☃[4] + ☃x[10] * ☃[8] + ☃x[11] * ☃[12];
      this.d[9] = ☃x[8] * ☃[1] + ☃x[9] * ☃[5] + ☃x[10] * ☃[9] + ☃x[11] * ☃[13];
      this.d[10] = ☃x[8] * ☃[2] + ☃x[9] * ☃[6] + ☃x[10] * ☃[10] + ☃x[11] * ☃[14];
      this.d[11] = ☃x[8] * ☃[3] + ☃x[9] * ☃[7] + ☃x[10] * ☃[11] + ☃x[11] * ☃[15];
      this.d[12] = ☃x[12] * ☃[0] + ☃x[13] * ☃[4] + ☃x[14] * ☃[8] + ☃x[15] * ☃[12];
      this.d[13] = ☃x[12] * ☃[1] + ☃x[13] * ☃[5] + ☃x[14] * ☃[9] + ☃x[15] * ☃[13];
      this.d[14] = ☃x[12] * ☃[2] + ☃x[13] * ☃[6] + ☃x[14] * ☃[10] + ☃x[15] * ☃[14];
      this.d[15] = ☃x[12] * ☃[3] + ☃x[13] * ☃[7] + ☃x[14] * ☃[11] + ☃x[15] * ☃[15];
      float[] ☃xx = this.a[0];
      ☃xx[0] = this.d[3] - this.d[0];
      ☃xx[1] = this.d[7] - this.d[4];
      ☃xx[2] = this.d[11] - this.d[8];
      ☃xx[3] = this.d[15] - this.d[12];
      this.a(☃xx);
      float[] ☃xxx = this.a[1];
      ☃xxx[0] = this.d[3] + this.d[0];
      ☃xxx[1] = this.d[7] + this.d[4];
      ☃xxx[2] = this.d[11] + this.d[8];
      ☃xxx[3] = this.d[15] + this.d[12];
      this.a(☃xxx);
      float[] ☃xxxx = this.a[2];
      ☃xxxx[0] = this.d[3] + this.d[1];
      ☃xxxx[1] = this.d[7] + this.d[5];
      ☃xxxx[2] = this.d[11] + this.d[9];
      ☃xxxx[3] = this.d[15] + this.d[13];
      this.a(☃xxxx);
      float[] ☃xxxxx = this.a[3];
      ☃xxxxx[0] = this.d[3] - this.d[1];
      ☃xxxxx[1] = this.d[7] - this.d[5];
      ☃xxxxx[2] = this.d[11] - this.d[9];
      ☃xxxxx[3] = this.d[15] - this.d[13];
      this.a(☃xxxxx);
      float[] ☃xxxxxx = this.a[4];
      ☃xxxxxx[0] = this.d[3] - this.d[2];
      ☃xxxxxx[1] = this.d[7] - this.d[6];
      ☃xxxxxx[2] = this.d[11] - this.d[10];
      ☃xxxxxx[3] = this.d[15] - this.d[14];
      this.a(☃xxxxxx);
      float[] ☃xxxxxxx = this.a[5];
      ☃xxxxxxx[0] = this.d[3] + this.d[2];
      ☃xxxxxxx[1] = this.d[7] + this.d[6];
      ☃xxxxxxx[2] = this.d[11] + this.d[10];
      ☃xxxxxxx[3] = this.d[15] + this.d[14];
      this.a(☃xxxxxxx);
   }
}

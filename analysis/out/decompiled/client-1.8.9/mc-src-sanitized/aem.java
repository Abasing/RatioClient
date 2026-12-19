import com.google.common.collect.Lists;
import java.util.Random;

public class aem extends ady {
   protected ady aE;

   public aem(int var1, ady var2) {
      super(snowman);
      this.aE = snowman;
      this.a(snowman.ai, true);
      this.ah = snowman.ah + " M";
      this.ak = snowman.ak;
      this.al = snowman.al;
      this.am = snowman.am;
      this.an = snowman.an;
      this.ao = snowman.ao;
      this.ap = snowman.ap;
      this.aq = snowman.aq;
      this.ar = snowman.ar;
      this.ax = snowman.ax;
      this.ay = snowman.ay;
      this.au = Lists.newArrayList(snowman.au);
      this.at = Lists.newArrayList(snowman.at);
      this.aw = Lists.newArrayList(snowman.aw);
      this.av = Lists.newArrayList(snowman.av);
      this.ap = snowman.ap;
      this.aq = snowman.aq;
      this.an = snowman.an + 0.1F;
      this.ao = snowman.ao + 0.2F;
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      this.aE.as.a(snowman, snowman, this, snowman);
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      this.aE.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public float g() {
      return this.aE.g();
   }

   @Override
   public aoh a(Random var1) {
      return this.aE.a(snowman);
   }

   @Override
   public int c(cj var1) {
      return this.aE.c(snowman);
   }

   @Override
   public int b(cj var1) {
      return this.aE.b(snowman);
   }

   @Override
   public Class<? extends ady> l() {
      return this.aE.l();
   }

   @Override
   public boolean a(ady var1) {
      return this.aE.a(snowman);
   }

   @Override
   public ady.b m() {
      return this.aE.m();
   }
}

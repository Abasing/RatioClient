import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public class abo {
   private static final abo a = new abo();
   private Map<zx, zx> b = Maps.newHashMap();
   private Map<zx, Float> c = Maps.newHashMap();

   public static abo a() {
      return a;
   }

   private abo() {
      this.a(afi.p, new zx(zy.j), 0.7F);
      this.a(afi.o, new zx(zy.k), 1.0F);
      this.a(afi.ag, new zx(zy.i), 1.0F);
      this.a(afi.m, new zx(afi.w), 0.1F);
      this.a(zy.al, new zx(zy.am), 0.35F);
      this.a(zy.bi, new zx(zy.bj), 0.35F);
      this.a(zy.bk, new zx(zy.bl), 0.35F);
      this.a(zy.bo, new zx(zy.bp), 0.35F);
      this.a(zy.bm, new zx(zy.bn), 0.35F);
      this.a(afi.e, new zx(afi.b), 0.1F);
      this.a(new zx(afi.bf, 1, ajz.b), new zx(afi.bf, 1, ajz.O), 0.1F);
      this.a(zy.aI, new zx(zy.aH), 0.3F);
      this.a(afi.aL, new zx(afi.cz), 0.35F);
      this.a(afi.aK, new zx(zy.aW, 1, zd.n.b()), 0.2F);
      this.a(afi.r, new zx(zy.h, 1, 1), 0.15F);
      this.a(afi.s, new zx(zy.h, 1, 1), 0.15F);
      this.a(afi.bP, new zx(zy.bO), 1.0F);
      this.a(zy.bS, new zx(zy.bT), 0.35F);
      this.a(afi.aV, new zx(zy.cf), 0.1F);
      this.a(new zx(afi.v, 1, 1), new zx(afi.v, 1, 0), 0.15F);

      for (zp.a snowman : zp.a.values()) {
         if (snowman.g()) {
            this.a(new zx(zy.aU, 1, snowman.a()), new zx(zy.aV, 1, snowman.a()), 0.35F);
         }
      }

      this.a(afi.q, new zx(zy.h), 0.1F);
      this.a(afi.aC, new zx(zy.aC), 0.7F);
      this.a(afi.x, new zx(zy.aW, 1, zd.l.b()), 0.2F);
      this.a(afi.co, new zx(zy.cg), 0.2F);
   }

   public void a(afh var1, zx var2, float var3) {
      this.a(zw.a(snowman), snowman, snowman);
   }

   public void a(zw var1, zx var2, float var3) {
      this.a(new zx(snowman, 1, 32767), snowman, snowman);
   }

   public void a(zx var1, zx var2, float var3) {
      this.b.put(snowman, snowman);
      this.c.put(snowman, snowman);
   }

   public zx a(zx var1) {
      for (Entry<zx, zx> snowman : this.b.entrySet()) {
         if (this.a(snowman, snowman.getKey())) {
            return snowman.getValue();
         }
      }

      return null;
   }

   private boolean a(zx var1, zx var2) {
      return snowman.b() == snowman.b() && (snowman.i() == 32767 || snowman.i() == snowman.i());
   }

   public Map<zx, zx> b() {
      return this.b;
   }

   public float b(zx var1) {
      for (Entry<zx, Float> snowman : this.c.entrySet()) {
         if (this.a(snowman, snowman.getKey())) {
            return snowman.getValue();
         }
      }

      return 0.0F;
   }
}

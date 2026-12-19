import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;

public abstract class bbo {
   public float p;
   public boolean q;
   public boolean r = true;
   public List<bct> s = Lists.newArrayList();
   private Map<String, bcu> a = Maps.newHashMap();
   public int t = 64;
   public int u = 32;

   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
   }

   public void a(pr var1, float var2, float var3, float var4) {
   }

   public bct a(Random var1) {
      return this.s.get(☃.nextInt(this.s.size()));
   }

   protected void a(String var1, int var2, int var3) {
      this.a.put(☃, new bcu(☃, ☃));
   }

   public bcu a(String var1) {
      return this.a.get(☃);
   }

   public static void a(bct var0, bct var1) {
      ☃.f = ☃.f;
      ☃.g = ☃.g;
      ☃.h = ☃.h;
      ☃.c = ☃.c;
      ☃.d = ☃.d;
      ☃.e = ☃.e;
   }

   public void a(bbo var1) {
      this.p = ☃.p;
      this.q = ☃.q;
      this.r = ☃.r;
   }
}

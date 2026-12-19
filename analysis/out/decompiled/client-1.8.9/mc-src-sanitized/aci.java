import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class aci {
   private static final aci[] a = new aci[256];
   public static final aci[] b;
   private static final Map<jy, aci> E = Maps.newHashMap();
   public static final aci c = new acr(0, new jy("protection"), 10, 0);
   public static final aci d = new acr(1, new jy("fire_protection"), 5, 1);
   public static final aci e = new acr(2, new jy("feather_falling"), 5, 2);
   public static final aci f = new acr(3, new jy("blast_protection"), 2, 3);
   public static final aci g = new acr(4, new jy("projectile_protection"), 5, 4);
   public static final aci h = new acq(5, new jy("respiration"), 2);
   public static final aci i = new acv(6, new jy("aqua_affinity"), 2);
   public static final aci j = new acs(7, new jy("thorns"), 1);
   public static final aci k = new acu(8, new jy("depth_strider"), 2);
   public static final aci l = new acf(16, new jy("sharpness"), 10, 0);
   public static final aci m = new acf(17, new jy("smite"), 5, 1);
   public static final aci n = new acf(18, new jy("bane_of_arthropods"), 5, 2);
   public static final aci o = new aco(19, new jy("knockback"), 5);
   public static final aci p = new acm(20, new jy("fire_aspect"), 2);
   public static final aci q = new acp(21, new jy("looting"), 2, acj.g);
   public static final aci r = new ach(32, new jy("efficiency"), 10);
   public static final aci s = new act(33, new jy("silk_touch"), 1);
   public static final aci t = new acg(34, new jy("unbreaking"), 5);
   public static final aci u = new acp(35, new jy("fortune"), 2, acj.h);
   public static final aci v = new acb(48, new jy("power"), 10);
   public static final aci w = new ace(49, new jy("punch"), 2);
   public static final aci x = new acc(50, new jy("flame"), 2);
   public static final aci y = new acd(51, new jy("infinity"), 1);
   public static final aci z = new acp(61, new jy("luck_of_the_sea"), 2, acj.i);
   public static final aci A = new acn(62, new jy("lure"), 2, acj.i);
   public final int B;
   private final int F;
   public acj C;
   protected String D;

   public static aci c(int var0) {
      return snowman >= 0 && snowman < a.length ? a[snowman] : null;
   }

   protected aci(int var1, jy var2, int var3, acj var4) {
      this.B = snowman;
      this.F = snowman;
      this.C = snowman;
      if (a[snowman] != null) {
         throw new IllegalArgumentException("Duplicate enchantment id!");
      } else {
         a[snowman] = this;
         E.put(snowman, this);
      }
   }

   public static aci b(String var0) {
      return E.get(new jy(snowman));
   }

   public static Set<jy> c() {
      return E.keySet();
   }

   public int d() {
      return this.F;
   }

   public int e() {
      return 1;
   }

   public int b() {
      return 1;
   }

   public int a(int var1) {
      return 1 + snowman * 10;
   }

   public int b(int var1) {
      return this.a(snowman) + 5;
   }

   public int a(int var1, ow var2) {
      return 0;
   }

   public float a(int var1, pw var2) {
      return 0.0F;
   }

   public boolean a(aci var1) {
      return this != snowman;
   }

   public aci c(String var1) {
      this.D = snowman;
      return this;
   }

   public String a() {
      return "enchantment." + this.D;
   }

   public String d(int var1) {
      String snowman = di.a(this.a());
      return snowman + " " + di.a("enchantment.level." + snowman);
   }

   public boolean a(zx var1) {
      return this.C.a(snowman.b());
   }

   public void a(pr var1, pk var2, int var3) {
   }

   public void b(pr var1, pk var2, int var3) {
   }

   static {
      List<aci> snowman = Lists.newArrayList();

      for (aci snowmanx : a) {
         if (snowmanx != null) {
            snowman.add(snowmanx);
         }
      }

      b = snowman.toArray(new aci[snowman.size()]);
   }
}

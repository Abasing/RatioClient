import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

public class aua {
   private atp b;
   protected Map<String, ate> a = Maps.newHashMap();
   private List<ate> c = Lists.newArrayList();
   private Map<String, Short> d = Maps.newHashMap();

   public aua(atp var1) {
      this.b = ☃;
      this.b();
   }

   public ate a(Class<? extends ate> var1, String var2) {
      ate ☃ = this.a.get(☃);
      if (☃ != null) {
         return ☃;
      } else {
         if (this.b != null) {
            try {
               File ☃x = this.b.a(☃);
               if (☃x != null && ☃x.exists()) {
                  try {
                     ☃ = ☃.getConstructor(String.class).newInstance(☃);
                  } catch (Exception var7) {
                     throw new RuntimeException("Failed to instantiate " + ☃.toString(), var7);
                  }

                  FileInputStream ☃xx = new FileInputStream(☃x);
                  dn ☃xxx = dx.a(☃xx);
                  ☃xx.close();
                  ☃.a(☃xxx.m("data"));
               }
            } catch (Exception var8) {
               var8.printStackTrace();
            }
         }

         if (☃ != null) {
            this.a.put(☃, ☃);
            this.c.add(☃);
         }

         return ☃;
      }
   }

   public void a(String var1, ate var2) {
      if (this.a.containsKey(☃)) {
         this.c.remove(this.a.remove(☃));
      }

      this.a.put(☃, ☃);
      this.c.add(☃);
   }

   public void a() {
      for (int ☃ = 0; ☃ < this.c.size(); ☃++) {
         ate ☃x = this.c.get(☃);
         if (☃x.d()) {
            this.a(☃x);
            ☃x.a(false);
         }
      }
   }

   private void a(ate var1) {
      if (this.b != null) {
         try {
            File ☃ = this.b.a(☃.a);
            if (☃ != null) {
               dn ☃x = new dn();
               ☃.b(☃x);
               dn ☃xx = new dn();
               ☃xx.a("data", ☃x);
               FileOutputStream ☃xxx = new FileOutputStream(☃);
               dx.a(☃xx, ☃xxx);
               ☃xxx.close();
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   }

   private void b() {
      try {
         this.d.clear();
         if (this.b == null) {
            return;
         }

         File ☃ = this.b.a("idcounts");
         if (☃ != null && ☃.exists()) {
            DataInputStream ☃x = new DataInputStream(new FileInputStream(☃));
            dn ☃xx = dx.a(☃x);
            ☃x.close();

            for (String ☃xxx : ☃xx.c()) {
               eb ☃xxxx = ☃xx.a(☃xxx);
               if (☃xxxx instanceof dz) {
                  dz ☃xxxxx = (dz)☃xxxx;
                  short ☃xxxxxx = ☃xxxxx.e();
                  this.d.put(☃xxx, ☃xxxxxx);
               }
            }
         }
      } catch (Exception var10) {
         var10.printStackTrace();
      }
   }

   public int a(String var1) {
      Short ☃ = this.d.get(☃);
      if (☃ == null) {
         ☃ = (short)0;
      } else {
         ☃ = (short)(☃ + 1);
      }

      this.d.put(☃, ☃);
      if (this.b == null) {
         return ☃;
      } else {
         try {
            File ☃x = this.b.a("idcounts");
            if (☃x != null) {
               dn ☃xx = new dn();

               for (String ☃xxx : this.d.keySet()) {
                  short ☃xxxx = this.d.get(☃xxx);
                  ☃xx.a(☃xxx, ☃xxxx);
               }

               DataOutputStream ☃xxx = new DataOutputStream(new FileOutputStream(☃x));
               dx.a(☃xx, (DataOutput)☃xxx);
               ☃xxx.close();
            }
         } catch (Exception var8) {
            var8.printStackTrace();
         }

         return ☃;
      }
   }
}

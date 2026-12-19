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
      this.b = snowman;
      this.b();
   }

   public ate a(Class<? extends ate> var1, String var2) {
      ate snowman = this.a.get(snowman);
      if (snowman != null) {
         return snowman;
      } else {
         if (this.b != null) {
            try {
               File snowmanx = this.b.a(snowman);
               if (snowmanx != null && snowmanx.exists()) {
                  try {
                     snowman = snowman.getConstructor(String.class).newInstance(snowman);
                  } catch (Exception var7) {
                     throw new RuntimeException("Failed to instantiate " + snowman.toString(), var7);
                  }

                  FileInputStream snowmanxx = new FileInputStream(snowmanx);
                  dn snowmanxxx = dx.a(snowmanxx);
                  snowmanxx.close();
                  snowman.a(snowmanxxx.m("data"));
               }
            } catch (Exception var8) {
               var8.printStackTrace();
            }
         }

         if (snowman != null) {
            this.a.put(snowman, snowman);
            this.c.add(snowman);
         }

         return snowman;
      }
   }

   public void a(String var1, ate var2) {
      if (this.a.containsKey(snowman)) {
         this.c.remove(this.a.remove(snowman));
      }

      this.a.put(snowman, snowman);
      this.c.add(snowman);
   }

   public void a() {
      for (int snowman = 0; snowman < this.c.size(); snowman++) {
         ate snowmanx = this.c.get(snowman);
         if (snowmanx.d()) {
            this.a(snowmanx);
            snowmanx.a(false);
         }
      }
   }

   private void a(ate var1) {
      if (this.b != null) {
         try {
            File snowman = this.b.a(snowman.a);
            if (snowman != null) {
               dn snowmanx = new dn();
               snowman.b(snowmanx);
               dn snowmanxx = new dn();
               snowmanxx.a("data", snowmanx);
               FileOutputStream snowmanxxx = new FileOutputStream(snowman);
               dx.a(snowmanxx, snowmanxxx);
               snowmanxxx.close();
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

         File snowman = this.b.a("idcounts");
         if (snowman != null && snowman.exists()) {
            DataInputStream snowmanx = new DataInputStream(new FileInputStream(snowman));
            dn snowmanxx = dx.a(snowmanx);
            snowmanx.close();

            for (String snowmanxxx : snowmanxx.c()) {
               eb snowmanxxxx = snowmanxx.a(snowmanxxx);
               if (snowmanxxxx instanceof dz) {
                  dz snowmanxxxxx = (dz)snowmanxxxx;
                  short snowmanxxxxxx = snowmanxxxxx.e();
                  this.d.put(snowmanxxx, snowmanxxxxxx);
               }
            }
         }
      } catch (Exception var10) {
         var10.printStackTrace();
      }
   }

   public int a(String var1) {
      Short snowman = this.d.get(snowman);
      if (snowman == null) {
         snowman = (short)0;
      } else {
         snowman = (short)(snowman + 1);
      }

      this.d.put(snowman, snowman);
      if (this.b == null) {
         return snowman;
      } else {
         try {
            File snowmanx = this.b.a("idcounts");
            if (snowmanx != null) {
               dn snowmanxx = new dn();

               for (String snowmanxxx : this.d.keySet()) {
                  short snowmanxxxx = this.d.get(snowmanxxx);
                  snowmanxx.a(snowmanxxx, snowmanxxxx);
               }

               DataOutputStream snowmanxxx = new DataOutputStream(new FileOutputStream(snowmanx));
               dx.a(snowmanxx, (DataOutput)snowmanxxx);
               snowmanxxx.close();
            }
         } catch (Exception var8) {
            var8.printStackTrace();
         }

         return snowman;
      }
   }
}

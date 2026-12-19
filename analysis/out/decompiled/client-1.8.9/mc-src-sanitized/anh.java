import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;

public class anh {
   private static final byte[] a = new byte[4096];
   private final File b;
   private RandomAccessFile c;
   private final int[] d = new int[1024];
   private final int[] e = new int[1024];
   private List<Boolean> f;
   private int g;
   private long h;

   public anh(File var1) {
      this.b = snowman;
      this.g = 0;

      try {
         if (snowman.exists()) {
            this.h = snowman.lastModified();
         }

         this.c = new RandomAccessFile(snowman, "rw");
         if (this.c.length() < 4096L) {
            for (int snowman = 0; snowman < 1024; snowman++) {
               this.c.writeInt(0);
            }

            for (int snowman = 0; snowman < 1024; snowman++) {
               this.c.writeInt(0);
            }

            this.g += 8192;
         }

         if ((this.c.length() & 4095L) != 0L) {
            for (int snowman = 0; snowman < (this.c.length() & 4095L); snowman++) {
               this.c.write(0);
            }
         }

         int snowman = (int)this.c.length() / 4096;
         this.f = Lists.newArrayListWithCapacity(snowman);

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            this.f.add(true);
         }

         this.f.set(0, false);
         this.f.set(1, false);
         this.c.seek(0L);

         for (int snowmanx = 0; snowmanx < 1024; snowmanx++) {
            int snowmanxx = this.c.readInt();
            this.d[snowmanx] = snowmanxx;
            if (snowmanxx != 0 && (snowmanxx >> 8) + (snowmanxx & 0xFF) <= this.f.size()) {
               for (int snowmanxxx = 0; snowmanxxx < (snowmanxx & 0xFF); snowmanxxx++) {
                  this.f.set((snowmanxx >> 8) + snowmanxxx, false);
               }
            }
         }

         for (int snowmanxx = 0; snowmanxx < 1024; snowmanxx++) {
            int snowmanxxx = this.c.readInt();
            this.e[snowmanxx] = snowmanxxx;
         }
      } catch (IOException var6) {
         var6.printStackTrace();
      }
   }

   public synchronized DataInputStream a(int var1, int var2) {
      if (this.d(snowman, snowman)) {
         return null;
      } else {
         try {
            int snowman = this.e(snowman, snowman);
            if (snowman == 0) {
               return null;
            } else {
               int snowmanx = snowman >> 8;
               int snowmanxx = snowman & 0xFF;
               if (snowmanx + snowmanxx > this.f.size()) {
                  return null;
               } else {
                  this.c.seek(snowmanx * 4096);
                  int snowmanxxx = this.c.readInt();
                  if (snowmanxxx > 4096 * snowmanxx) {
                     return null;
                  } else if (snowmanxxx <= 0) {
                     return null;
                  } else {
                     byte snowmanxxxx = this.c.readByte();
                     if (snowmanxxxx == 1) {
                        byte[] snowmanxxxxx = new byte[snowmanxxx - 1];
                        this.c.read(snowmanxxxxx);
                        return new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(snowmanxxxxx))));
                     } else if (snowmanxxxx == 2) {
                        byte[] snowmanxxxxx = new byte[snowmanxxx - 1];
                        this.c.read(snowmanxxxxx);
                        return new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(snowmanxxxxx))));
                     } else {
                        return null;
                     }
                  }
               }
            }
         } catch (IOException var9) {
            return null;
         }
      }
   }

   public DataOutputStream b(int var1, int var2) {
      return this.d(snowman, snowman) ? null : new DataOutputStream(new DeflaterOutputStream(new anh.a(snowman, snowman)));
   }

   protected synchronized void a(int var1, int var2, byte[] var3, int var4) {
      try {
         int snowman = this.e(snowman, snowman);
         int snowmanx = snowman >> 8;
         int snowmanxx = snowman & 0xFF;
         int snowmanxxx = (snowman + 5) / 4096 + 1;
         if (snowmanxxx >= 256) {
            return;
         }

         if (snowmanx != 0 && snowmanxx == snowmanxxx) {
            this.a(snowmanx, snowman, snowman);
         } else {
            for (int snowmanxxxx = 0; snowmanxxxx < snowmanxx; snowmanxxxx++) {
               this.f.set(snowmanx + snowmanxxxx, true);
            }

            int snowmanxxxx = this.f.indexOf(true);
            int snowmanxxxxx = 0;
            if (snowmanxxxx != -1) {
               for (int snowmanxxxxxx = snowmanxxxx; snowmanxxxxxx < this.f.size(); snowmanxxxxxx++) {
                  if (snowmanxxxxx != 0) {
                     if (this.f.get(snowmanxxxxxx)) {
                        snowmanxxxxx++;
                     } else {
                        snowmanxxxxx = 0;
                     }
                  } else if (this.f.get(snowmanxxxxxx)) {
                     snowmanxxxx = snowmanxxxxxx;
                     snowmanxxxxx = 1;
                  }

                  if (snowmanxxxxx >= snowmanxxx) {
                     break;
                  }
               }
            }

            if (snowmanxxxxx >= snowmanxxx) {
               snowmanx = snowmanxxxx;
               this.a(snowman, snowman, snowmanxxxx << 8 | snowmanxxx);

               for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxx; snowmanxxxxxx++) {
                  this.f.set(snowmanx + snowmanxxxxxx, false);
               }

               this.a(snowmanx, snowman, snowman);
            } else {
               this.c.seek(this.c.length());
               snowmanx = this.f.size();

               for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxx; snowmanxxxxxx++) {
                  this.c.write(a);
                  this.f.add(false);
               }

               this.g += 4096 * snowmanxxx;
               this.a(snowmanx, snowman, snowman);
               this.a(snowman, snowman, snowmanx << 8 | snowmanxxx);
            }
         }

         this.b(snowman, snowman, (int)(MinecraftServer.az() / 1000L));
      } catch (IOException var12) {
         var12.printStackTrace();
      }
   }

   private void a(int var1, byte[] var2, int var3) throws IOException {
      this.c.seek(snowman * 4096);
      this.c.writeInt(snowman + 1);
      this.c.writeByte(2);
      this.c.write(snowman, 0, snowman);
   }

   private boolean d(int var1, int var2) {
      return snowman < 0 || snowman >= 32 || snowman < 0 || snowman >= 32;
   }

   private int e(int var1, int var2) {
      return this.d[snowman + snowman * 32];
   }

   public boolean c(int var1, int var2) {
      return this.e(snowman, snowman) != 0;
   }

   private void a(int var1, int var2, int var3) throws IOException {
      this.d[snowman + snowman * 32] = snowman;
      this.c.seek((snowman + snowman * 32) * 4);
      this.c.writeInt(snowman);
   }

   private void b(int var1, int var2, int var3) throws IOException {
      this.e[snowman + snowman * 32] = snowman;
      this.c.seek(4096 + (snowman + snowman * 32) * 4);
      this.c.writeInt(snowman);
   }

   public void c() throws IOException {
      if (this.c != null) {
         this.c.close();
      }
   }

   class a extends ByteArrayOutputStream {
      private int b;
      private int c;

      public a(int var2, int var3) {
         super(8096);
         this.b = snowman;
         this.c = snowman;
      }

      @Override
      public void close() {
         anh.this.a(this.b, this.c, this.buf, this.count);
      }
   }
}

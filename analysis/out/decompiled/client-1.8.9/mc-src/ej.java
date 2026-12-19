import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Deflater;

public class ej extends MessageToByteEncoder<ByteBuf> {
   private final byte[] a = new byte[8192];
   private final Deflater b;
   private int c;

   public ej(int var1) {
      this.c = ☃;
      this.b = new Deflater();
   }

   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      int ☃ = ☃.readableBytes();
      em ☃x = new em(☃);
      if (☃ < this.c) {
         ☃x.b(0);
         ☃x.writeBytes(☃);
      } else {
         byte[] ☃xx = new byte[☃];
         ☃.readBytes(☃xx);
         ☃x.b(☃xx.length);
         this.b.setInput(☃xx, 0, ☃);
         this.b.finish();

         while (!this.b.finished()) {
            int ☃xxx = this.b.deflate(this.a);
            ☃x.writeBytes(this.a, 0, ☃xxx);
         }

         this.b.reset();
      }
   }

   public void a(int var1) {
      this.c = ☃;
   }
}

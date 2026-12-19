import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Deflater;

public class ej extends MessageToByteEncoder<ByteBuf> {
   private final byte[] a = new byte[8192];
   private final Deflater b;
   private int c;

   public ej(int var1) {
      this.c = snowman;
      this.b = new Deflater();
   }

   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      int snowman = snowman.readableBytes();
      em snowmanx = new em(snowman);
      if (snowman < this.c) {
         snowmanx.b(0);
         snowmanx.writeBytes(snowman);
      } else {
         byte[] snowmanxx = new byte[snowman];
         snowman.readBytes(snowmanxx);
         snowmanx.b(snowmanxx.length);
         this.b.setInput(snowmanxx, 0, snowman);
         this.b.finish();

         while (!this.b.finished()) {
            int snowmanxxx = this.b.deflate(this.a);
            snowmanx.writeBytes(this.a, 0, snowmanxxx);
         }

         this.b.reset();
      }
   }

   public void a(int var1) {
      this.c = snowman;
   }
}

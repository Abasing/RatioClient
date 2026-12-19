import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;

public class ei extends ByteToMessageDecoder {
   private final Inflater a;
   private int b;

   public ei(int var1) {
      this.b = snowman;
      this.a = new Inflater();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (snowman.readableBytes() != 0) {
         em snowman = new em(snowman);
         int snowmanx = snowman.e();
         if (snowmanx == 0) {
            snowman.add(snowman.readBytes(snowman.readableBytes()));
         } else {
            if (snowmanx < this.b) {
               throw new DecoderException("Badly compressed packet - size of " + snowmanx + " is below server threshold of " + this.b);
            }

            if (snowmanx > 2097152) {
               throw new DecoderException("Badly compressed packet - size of " + snowmanx + " is larger than protocol maximum of " + 2097152);
            }

            byte[] snowmanxx = new byte[snowman.readableBytes()];
            snowman.readBytes(snowmanxx);
            this.a.setInput(snowmanxx);
            byte[] snowmanxxx = new byte[snowmanx];
            this.a.inflate(snowmanxxx);
            snowman.add(Unpooled.wrappedBuffer(snowmanxxx));
            this.a.reset();
         }
      }
   }

   public void a(int var1) {
      this.b = snowman;
   }
}

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;

public class eq extends ByteToMessageDecoder {
   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      snowman.markReaderIndex();
      byte[] snowman = new byte[3];

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         if (!snowman.isReadable()) {
            snowman.resetReaderIndex();
            return;
         }

         snowman[snowmanx] = snowman.readByte();
         if (snowman[snowmanx] >= 0) {
            em snowmanxx = new em(Unpooled.wrappedBuffer(snowman));

            try {
               int snowmanxxx = snowmanxx.e();
               if (snowman.readableBytes() >= snowmanxxx) {
                  snowman.add(snowman.readBytes(snowmanxxx));
                  return;
               }

               snowman.resetReaderIndex();
            } finally {
               snowmanxx.release();
            }

            return;
         }
      }

      throw new CorruptedFrameException("length wider than 21-bit");
   }
}

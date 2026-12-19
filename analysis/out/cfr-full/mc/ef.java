/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class ef {
    private final Cipher a;
    private byte[] b = new byte[0];
    private byte[] c = new byte[0];

    protected ef(Cipher cipher) {
        this.a = cipher;
    }

    private byte[] a(ByteBuf byteBuf) {
        int n2 = byteBuf.readableBytes();
        if (this.b.length < n2) {
            this.b = new byte[n2];
        }
        byteBuf.readBytes(this.b, 0, n2);
        return this.b;
    }

    protected ByteBuf a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws ShortBufferException {
        int n2 = byteBuf.readableBytes();
        byte[] cfr_renamed_0 = this.a(byteBuf);
        ByteBuf cfr_renamed_2 = channelHandlerContext.alloc().heapBuffer(this.a.getOutputSize(n2));
        cfr_renamed_2.writerIndex(this.a.update(cfr_renamed_0, 0, n2, cfr_renamed_2.array(), cfr_renamed_2.arrayOffset()));
        return cfr_renamed_2;
    }

    protected void a(ByteBuf byteBuf, ByteBuf byteBuf2) throws ShortBufferException {
        int n2 = byteBuf.readableBytes();
        byte[] cfr_renamed_0 = this.a(byteBuf);
        cfr_renamed_1 = this.a.getOutputSize(n2);
        if (this.c.length < cfr_renamed_1) {
            this.c = new byte[cfr_renamed_1];
        }
        byteBuf2.writeBytes(this.c, 0, this.a.update(cfr_renamed_0, 0, n2, this.c));
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.aBP;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

@aBP
public class AsyncGLThread
implements Executor {
    private static int threadId = 1;
    private final Executor thread = Executors.newSingleThreadExecutor(runnable -> new Thread(() -> {
        this.asyncGlWindowAssigned = false;
        try {
            runnable.run();
        }
        finally {
            if (this.asyncGlWindowAssigned && this.asyncGlWindow != 0L) {
                db.jh.adR();
            }
        }
    }, "AsyncGlThread-" + threadId++));
    private volatile long asyncGlWindow = 0L;
    private boolean asyncGlWindowAssigned = false;

    public void ensureBackgroundGlWindowCreated() {
        if (this.asyncGlWindow != 0L) {
            return;
        }
        this.asyncGlWindow = db.jh.adQ();
    }

    @Override
    public void execute(@NotNull Runnable runnable) {
        this.ensureBackgroundGlWindowCreated();
        this.thread.execute(() -> {
            this.ensureGlContextCreated();
            runnable.run();
        });
    }

    private void ensureGlContextCreated() {
        if (this.asyncGlWindow == 0L) {
            throw new IllegalStateException("Async gl window not created!");
        }
        if (this.asyncGlWindowAssigned) {
            return;
        }
        db.jh.p(this.asyncGlWindow);
        AsyncGLThread.glBindVertexArray(AsyncGLThread.glGenVertexArrays());
        this.asyncGlWindowAssigned = true;
    }

    public static int glGenBuffers() {
        return GL15.glGenBuffers();
    }

    public static void glBindBuffer(int n2, int n3) {
        GL15.glBindBuffer((int)n2, (int)n3);
    }

    public static void glBufferData(int n2, long l2, int n3) {
        GL15.glBufferData((int)n2, (long)l2, (int)n3);
    }

    public static void glBufferSubData(int n2, ByteBuffer byteBuffer) {
        GL15.glBufferSubData((int)n2, (long)0L, (ByteBuffer)byteBuffer);
    }

    public static void finish() {
        GL11.glFinish();
    }

    public static void glBindVertexArray(int n2) {
        GL30.glBindVertexArray((int)n2);
    }

    public static int glGenVertexArrays() {
        return GL30.glGenVertexArrays();
    }
}


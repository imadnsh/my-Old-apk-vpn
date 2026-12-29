package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: f31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10882f31 {

    /* renamed from: d */
    public long f44609d;

    /* renamed from: e */
    public long f44610e;

    /* renamed from: a */
    public final ByteBuffer f44606a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* renamed from: b */
    public final int f44607b = 16;

    /* renamed from: c */
    public final int f44608c = 16;

    /* renamed from: f */
    public int f44611f = 0;

    public C10882f31() {
        long j = 0;
        this.f44609d = j;
        this.f44610e = j;
    }

    /* renamed from: a */
    public final void m29286a() {
        ByteBuffer byteBuffer = this.f44606a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f44608c) {
            m29287b(byteBuffer);
        }
        byteBuffer.compact();
    }

    /* renamed from: b */
    public final void m29287b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long rotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f44609d;
        this.f44609d = rotateLeft;
        long rotateLeft2 = Long.rotateLeft(rotateLeft, 27);
        long j3 = this.f44610e;
        this.f44609d = ((rotateLeft2 + j3) * 5) + 1390208809;
        long rotateLeft3 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j3;
        this.f44610e = rotateLeft3;
        this.f44610e = ((Long.rotateLeft(rotateLeft3, 31) + this.f44609d) * 5) + 944331445;
        this.f44611f += 16;
    }

    /* renamed from: c */
    public final C10882f31 m29288c(byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int remaining = order.remaining();
        ByteBuffer byteBuffer = this.f44606a;
        if (remaining <= byteBuffer.remaining()) {
            byteBuffer.put(order);
            if (byteBuffer.remaining() < 8) {
                m29286a();
            }
            return this;
        }
        int position = this.f44607b - byteBuffer.position();
        for (int i = 0; i < position; i++) {
            byteBuffer.put(order.get());
        }
        m29286a();
        while (order.remaining() >= this.f44608c) {
            m29287b(order);
        }
        byteBuffer.put(order);
        return this;
    }
}

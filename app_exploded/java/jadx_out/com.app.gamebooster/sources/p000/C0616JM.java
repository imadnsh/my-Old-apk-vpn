package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;

/* renamed from: JM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0616JM extends AbstractC1506Wi {

    /* renamed from: c */
    public Format f7063c;

    /* renamed from: d */
    public final C0611JH f7064d = new C0611JH();

    /* renamed from: e */
    public ByteBuffer f7065e;

    /* renamed from: f */
    public boolean f7066f;

    /* renamed from: g */
    public long f7067g;

    /* renamed from: h */
    public ByteBuffer f7068h;

    /* renamed from: i */
    public final int f7069i;

    static {
        MediaLibraryInfo.registerModule("media3.decoder");
    }

    public C0616JM(int i) {
        this.f7069i = i;
    }

    /* renamed from: t */
    public void mo3790t() {
        this.f17139b = 0;
        ByteBuffer byteBuffer = this.f7065e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f7068h;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f7066f = false;
    }

    /* renamed from: u */
    public final ByteBuffer m3791u(int i) {
        int i2 = this.f7069i;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f7065e;
        throw new DecoderInputBuffer$InsufficientCapacityException(GD0.m2525g(byteBuffer == null ? 0 : byteBuffer.capacity(), "Buffer too small (", i, " < ", ")"));
    }

    /* renamed from: v */
    public final void m3792v(int i) {
        ByteBuffer byteBuffer = this.f7065e;
        if (byteBuffer == null) {
            this.f7065e = m3791u(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i2 = i + position;
        if (capacity >= i2) {
            this.f7065e = byteBuffer;
            return;
        }
        ByteBuffer m3791u = m3791u(i2);
        m3791u.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m3791u.put(byteBuffer);
        }
        this.f7065e = m3791u;
    }

    /* renamed from: w */
    public final void m3793w() {
        ByteBuffer byteBuffer = this.f7065e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f7068h;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}

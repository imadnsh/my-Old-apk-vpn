package p000;

import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* renamed from: nn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7760nn extends C0616JM {

    /* renamed from: j */
    public long f53443j;

    /* renamed from: k */
    public int f53444k;

    /* renamed from: l */
    public int f53445l;

    @Override // p000.C0616JM
    /* renamed from: t */
    public final void mo3790t() {
        super.mo3790t();
        this.f53444k = 0;
    }

    /* renamed from: x */
    public final boolean m32809x(C0616JM c0616jm) {
        ByteBuffer byteBuffer;
        Assertions.checkArgument(!c0616jm.m7988i(1073741824));
        Assertions.checkArgument(!c0616jm.m7988i(268435456));
        Assertions.checkArgument(!c0616jm.m7988i(4));
        if (m32810y()) {
            if (this.f53444k >= this.f53445l) {
                return false;
            }
            ByteBuffer byteBuffer2 = c0616jm.f7065e;
            if (byteBuffer2 != null && (byteBuffer = this.f7065e) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.f53444k;
        this.f53444k = i + 1;
        if (i == 0) {
            this.f7067g = c0616jm.f7067g;
            if (c0616jm.m7988i(1)) {
                this.f17139b = 1;
            }
        }
        ByteBuffer byteBuffer3 = c0616jm.f7065e;
        if (byteBuffer3 != null) {
            m3792v(byteBuffer3.remaining());
            this.f7065e.put(byteBuffer3);
        }
        this.f53443j = c0616jm.f7067g;
        return true;
    }

    /* renamed from: y */
    public final boolean m32810y() {
        return this.f53444k > 0;
    }
}

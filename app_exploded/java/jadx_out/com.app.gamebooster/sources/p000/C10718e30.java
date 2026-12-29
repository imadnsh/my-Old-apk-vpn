package p000;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: e30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10718e30 implements InterfaceC11334hr0 {
    @Override // p000.InterfaceC11334hr0
    /* renamed from: a */
    public final int mo2265a(InputStream inputStream, C13210tK0 c13210tK0) {
        int m28659c = new C10555d30(inputStream).m28659c();
        if (m28659c == 0) {
            return -1;
        }
        return m28659c;
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: b */
    public final boolean mo2266b(InputStream inputStream, C13210tK0 c13210tK0) {
        return false;
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: c */
    public final ImageHeaderParser$ImageType mo2267c(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: d */
    public final ImageHeaderParser$ImageType mo2268d(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: e */
    public final boolean mo2269e(ByteBuffer byteBuffer, C13210tK0 c13210tK0) {
        return false;
    }

    @Override // p000.InterfaceC11334hr0
    /* renamed from: f */
    public final int mo2270f(ByteBuffer byteBuffer, C13210tK0 c13210tK0) {
        AtomicReference atomicReference = AbstractC6656gs.f45876a;
        return mo2265a(new C6591fs(byteBuffer), c13210tK0);
    }
}

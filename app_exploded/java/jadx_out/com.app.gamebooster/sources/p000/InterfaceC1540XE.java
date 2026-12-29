package p000;

import java.nio.ByteBuffer;

/* renamed from: XE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC1540XE {
    /* renamed from: a */
    static long m8170a(InterfaceC1540XE interfaceC1540XE) {
        byte[] bArr = (byte[]) ((C0287EN) interfaceC1540XE).f3318b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}

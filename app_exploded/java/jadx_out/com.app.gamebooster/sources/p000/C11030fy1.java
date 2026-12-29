package p000;

import org.apache.commons.p027io.FileUtils;

/* renamed from: fy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11030fy1 implements InterfaceC11878l91 {
    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        byte[] m29924a = AbstractC11193gy1.m29924a(8);
        return (IK1.m3500y0(0, m29924a, m29924a.length) & 281474976710655L) | FileUtils.ONE_TB;
    }
}

package p000;

import java.io.IOException;
import java.math.RoundingMode;

/* renamed from: sm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8122sm {

    /* renamed from: a */
    public static final C7979qm f57208a;

    static {
        new C7979qm("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        f57208a = new C7979qm("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new C8059rm("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new C8059rm("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new C7912pm();
    }

    /* renamed from: a */
    public final String m34415a(byte[] bArr) {
        int length = bArr.length;
        Cg2.m1290C(0, length, bArr.length);
        C7836om c7836om = ((C8059rm) this).f56443b;
        int i = c7836om.f54263e;
        int i2 = c7836om.f54264f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(R81.m6244u(length, i2) * i);
        try {
            mo33410b(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public abstract void mo33410b(StringBuilder sb, byte[] bArr, int i);
}

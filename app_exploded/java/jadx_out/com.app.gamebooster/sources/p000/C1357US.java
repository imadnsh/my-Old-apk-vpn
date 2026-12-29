package p000;

import com.adapty.internal.utils.HashingHelper;
import java.security.MessageDigest;
import java.util.UUID;

/* renamed from: US */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1357US {

    /* renamed from: a */
    public static final C1357US f15454a = new C1357US();

    /* renamed from: b */
    public static final UUID f15455b = new UUID(-1301668207276963122L, -6645017420763422227L);

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0136  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m7314a(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1357US.m7314a(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    public static String m7315b(byte[] bArr) {
        byte[] digest = MessageDigest.getInstance(HashingHelper.SHA_256).digest(bArr);
        AbstractC10379bz0.m10864p(digest, "digest(...)");
        StringBuilder sb = new StringBuilder(digest.length * 2);
        for (byte b : digest) {
            sb.append("0123456789ABCDEF".charAt((b & 255) >>> 4));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}

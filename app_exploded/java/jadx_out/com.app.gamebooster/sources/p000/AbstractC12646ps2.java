package p000;

import java.io.UnsupportedEncodingException;

/* renamed from: ps2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12646ps2 {

    /* renamed from: a */
    public static boolean f55153a;

    /* renamed from: b */
    public static final byte[] f55154b = m33437a("RIFF");

    /* renamed from: c */
    public static final byte[] f55155c = m33437a("WEBP");

    /* renamed from: d */
    public static final byte[] f55156d = m33437a("VP8 ");

    /* renamed from: e */
    public static final byte[] f55157e = m33437a("VP8L");

    /* renamed from: f */
    public static final byte[] f55158f = m33437a("VP8X");

    /* renamed from: a */
    public static byte[] m33437a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }

    /* renamed from: b */
    public static boolean m33438b(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 != null && bArr2.length + i <= bArr.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2 + i] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }
}

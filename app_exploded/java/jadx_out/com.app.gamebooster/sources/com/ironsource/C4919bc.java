package com.ironsource;

import java.io.UnsupportedEncodingException;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.bc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4919bc {

    /* renamed from: d */
    private static final byte[] f34549d = {Byte.MIN_VALUE, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a */
    private a f34550a;

    /* renamed from: b */
    private a f34551b;

    /* renamed from: c */
    private int[] f34552c = new int[16];

    /* renamed from: com.ironsource.bc$a */
    public class a {

        /* renamed from: a */
        private boolean f34553a;

        /* renamed from: b */
        private int[] f34554b;

        /* renamed from: c */
        private long f34555c;

        /* renamed from: d */
        private byte[] f34556d;

        public /* synthetic */ a(C4919bc c4919bc, int i) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m21231a() {
            int[] iArr = this.f34554b;
            iArr[0] = 1732584193;
            iArr[1] = -271733879;
            iArr[2] = -1732584194;
            iArr[3] = 271733878;
            this.f34555c = 0L;
        }

        private a() {
            this.f34553a = true;
            this.f34554b = new int[4];
            this.f34556d = new byte[64];
            m21231a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m21232a(a aVar) {
            byte[] bArr = aVar.f34556d;
            byte[] bArr2 = this.f34556d;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            int[] iArr = aVar.f34554b;
            int[] iArr2 = this.f34554b;
            System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
            this.f34553a = aVar.f34553a;
            this.f34555c = aVar.f34555c;
        }
    }

    public C4919bc() {
        int i = 0;
        this.f34550a = new a(this, i);
        this.f34551b = new a(this, i);
        m21230c();
    }

    /* renamed from: d */
    private static int m21221d(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int m4608y = AbstractC0804Lz.m4608y(i, i3 ^ ((~i4) | i2), i5, i7);
        return ((m4608y >>> (32 - i6)) | (m4608y << i6)) + i2;
    }

    /* renamed from: a */
    public byte[] m21225a() {
        a aVar = this.f34551b;
        if (!aVar.f34553a) {
            aVar.m21232a(this.f34550a);
            a aVar2 = this.f34551b;
            long j = aVar2.f34555c;
            int i = (int) ((j >>> 3) & 63);
            m21214a(aVar2, f34549d, 0, i < 56 ? 56 - i : 120 - i);
            m21214a(this.f34551b, m21216a(j), 0, 8);
            this.f34551b.f34553a = true;
        }
        return m21217a(this.f34551b.f34554b, 16);
    }

    /* renamed from: b */
    public String m21226b() {
        return m21213a(m21225a());
    }

    /* renamed from: c */
    public void m21230c() {
        this.f34550a.m21231a();
        this.f34551b.f34553a = false;
    }

    public String toString() {
        return m21226b();
    }

    /* renamed from: b */
    public void m21229b(byte[] bArr, int i, int i2) {
        m21214a(this.f34550a, bArr, i, i2);
    }

    /* renamed from: c */
    private static int m21220c(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int m4608y = AbstractC0804Lz.m4608y(i, (i3 ^ i2) ^ i4, i5, i7);
        return ((m4608y >>> (32 - i6)) | (m4608y << i6)) + i2;
    }

    /* renamed from: b */
    public void m21228b(byte[] bArr) {
        m21229b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public void m21227b(String str) {
        m21228b(str.getBytes());
    }

    /* renamed from: b */
    private static int m21219b(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int m4608y = AbstractC0804Lz.m4608y(i, (i3 & (~i4)) | (i2 & i4), i5, i7);
        return ((m4608y >>> (32 - i6)) | (m4608y << i6)) + i2;
    }

    /* renamed from: a */
    public static String m21212a(String str) {
        C4919bc c4919bc = new C4919bc();
        c4919bc.m21227b(str);
        return c4919bc.m21226b();
    }

    /* renamed from: a */
    private void m21214a(a aVar, byte[] bArr, int i, int i2) {
        int i3 = 0;
        this.f34551b.f34553a = false;
        if (i2 + i > bArr.length) {
            i2 = bArr.length - i;
        }
        long j = aVar.f34555c;
        int i4 = ((int) (j >>> 3)) & 63;
        aVar.f34555c = j + (i2 << 3);
        int i5 = 64 - i4;
        if (i2 >= i5) {
            System.arraycopy(bArr, i, aVar.f34556d, i4, i5);
            m21215a(aVar, m21218a(aVar.f34556d, 64, 0));
            while (i5 + 63 < i2) {
                m21215a(aVar, m21218a(bArr, 64, i5));
                i5 += 64;
            }
            i4 = 0;
            i3 = i5;
        }
        if (i3 < i2) {
            for (int i6 = i3; i6 < i2; i6++) {
                aVar.f34556d[(i4 + i6) - i3] = bArr[i6 + i];
            }
        }
    }

    /* renamed from: a */
    public void m21224a(byte[] bArr, int i) {
        m21229b(bArr, 0, i);
    }

    /* renamed from: a */
    public void m21222a(byte b) {
        m21224a(new byte[]{b}, 1);
    }

    /* renamed from: a */
    public void m21223a(String str, String str2) throws UnsupportedEncodingException {
        m21228b(str.getBytes(str2));
    }

    /* renamed from: a */
    private static String m21213a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private static int m21211a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int m4608y = AbstractC0804Lz.m4608y(i, (i3 & i2) | (i4 & (~i2)), i5, i7);
        return ((m4608y >>> (32 - i6)) | (m4608y << i6)) + i2;
    }

    /* renamed from: a */
    private static byte[] m21216a(long j) {
        return new byte[]{(byte) (j & 255), (byte) ((j >>> 8) & 255), (byte) ((j >>> 16) & 255), (byte) ((j >>> 24) & 255), (byte) ((j >>> 32) & 255), (byte) ((j >>> 40) & 255), (byte) ((j >>> 48) & 255), (byte) ((j >>> 56) & 255)};
    }

    /* renamed from: a */
    private static byte[] m21217a(int[] iArr, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3 += 4) {
            int i4 = iArr[i2];
            bArr[i3] = (byte) (i4 & 255);
            bArr[i3 + 1] = (byte) ((i4 >>> 8) & 255);
            bArr[i3 + 2] = (byte) ((i4 >>> 16) & 255);
            bArr[i3 + 3] = (byte) ((i4 >>> 24) & 255);
            i2++;
        }
        return bArr;
    }

    /* renamed from: a */
    private int[] m21218a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4 += 4) {
            this.f34552c[i3] = (bArr[i4 + i2] & 255) | ((bArr[(i4 + 1) + i2] & 255) << 8) | ((bArr[(i4 + 2) + i2] & 255) << 16) | ((bArr[(i4 + 3) + i2] & 255) << 24);
            i3++;
        }
        return this.f34552c;
    }

    /* renamed from: a */
    private static void m21215a(a aVar, int[] iArr) {
        int[] iArr2 = aVar.f34554b;
        int i = iArr2[0];
        int i2 = iArr2[1];
        int i3 = iArr2[2];
        int i4 = iArr2[3];
        int m21211a = m21211a(i, i2, i3, i4, iArr[0], 7, -680876936);
        int m21211a2 = m21211a(i4, m21211a, i2, i3, iArr[1], 12, -389564586);
        int m21211a3 = m21211a(i3, m21211a2, m21211a, i2, iArr[2], 17, 606105819);
        int m21211a4 = m21211a(i2, m21211a3, m21211a2, m21211a, iArr[3], 22, -1044525330);
        int m21211a5 = m21211a(m21211a, m21211a4, m21211a3, m21211a2, iArr[4], 7, -176418897);
        int m21211a6 = m21211a(m21211a2, m21211a5, m21211a4, m21211a3, iArr[5], 12, 1200080426);
        int m21211a7 = m21211a(m21211a3, m21211a6, m21211a5, m21211a4, iArr[6], 17, -1473231341);
        int m21211a8 = m21211a(m21211a4, m21211a7, m21211a6, m21211a5, iArr[7], 22, -45705983);
        int m21211a9 = m21211a(m21211a5, m21211a8, m21211a7, m21211a6, iArr[8], 7, 1770035416);
        int m21211a10 = m21211a(m21211a6, m21211a9, m21211a8, m21211a7, iArr[9], 12, -1958414417);
        int m21211a11 = m21211a(m21211a7, m21211a10, m21211a9, m21211a8, iArr[10], 17, -42063);
        int m21211a12 = m21211a(m21211a8, m21211a11, m21211a10, m21211a9, iArr[11], 22, -1990404162);
        int m21211a13 = m21211a(m21211a9, m21211a12, m21211a11, m21211a10, iArr[12], 7, 1804603682);
        int m21211a14 = m21211a(m21211a10, m21211a13, m21211a12, m21211a11, iArr[13], 12, -40341101);
        int m21211a15 = m21211a(m21211a11, m21211a14, m21211a13, m21211a12, iArr[14], 17, -1502002290);
        int m21211a16 = m21211a(m21211a12, m21211a15, m21211a14, m21211a13, iArr[15], 22, 1236535329);
        int m21219b = m21219b(m21211a13, m21211a16, m21211a15, m21211a14, iArr[1], 5, -165796510);
        int m21219b2 = m21219b(m21211a14, m21219b, m21211a16, m21211a15, iArr[6], 9, -1069501632);
        int m21219b3 = m21219b(m21211a15, m21219b2, m21219b, m21211a16, iArr[11], 14, 643717713);
        int m21219b4 = m21219b(m21211a16, m21219b3, m21219b2, m21219b, iArr[0], 20, -373897302);
        int m21219b5 = m21219b(m21219b, m21219b4, m21219b3, m21219b2, iArr[5], 5, -701558691);
        int m21219b6 = m21219b(m21219b2, m21219b5, m21219b4, m21219b3, iArr[10], 9, 38016083);
        int m21219b7 = m21219b(m21219b3, m21219b6, m21219b5, m21219b4, iArr[15], 14, -660478335);
        int m21219b8 = m21219b(m21219b4, m21219b7, m21219b6, m21219b5, iArr[4], 20, -405537848);
        int m21219b9 = m21219b(m21219b5, m21219b8, m21219b7, m21219b6, iArr[9], 5, 568446438);
        int m21219b10 = m21219b(m21219b6, m21219b9, m21219b8, m21219b7, iArr[14], 9, -1019803690);
        int m21219b11 = m21219b(m21219b7, m21219b10, m21219b9, m21219b8, iArr[3], 14, -187363961);
        int m21219b12 = m21219b(m21219b8, m21219b11, m21219b10, m21219b9, iArr[8], 20, 1163531501);
        int m21219b13 = m21219b(m21219b9, m21219b12, m21219b11, m21219b10, iArr[13], 5, -1444681467);
        int m21219b14 = m21219b(m21219b10, m21219b13, m21219b12, m21219b11, iArr[2], 9, -51403784);
        int m21219b15 = m21219b(m21219b11, m21219b14, m21219b13, m21219b12, iArr[7], 14, 1735328473);
        int m21219b16 = m21219b(m21219b12, m21219b15, m21219b14, m21219b13, iArr[12], 20, -1926607734);
        int m21220c = m21220c(m21219b13, m21219b16, m21219b15, m21219b14, iArr[5], 4, -378558);
        int m21220c2 = m21220c(m21219b14, m21220c, m21219b16, m21219b15, iArr[8], 11, -2022574463);
        int m21220c3 = m21220c(m21219b15, m21220c2, m21220c, m21219b16, iArr[11], 16, 1839030562);
        int m21220c4 = m21220c(m21219b16, m21220c3, m21220c2, m21220c, iArr[14], 23, -35309556);
        int m21220c5 = m21220c(m21220c, m21220c4, m21220c3, m21220c2, iArr[1], 4, -1530992060);
        int m21220c6 = m21220c(m21220c2, m21220c5, m21220c4, m21220c3, iArr[4], 11, 1272893353);
        int m21220c7 = m21220c(m21220c3, m21220c6, m21220c5, m21220c4, iArr[7], 16, -155497632);
        int m21220c8 = m21220c(m21220c4, m21220c7, m21220c6, m21220c5, iArr[10], 23, -1094730640);
        int m21220c9 = m21220c(m21220c5, m21220c8, m21220c7, m21220c6, iArr[13], 4, 681279174);
        int m21220c10 = m21220c(m21220c6, m21220c9, m21220c8, m21220c7, iArr[0], 11, -358537222);
        int m21220c11 = m21220c(m21220c7, m21220c10, m21220c9, m21220c8, iArr[3], 16, -722521979);
        int m21220c12 = m21220c(m21220c8, m21220c11, m21220c10, m21220c9, iArr[6], 23, 76029189);
        int m21220c13 = m21220c(m21220c9, m21220c12, m21220c11, m21220c10, iArr[9], 4, -640364487);
        int m21220c14 = m21220c(m21220c10, m21220c13, m21220c12, m21220c11, iArr[12], 11, -421815835);
        int m21220c15 = m21220c(m21220c11, m21220c14, m21220c13, m21220c12, iArr[15], 16, 530742520);
        int m21220c16 = m21220c(m21220c12, m21220c15, m21220c14, m21220c13, iArr[2], 23, -995338651);
        int m21221d = m21221d(m21220c13, m21220c16, m21220c15, m21220c14, iArr[0], 6, -198630844);
        int m21221d2 = m21221d(m21220c14, m21221d, m21220c16, m21220c15, iArr[7], 10, 1126891415);
        int m21221d3 = m21221d(m21220c15, m21221d2, m21221d, m21220c16, iArr[14], 15, -1416354905);
        int m21221d4 = m21221d(m21220c16, m21221d3, m21221d2, m21221d, iArr[5], 21, -57434055);
        int m21221d5 = m21221d(m21221d, m21221d4, m21221d3, m21221d2, iArr[12], 6, 1700485571);
        int m21221d6 = m21221d(m21221d2, m21221d5, m21221d4, m21221d3, iArr[3], 10, -1894986606);
        int m21221d7 = m21221d(m21221d3, m21221d6, m21221d5, m21221d4, iArr[10], 15, -1051523);
        int m21221d8 = m21221d(m21221d4, m21221d7, m21221d6, m21221d5, iArr[1], 21, -2054922799);
        int m21221d9 = m21221d(m21221d5, m21221d8, m21221d7, m21221d6, iArr[8], 6, 1873313359);
        int m21221d10 = m21221d(m21221d6, m21221d9, m21221d8, m21221d7, iArr[15], 10, -30611744);
        int m21221d11 = m21221d(m21221d7, m21221d10, m21221d9, m21221d8, iArr[6], 15, -1560198380);
        int m21221d12 = m21221d(m21221d8, m21221d11, m21221d10, m21221d9, iArr[13], 21, 1309151649);
        int m21221d13 = m21221d(m21221d9, m21221d12, m21221d11, m21221d10, iArr[4], 6, -145523070);
        int m21221d14 = m21221d(m21221d10, m21221d13, m21221d12, m21221d11, iArr[11], 10, -1120210379);
        int m21221d15 = m21221d(m21221d11, m21221d14, m21221d13, m21221d12, iArr[2], 15, 718787259);
        int m21221d16 = m21221d(m21221d12, m21221d15, m21221d14, m21221d13, iArr[9], 21, -343485551);
        int[] iArr3 = aVar.f34554b;
        iArr3[0] = iArr3[0] + m21221d13;
        iArr3[1] = iArr3[1] + m21221d16;
        iArr3[2] = iArr3[2] + m21221d15;
        iArr3[3] = iArr3[3] + m21221d14;
    }
}

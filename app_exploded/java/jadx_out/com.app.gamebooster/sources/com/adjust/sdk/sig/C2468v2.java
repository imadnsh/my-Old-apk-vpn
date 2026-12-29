package com.adjust.sdk.sig;

import org.apache.commons.p027io.IOUtils;

/* renamed from: com.adjust.sdk.sig.v2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2468v2 {

    /* renamed from: a */
    public final C2473x f23049a;

    /* renamed from: b */
    public final AbstractC2406i1 f23050b;

    /* renamed from: c */
    public final EnumC2443p3 f23051c;

    /* renamed from: d */
    public final C2468v2[] f23052d;

    /* renamed from: e */
    public final C2421l1 f23053e;

    /* renamed from: f */
    public String f23054f;

    /* renamed from: g */
    public String f23055g;

    public C2468v2(C2473x c2473x, AbstractC2406i1 abstractC2406i1, EnumC2443p3 enumC2443p3, C2468v2[] c2468v2Arr) {
        this.f23049a = c2473x;
        this.f23050b = abstractC2406i1;
        this.f23051c = enumC2443p3;
        this.f23052d = c2468v2Arr;
        this.f23053e = abstractC2406i1.f23001a;
        int ordinal = enumC2443p3.ordinal();
        C2468v2 c2468v2 = c2468v2Arr[ordinal];
        if (c2468v2 == null && c2468v2 == this) {
            return;
        }
        c2468v2Arr[ordinal] = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11428a(com.adjust.sdk.sig.InterfaceC2451r1 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.sig.C2468v2.m11428a(com.adjust.sdk.sig.r1, java.lang.Object):void");
    }

    /* renamed from: a */
    public final void m11429a(String str) {
        int i;
        C2436o1 c2436o1 = this.f23049a.f23058a;
        c2436o1.m11414a(c2436o1.f23028b, str.length() + 2);
        char[] cArr = c2436o1.f23027a;
        int i2 = c2436o1.f23028b;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = AbstractC2472w2.f23057b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    int m11414a = c2436o1.m11414a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = AbstractC2472w2.f23057b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = m11414a + 1;
                            c2436o1.f23027a[m11414a] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = AbstractC2472w2.f23056a[charAt];
                                int m11414a2 = c2436o1.m11414a(m11414a, str2.length());
                                str2.getChars(0, str2.length(), c2436o1.f23027a, m11414a2);
                                int length3 = str2.length() + m11414a2;
                                c2436o1.f23028b = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = c2436o1.f23027a;
                                cArr2[m11414a] = IOUtils.DIR_SEPARATOR_WINDOWS;
                                cArr2[m11414a + 1] = (char) b;
                                i5 = m11414a + 2;
                                c2436o1.f23028b = i5;
                            }
                        }
                    } else {
                        i = m11414a + 1;
                        c2436o1.f23027a[m11414a] = charAt;
                    }
                    i5 = i;
                }
                int m11414a3 = c2436o1.m11414a(i5, 1);
                c2436o1.f23027a[m11414a3] = '\"';
                c2436o1.f23028b = m11414a3 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        c2436o1.f23028b = i4 + 1;
    }
}

package p000;

/* renamed from: N2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0872N2 extends AbstractC0595J2 {

    /* renamed from: c */
    public static C0872N2 f9839c;

    @Override // p000.AbstractC0595J2
    /* renamed from: e */
    public final int[] mo3727e(int i) {
        int length = m3731i().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && m3731i().charAt(i) == '\n' && (m3731i().charAt(i) == '\n' || (i != 0 && m3731i().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !m4881m(i2)) {
            i2++;
        }
        return m3730h(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return null;
     */
    @Override // p000.AbstractC0595J2
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] mo3733k(int r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.m3731i()
            int r0 = r0.length()
            if (r0 > 0) goto Lb
            goto L2c
        Lb:
            if (r5 > 0) goto Le
            goto L2c
        Le:
            if (r5 <= r0) goto L11
            r5 = r0
        L11:
            r0 = 10
            if (r5 <= 0) goto L2a
            java.lang.String r1 = r4.m3731i()
            int r2 = r5 + (-1)
            char r1 = r1.charAt(r2)
            if (r1 != r0) goto L2a
            boolean r1 = r4.m4881m(r5)
            if (r1 != 0) goto L2a
            int r5 = r5 + (-1)
            goto L11
        L2a:
            if (r5 > 0) goto L2e
        L2c:
            r5 = 0
            return r5
        L2e:
            int r1 = r5 + (-1)
        L30:
            if (r1 <= 0) goto L4e
            java.lang.String r2 = r4.m3731i()
            char r2 = r2.charAt(r1)
            if (r2 == r0) goto L4b
            if (r1 == 0) goto L4e
            java.lang.String r2 = r4.m3731i()
            int r3 = r1 + (-1)
            char r2 = r2.charAt(r3)
            if (r2 != r0) goto L4b
            goto L4e
        L4b:
            int r1 = r1 + (-1)
            goto L30
        L4e:
            int[] r5 = r4.m3730h(r1, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0872N2.mo3733k(int):int[]");
    }

    /* renamed from: m */
    public final boolean m4881m(int i) {
        if (i <= 0 || m3731i().charAt(i - 1) == '\n') {
            return false;
        }
        return i == m3731i().length() || m3731i().charAt(i) == '\n';
    }
}

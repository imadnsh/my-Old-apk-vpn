package p000;

/* renamed from: pm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7912pm extends C8059rm {

    /* renamed from: d */
    public final char[] f55073d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7912pm() {
        /*
            r5 = this;
            om r0 = new om
            java.lang.String r1 = "0123456789ABCDEF"
            char[] r1 = r1.toCharArray()
            java.lang.String r2 = "base16()"
            r0.<init>(r2, r1)
            r1 = 0
            r5.<init>(r0, r1)
            r1 = 512(0x200, float:7.175E-43)
            char[] r1 = new char[r1]
            r5.f55073d = r1
            char[] r0 = r0.f54260b
            int r1 = r0.length
            r2 = 16
            r3 = 0
            if (r1 != r2) goto L21
            r1 = 1
            goto L22
        L21:
            r1 = r3
        L22:
            p000.Cg2.m1348t(r1)
        L25:
            r1 = 256(0x100, float:3.59E-43)
            if (r3 >= r1) goto L3c
            char[] r1 = r5.f55073d
            int r2 = r3 >>> 4
            char r2 = r0[r2]
            r1[r3] = r2
            r2 = r3 | 256(0x100, float:3.59E-43)
            r4 = r3 & 15
            char r4 = r0[r4]
            r1[r2] = r4
            int r3 = r3 + 1
            goto L25
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7912pm.<init>():void");
    }

    @Override // p000.C8059rm, p000.AbstractC8122sm
    /* renamed from: b */
    public final void mo33410b(StringBuilder sb, byte[] bArr, int i) {
        Cg2.m1290C(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f55073d;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}

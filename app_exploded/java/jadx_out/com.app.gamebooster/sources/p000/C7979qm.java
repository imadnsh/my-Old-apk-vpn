package p000;

/* renamed from: qm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7979qm extends C8059rm {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7979qm(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            r0 = 61
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            om r1 = new om
            char[] r4 = r4.toCharArray()
            r1.<init>(r3, r4)
            r2.<init>(r1, r0)
            char[] r3 = r1.f54260b
            int r3 = r3.length
            r4 = 64
            if (r3 != r4) goto L1b
            r3 = 1
            goto L1c
        L1b:
            r3 = 0
        L1c:
            p000.Cg2.m1348t(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7979qm.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // p000.C8059rm, p000.AbstractC8122sm
    /* renamed from: b */
    public final void mo33410b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        Cg2.m1290C(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            C7836om c7836om = this.f56443b;
            char[] cArr = c7836om.f54260b;
            char[] cArr2 = c7836om.f54260b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            m33957c(sb, bArr, i2, i - i2);
        }
    }
}

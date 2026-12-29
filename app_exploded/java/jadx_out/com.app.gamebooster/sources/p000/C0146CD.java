package p000;

/* renamed from: CD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0146CD {

    /* renamed from: a */
    public final AbstractC0934Nz f1730a;

    /* renamed from: b */
    public final AbstractC0934Nz f1731b;

    /* renamed from: c */
    public final AbstractC0934Nz f1732c;

    /* renamed from: d */
    public final float[] f1733d;

    public C0146CD(AbstractC0934Nz abstractC0934Nz, AbstractC0934Nz abstractC0934Nz2, AbstractC0934Nz abstractC0934Nz3, float[] fArr) {
        this.f1730a = abstractC0934Nz;
        this.f1731b = abstractC0934Nz2;
        this.f1732c = abstractC0934Nz3;
        this.f1733d = fArr;
    }

    /* renamed from: a */
    public long mo121a(long j) {
        float m36414h = C8604zz.m36414h(j);
        float m36413g = C8604zz.m36413g(j);
        float m36411e = C8604zz.m36411e(j);
        float m36410d = C8604zz.m36410d(j);
        AbstractC0934Nz abstractC0934Nz = this.f1731b;
        long mo1487d = abstractC0934Nz.mo1487d(m36414h, m36413g, m36411e);
        float intBitsToFloat = Float.intBitsToFloat((int) (mo1487d >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (mo1487d & 4294967295L));
        float mo1488e = abstractC0934Nz.mo1488e(m36414h, m36413g, m36411e);
        float[] fArr = this.f1733d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            mo1488e *= fArr[2];
        }
        float f = intBitsToFloat;
        float f2 = intBitsToFloat2;
        return this.f1732c.mo1489f(f, f2, mo1488e, m36410d, this.f1730a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0146CD(p000.AbstractC0934Nz r9, p000.AbstractC0934Nz r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.f10560b
            long r2 = p000.AbstractC0462Gz.f5398a
            boolean r0 = p000.AbstractC0462Gz.m2841a(r0, r2)
            if (r0 == 0) goto Lf
            Nz r0 = p000.AbstractC13032sC2.m34182f(r9)
            goto L10
        Lf:
            r0 = r9
        L10:
            long r4 = r10.f10560b
            boolean r1 = p000.AbstractC0462Gz.m2841a(r4, r2)
            if (r1 == 0) goto L1d
            Nz r1 = p000.AbstractC13032sC2.m34182f(r10)
            goto L1e
        L1d:
            r1 = r10
        L1e:
            float[] r4 = p000.AbstractC10369bv2.f22156g
            r5 = 3
            if (r11 != r5) goto L69
            long r6 = r9.f10560b
            boolean r11 = p000.AbstractC0462Gz.m2841a(r6, r2)
            long r6 = r10.f10560b
            boolean r2 = p000.AbstractC0462Gz.m2841a(r6, r2)
            if (r11 == 0) goto L34
            if (r2 == 0) goto L34
            goto L69
        L34:
            if (r11 != 0) goto L38
            if (r2 == 0) goto L69
        L38:
            if (r11 == 0) goto L3b
            goto L3c
        L3b:
            r9 = r10
        L3c:
            XI1 r9 = (p000.XI1) r9
            Gs2 r9 = r9.f17566d
            if (r11 == 0) goto L47
            float[] r11 = r9.m2804a()
            goto L48
        L47:
            r11 = r4
        L48:
            if (r2 == 0) goto L4e
            float[] r4 = r9.m2804a()
        L4e:
            r9 = 0
            r2 = r11[r9]
            r3 = r4[r9]
            float r2 = r2 / r3
            r3 = 1
            r6 = r11[r3]
            r7 = r4[r3]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r4 = r4[r7]
            float r11 = r11 / r4
            float[] r4 = new float[r5]
            r4[r9] = r2
            r4[r3] = r6
            r4[r7] = r11
            goto L6a
        L69:
            r4 = 0
        L6a:
            r8.<init>(r10, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0146CD.<init>(Nz, Nz, int):void");
    }
}

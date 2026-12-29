package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XI1 extends AbstractC0934Nz {

    /* renamed from: r */
    public static final C12088mV0 f17565r = new C12088mV0(27);

    /* renamed from: d */
    public final Gs2 f17566d;

    /* renamed from: e */
    public final float f17567e;

    /* renamed from: f */
    public final float f17568f;

    /* renamed from: g */
    public final C13579vd2 f17569g;

    /* renamed from: h */
    public final float[] f17570h;

    /* renamed from: i */
    public final float[] f17571i;

    /* renamed from: j */
    public final float[] f17572j;

    /* renamed from: k */
    public final InterfaceC8372wV f17573k;

    /* renamed from: l */
    public final WI1 f17574l;

    /* renamed from: m */
    public final TI1 f17575m;

    /* renamed from: n */
    public final InterfaceC8372wV f17576n;

    /* renamed from: o */
    public final WI1 f17577o;

    /* renamed from: p */
    public final TI1 f17578p;

    /* renamed from: q */
    public final boolean f17579q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XI1(java.lang.String r16, float[] r17, p000.Gs2 r18, final p000.C13579vd2 r19, int r20) {
        /*
            r15 = this;
            r9 = r19
            double r0 = r9.f59224a
            r2 = -4609434218613702656(0xc008000000000000, double:-3.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
            r4 = 1
            goto Ld
        Lc:
            r4 = 0
        Ld:
            double r5 = r9.f59230g
            double r7 = r9.f59229f
            r10 = -4611686018427387904(0xc000000000000000, double:-2.0)
            r12 = 0
            if (r4 == 0) goto L1e
            VI1 r4 = new VI1
            r14 = 4
            r4.<init>()
            goto L3e
        L1e:
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 != 0) goto L29
            VI1 r4 = new VI1
            r14 = 5
            r4.<init>()
            goto L3e
        L29:
            int r4 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r4 != 0) goto L38
            int r4 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r4 != 0) goto L38
            VI1 r4 = new VI1
            r14 = 6
            r4.<init>()
            goto L3e
        L38:
            VI1 r4 = new VI1
            r14 = 7
            r4.<init>()
        L3e:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L4a
            VI1 r0 = new VI1
            r1 = 0
            r0.<init>()
        L48:
            r6 = r0
            goto L6b
        L4a:
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 != 0) goto L55
            VI1 r0 = new VI1
            r1 = 1
            r0.<init>()
            goto L48
        L55:
            int r0 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r0 != 0) goto L64
            int r0 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r0 != 0) goto L64
            VI1 r0 = new VI1
            r1 = 2
            r0.<init>()
            goto L48
        L64:
            VI1 r0 = new VI1
            r1 = 3
            r0.<init>()
            goto L48
        L6b:
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r5 = r4
            r4 = 0
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.XI1.<init>(java.lang.String, float[], Gs2, vd2, int):void");
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: a */
    public final float mo1485a(int i) {
        return this.f17568f;
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: b */
    public final float mo1486b(int i) {
        return this.f17567e;
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: c */
    public final boolean mo5078c() {
        return this.f17579q;
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: d */
    public final long mo1487d(float f, float f2, float f3) {
        double d = f;
        TI1 ti1 = this.f17578p;
        float mo5718c = (float) ti1.mo5718c(d);
        float mo5718c2 = (float) ti1.mo5718c(f2);
        float mo5718c3 = (float) ti1.mo5718c(f3);
        float[] fArr = this.f17571i;
        if (fArr.length < 9) {
            return 0L;
        }
        float f4 = (fArr[6] * mo5718c3) + (fArr[3] * mo5718c2) + (fArr[0] * mo5718c);
        float f5 = (fArr[7] * mo5718c3) + (fArr[4] * mo5718c2) + (fArr[1] * mo5718c);
        return (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: e */
    public final float mo1488e(float f, float f2, float f3) {
        double d = f;
        TI1 ti1 = this.f17578p;
        float mo5718c = (float) ti1.mo5718c(d);
        float mo5718c2 = (float) ti1.mo5718c(f2);
        float mo5718c3 = (float) ti1.mo5718c(f3);
        float[] fArr = this.f17571i;
        return (fArr[8] * mo5718c3) + (fArr[5] * mo5718c2) + (fArr[2] * mo5718c);
    }

    @Override // p000.AbstractC0934Nz
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || XI1.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        XI1 xi1 = (XI1) obj;
        C13579vd2 c13579vd2 = xi1.f17569g;
        if (Float.compare(xi1.f17567e, this.f17567e) != 0 || Float.compare(xi1.f17568f, this.f17568f) != 0 || !AbstractC10379bz0.m10859k(this.f17566d, xi1.f17566d) || !Arrays.equals(this.f17570h, xi1.f17570h)) {
            return false;
        }
        C13579vd2 c13579vd22 = this.f17569g;
        if (c13579vd22 != null) {
            return AbstractC10379bz0.m10859k(c13579vd22, c13579vd2);
        }
        if (c13579vd2 == null) {
            return true;
        }
        if (AbstractC10379bz0.m10859k(this.f17573k, xi1.f17573k)) {
            return AbstractC10379bz0.m10859k(this.f17576n, xi1.f17576n);
        }
        return false;
    }

    @Override // p000.AbstractC0934Nz
    /* renamed from: f */
    public final long mo1489f(float f, float f2, float f3, float f4, AbstractC0934Nz abstractC0934Nz) {
        float[] fArr = this.f17572j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        TI1 ti1 = this.f17575m;
        return AbstractC14007yB2.m36026d((float) ti1.mo5718c(f5), (float) ti1.mo5718c(f6), (float) ti1.mo5718c(f7), f4, abstractC0934Nz);
    }

    @Override // p000.AbstractC0934Nz
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.f17570h) + ((this.f17566d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.f17567e;
        int floatToIntBits = (hashCode + (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f17568f;
        int floatToIntBits2 = (floatToIntBits + (f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : Float.floatToIntBits(f2))) * 31;
        C13579vd2 c13579vd2 = this.f17569g;
        int hashCode2 = floatToIntBits2 + (c13579vd2 != null ? c13579vd2.hashCode() : 0);
        if (c13579vd2 == null) {
            return this.f17576n.hashCode() + ((this.f17573k.hashCode() + (hashCode2 * 31)) * 31);
        }
        return hashCode2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01e2, code lost:
    
        if ((((r25 - r12) * r3) - ((r1 - r15) * r11)) >= com.unity3d.services.UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XI1(java.lang.String r33, float[] r34, p000.Gs2 r35, float[] r36, p000.InterfaceC8372wV r37, p000.InterfaceC8372wV r38, float r39, float r40, p000.C13579vd2 r41, int r42) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.XI1.<init>(java.lang.String, float[], Gs2, float[], wV, wV, float, float, vd2, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XI1(java.lang.String r18, float[] r19, p000.Gs2 r20, final double r21, float r23, float r24, int r25) {
        /*
            r17 = this;
            r1 = r21
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            mV0 r3 = p000.XI1.f17565r
            if (r0 != 0) goto Lc
            r11 = r3
            goto L13
        Lc:
            UI1 r4 = new UI1
            r5 = 0
            r4.<init>()
            r11 = r4
        L13:
            if (r0 != 0) goto L17
        L15:
            r12 = r3
            goto L1e
        L17:
            UI1 r3 = new UI1
            r0 = 1
            r3.<init>()
            goto L15
        L1e:
            vd2 r15 = new vd2
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r15
            r0.<init>(r1, r3, r5, r7, r9)
            r10 = 0
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r13 = r23
            r14 = r24
            r16 = r25
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.XI1.<init>(java.lang.String, float[], Gs2, double, float, float, int):void");
    }
}

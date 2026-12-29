package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X32 implements InterfaceC7978ql, InterfaceC2015cR, InterfaceC8489yF {

    /* renamed from: a */
    public final /* synthetic */ Z32 f17381a;

    /* renamed from: b */
    public final C7770nu f17382b;

    /* renamed from: c */
    public C7770nu f17383c;

    /* renamed from: d */
    public EnumC9387Np1 f17384d = EnumC9387Np1.f10456b;

    /* renamed from: e */
    public final C12505p00 f17385e = C12505p00.f54523a;

    /* renamed from: f */
    public final /* synthetic */ Z32 f17386f;

    public X32(Z32 z32, C7770nu c7770nu) {
        this.f17386f = z32;
        this.f17381a = z32;
        this.f17382b = c7770nu;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: G */
    public final int mo1649G(float f) {
        return this.f17381a.mo1649G(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: I */
    public final float mo1650I(long j) {
        return this.f17381a.mo1650I(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: X */
    public final float mo1651X(int i) {
        return this.f17381a.mo1651X(i);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: Y */
    public final float mo1652Y(float f) {
        return f / this.f17381a.getDensity();
    }

    /* renamed from: c */
    public final Object m8119c(EnumC9387Np1 enumC9387Np1, AbstractC7556km abstractC7556km) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(abstractC7556km));
        c7770nu.m32863t();
        this.f17384d = enumC9387Np1;
        this.f17383c = c7770nu;
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f17381a.mo498d0();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: f0 */
    public final float mo1656f0(float f) {
        return this.f17381a.getDensity() * f;
    }

    @Override // p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        return this.f17385e;
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f17381a.getDensity();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: h */
    public final long mo1657h(float f) {
        return this.f17381a.mo1657h(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: i */
    public final long mo1658i(long j) {
        return this.f17381a.mo1658i(j);
    }

    /* renamed from: k */
    public final long m8120k() {
        Z32 z32 = this.f17386f;
        z32.getClass();
        long mo1660m0 = z32.mo1660m0(IK1.m3494s0(z32).f20646B.mo853d());
        long j = z32.f18984k;
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (mo1660m0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (mo1660m0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    /* renamed from: m */
    public final Bn2 m8121m() {
        Z32 z32 = this.f17386f;
        z32.getClass();
        return IK1.m3494s0(z32).f20646B;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: m0 */
    public final long mo1660m0(long j) {
        return this.f17381a.mo1660m0(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: n */
    public final float mo1661n(long j) {
        return this.f17381a.mo1661n(j);
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        Z32 z32 = this.f17386f;
        synchronized (z32.f18981h) {
            z32.f18980g.m8115k(this);
        }
        this.f17382b.resumeWith(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ZA0] */
    /* JADX WARN: Type inference failed for: r7v4, types: [ZA0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function2] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8122t(long r7, kotlin.jvm.functions.Function2 r9, p000.AbstractC0017AF r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof p000.U32
            if (r0 == 0) goto L13
            r0 = r10
            U32 r0 = (p000.U32) r0
            int r1 = r0.f15162i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15162i = r1
            goto L18
        L13:
            U32 r0 = new U32
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f15160g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f15162i
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            zZ1 r7 = r0.f15159f
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Throwable -> L29
            goto L68
        L29:
            r8 = move-exception
            goto L6e
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            p000.AbstractC13426uh0.m34954S(r10)
            r4 = 0
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 > 0) goto L4c
            nu r10 = r6.f17383c
            if (r10 == 0) goto L4c
            androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
            r2.<init>(r7)
            iI1 r2 = p000.AbstractC13426uh0.m34972o(r2)
            r10.resumeWith(r2)
        L4c:
            Z32 r10 = r6.f17386f
            SG r10 = r10.getCoroutineScope()
            V32 r2 = new V32
            r4 = 0
            r2.<init>(r7, r6, r4)
            r7 = 3
            zZ1 r7 = p000.AbstractC13263th0.m34687G(r10, r4, r4, r2, r7)
            r0.f15159f = r7     // Catch: java.lang.Throwable -> L29
            r0.f15162i = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r10 = r9.invoke(r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r10 != r1) goto L68
            return r1
        L68:
            androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r8 = androidx.compose.p003ui.input.pointer.CancelTimeoutCancellationException.f20641a
            r7.mo8854c(r8)
            return r10
        L6e:
            androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r9 = androidx.compose.p003ui.input.pointer.CancelTimeoutCancellationException.f20641a
            r7.mo8854c(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.X32.m8122t(long, kotlin.jvm.functions.Function2, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: u */
    public final long mo1662u(float f) {
        return this.f17381a.mo1662u(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8123v(long r5, kotlin.jvm.functions.Function2 r7, p000.AbstractC7556km r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof p000.W32
            if (r0 == 0) goto L13
            r0 = r8
            W32 r0 = (p000.W32) r0
            int r1 = r0.f16687h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16687h = r1
            goto L18
        L13:
            W32 r0 = new W32
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f16685f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16687h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> L3c
            return r8
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r8)
            r0.f16687h = r3     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> L3c
            java.lang.Object r5 = r4.m8122t(r5, r7, r0)     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> L3c
            if (r5 != r1) goto L3b
            return r1
        L3b:
            return r5
        L3c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.X32.m8123v(long, kotlin.jvm.functions.Function2, km):java.lang.Object");
    }
}

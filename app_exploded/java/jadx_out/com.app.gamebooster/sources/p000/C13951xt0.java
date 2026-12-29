package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: xt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13951xt0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f60723f;

    /* renamed from: g */
    public final /* synthetic */ C13136st0 f60724g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13951xt0(C13136st0 c13136st0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f60724g = c13136st0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13951xt0(this.f60724g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13951xt0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0029, code lost:
    
        if (p000.FB1.m2152Y(600, r7) == r1) goto L27;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            Ti2 r0 = p000.Ti2.f14964a
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r7.f60723f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1e
            if (r2 == r4) goto L1a
            if (r2 != r3) goto L12
            p000.AbstractC13426uh0.m34954S(r8)
            return r0
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L2c
        L1e:
            p000.AbstractC13426uh0.m34954S(r8)
            r7.f60723f = r4
            r5 = 600(0x258, double:2.964E-321)
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r7)
            if (r8 != r1) goto L2c
            goto L5e
        L2c:
            st0 r8 = r7.f60724g
            boolean r2 = r8.f57307n
            if (r2 == 0) goto L5f
            android.widget.RelativeLayout r2 = r8.f57310q
            if (r2 == 0) goto L5f
            r7.f60723f = r3
            Sq2 r3 = new Sq2
            r3.<init>()
            ut0 r4 = new ut0
            r4.<init>(r8, r3)
            boolean r8 = r8.f57297d
            r5 = 0
            if (r8 == 0) goto L49
            r8 = r5
            goto L4b
        L49:
            int r8 = p000.C13136st0.f57292w
        L4b:
            android.animation.ValueAnimator r8 = p000.C13136st0.m34454b(r2, r8, r5, r4)
            r8.start()
            jr r8 = r3.f14158a
            java.lang.Object r8 = r8.mo129d(r7)
            if (r8 != r1) goto L5b
            goto L5c
        L5b:
            r8 = r0
        L5c:
            if (r8 != r1) goto L79
        L5e:
            return r1
        L5f:
            r8.m34460h()
            Zr2 r8 = r8.f57312s
            if (r8 == 0) goto L79
            Vr2 r1 = r8.f19654a
            java.lang.Object r2 = r1.f16530l
            monitor-enter(r2)
            r1.f16531m = r4     // Catch: java.lang.Throwable -> L76
            r1.f16534p = r4     // Catch: java.lang.Throwable -> L76
            monitor-exit(r2)
            Vr2 r8 = r8.f19654a
            r8.m7759e()
            return r0
        L76:
            r8 = move-exception
            monitor-exit(r2)
            throw r8
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13951xt0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

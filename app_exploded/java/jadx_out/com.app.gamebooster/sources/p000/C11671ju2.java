package p000;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: ju2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11671ju2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f50482f;

    /* renamed from: g */
    public /* synthetic */ Object f50483g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f50484h;

    /* renamed from: i */
    public final /* synthetic */ VD1 f50485i;

    /* renamed from: j */
    public final /* synthetic */ XN0 f50486j;

    /* renamed from: k */
    public final /* synthetic */ C11834ku2 f50487k;

    /* renamed from: l */
    public final /* synthetic */ View f50488l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11671ju2(YE1 ye1, VD1 vd1, XN0 xn0, C11834ku2 c11834ku2, View view, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50484h = ye1;
        this.f50485i = vd1;
        this.f50486j = xn0;
        this.f50487k = c11834ku2;
        this.f50488l = view;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11671ju2 c11671ju2 = new C11671ju2(this.f50484h, this.f50485i, this.f50486j, this.f50487k, this.f50488l, interfaceC8489yF);
        c11671ju2.f50483g = obj;
        return c11671ju2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11671ju2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f50482f
            ku2 r2 = r10.f50487k
            XN0 r3 = r10.f50486j
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L20
            if (r1 != r4) goto L18
            java.lang.Object r0 = r10.f50483g
            ZA0 r0 = (p000.ZA0) r0
            p000.AbstractC13426uh0.m34954S(r11)     // Catch: java.lang.Throwable -> L16
            goto L69
        L16:
            r11 = move-exception
            goto L7c
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            p000.AbstractC13426uh0.m34954S(r11)
            java.lang.Object r11 = r10.f50483g
            SG r11 = (p000.InterfaceC1218SG) r11
            YE1 r1 = r10.f50484h     // Catch: java.lang.Throwable -> L57
            java.lang.Object r1 = r1.f18428a     // Catch: java.lang.Throwable -> L57
            X11 r1 = (p000.X11) r1     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L5a
            android.view.View r6 = r10.f50488l     // Catch: java.lang.Throwable -> L57
            android.content.Context r6 = r6.getContext()     // Catch: java.lang.Throwable -> L57
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L57
            e02 r6 = p000.AbstractC12160mu2.m32551a(r6)     // Catch: java.lang.Throwable -> L57
            java.lang.Object r7 = r6.getValue()     // Catch: java.lang.Throwable -> L57
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L57
            float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> L57
            Kl1 r8 = r1.f17365a     // Catch: java.lang.Throwable -> L57
            r8.m4182i(r7)     // Catch: java.lang.Throwable -> L57
            iu2 r7 = new iu2     // Catch: java.lang.Throwable -> L57
            r7.<init>(r6, r1, r5)     // Catch: java.lang.Throwable -> L57
            r1 = 3
            zZ1 r11 = p000.AbstractC13263th0.m34687G(r11, r5, r5, r7, r1)     // Catch: java.lang.Throwable -> L57
            goto L5b
        L57:
            r11 = move-exception
            r0 = r5
            goto L7c
        L5a:
            r11 = r5
        L5b:
            VD1 r1 = r10.f50485i     // Catch: java.lang.Throwable -> L78
            r10.f50483g = r11     // Catch: java.lang.Throwable -> L78
            r10.f50482f = r4     // Catch: java.lang.Throwable -> L78
            java.lang.Object r1 = r1.m7615M(r10)     // Catch: java.lang.Throwable -> L78
            if (r1 != r0) goto L68
            return r0
        L68:
            r0 = r11
        L69:
            if (r0 == 0) goto L6e
            r0.mo8854c(r5)
        L6e:
            HN0 r11 = r3.getLifecycle()
            r11.mo3079b(r2)
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        L78:
            r0 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
        L7c:
            if (r0 == 0) goto L81
            r0.mo8854c(r5)
        L81:
            HN0 r0 = r3.getLifecycle()
            r0.mo3079b(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11671ju2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

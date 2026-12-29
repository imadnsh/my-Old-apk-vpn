package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ih0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11467ih0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f47250f;

    /* renamed from: g */
    public /* synthetic */ Object f47251g;

    /* renamed from: h */
    public final /* synthetic */ C11630jh0 f47252h;

    /* renamed from: i */
    public final /* synthetic */ C0784Lg f47253i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC9260Lg0 f47254j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11467ih0(C11630jh0 c11630jh0, C0784Lg c0784Lg, AbstractC9260Lg0 abstractC9260Lg0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f47252h = c11630jh0;
        this.f47253i = c0784Lg;
        this.f47254j = abstractC9260Lg0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11467ih0 c11467ih0 = new C11467ih0(this.f47252h, this.f47253i, this.f47254j, interfaceC8489yF);
        c11467ih0.f47251g = obj;
        return c11467ih0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11467ih0) create((C13551vR1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0089 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            jh0 r0 = r10.f47252h
            androidx.glance.appwidget.GlanceRemoteViewsService r0 = r0.f50232a
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r10.f47250f
            r3 = 0
            Lg r4 = r10.f47253i
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L32
            if (r2 == r7) goto L2a
            if (r2 == r6) goto L22
            if (r2 != r5) goto L1a
            p000.AbstractC13426uh0.m34954S(r11)
            return r11
        L1a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L22:
            java.lang.Object r0 = r10.f47251g
            vR1 r0 = (p000.C13551vR1) r0
            p000.AbstractC13426uh0.m34954S(r11)
            goto L6b
        L2a:
            java.lang.Object r2 = r10.f47251g
            vR1 r2 = (p000.C13551vR1) r2
            p000.AbstractC13426uh0.m34954S(r11)
            goto L4d
        L32:
            p000.AbstractC13426uh0.m34954S(r11)
            java.lang.Object r11 = r10.f47251g
            vR1 r11 = (p000.C13551vR1) r11
            int r2 = r4.f8804a
            java.lang.String r2 = p000.AbstractC13426uh0.m34973p(r2)
            r10.f47251g = r11
            r10.f47250f = r7
            java.lang.Object r2 = r11.m35136a(r0, r2, r10)
            if (r2 != r1) goto L4a
            goto L88
        L4a:
            r9 = r2
            r2 = r11
            r11 = r9
        L4d:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L56
            return r3
        L56:
            Vg r11 = new Vg
            Lg0 r7 = r10.f47254j
            r8 = 252(0xfc, float:3.53E-43)
            r11.<init>(r7, r4, r3, r8)
            r10.f47251g = r2
            r10.f47250f = r6
            java.lang.Object r11 = r2.m35137b(r0, r11, r10)
            if (r11 != r1) goto L6a
            goto L88
        L6a:
            r0 = r2
        L6b:
            int r11 = r4.f8804a
            java.lang.String r11 = p000.AbstractC13426uh0.m34973p(r11)
            java.util.LinkedHashMap r0 = r0.f59059a
            java.lang.Object r11 = r0.get(r11)
            Vg r11 = (p000.C1437Vg) r11
            java.lang.String r0 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
            p000.AbstractC10379bz0.m10863o(r11, r0)
            r10.f47251g = r3
            r10.f47250f = r5
            java.lang.Object r11 = r11.m7725f(r10)
            if (r11 != r1) goto L89
        L88:
            return r1
        L89:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11467ih0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

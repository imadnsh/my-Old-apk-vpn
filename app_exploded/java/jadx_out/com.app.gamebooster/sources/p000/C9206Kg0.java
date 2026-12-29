package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* renamed from: Kg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9206Kg0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f8100f;

    /* renamed from: g */
    public /* synthetic */ Object f8101g;

    /* renamed from: h */
    public final /* synthetic */ Context f8102h;

    /* renamed from: i */
    public final /* synthetic */ C0784Lg f8103i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC9260Lg0 f8104j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9206Kg0(C0784Lg c0784Lg, InterfaceC8489yF interfaceC8489yF, AbstractC9260Lg0 abstractC9260Lg0, Context context) {
        super(2, interfaceC8489yF);
        this.f8102h = context;
        this.f8103i = c0784Lg;
        this.f8104j = abstractC9260Lg0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9206Kg0 c9206Kg0 = new C9206Kg0(this.f8103i, interfaceC8489yF, this.f8104j, this.f8102h);
        c9206Kg0.f8101g = obj;
        return c9206Kg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9206Kg0) create((C13551vR1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r10 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            Lg r0 = r9.f8103i
            int r1 = r0.f8804a
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r9.f8100f
            android.content.Context r4 = r9.f8102h
            r5 = 3
            r6 = 2
            r7 = 1
            Ti2 r8 = p000.Ti2.f14964a
            if (r3 == 0) goto L2f
            if (r3 == r7) goto L27
            if (r3 == r6) goto L23
            if (r3 != r5) goto L1b
            p000.AbstractC13426uh0.m34954S(r10)
            return r8
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L23:
            p000.AbstractC13426uh0.m34954S(r10)
            return r8
        L27:
            java.lang.Object r3 = r9.f8101g
            vR1 r3 = (p000.C13551vR1) r3
            p000.AbstractC13426uh0.m34954S(r10)
            goto L46
        L2f:
            p000.AbstractC13426uh0.m34954S(r10)
            java.lang.Object r10 = r9.f8101g
            r3 = r10
            vR1 r3 = (p000.C13551vR1) r3
            java.lang.String r10 = p000.AbstractC13426uh0.m34973p(r1)
            r9.f8101g = r3
            r9.f8100f = r7
            java.lang.Object r10 = r3.m35136a(r4, r10, r9)
            if (r10 != r2) goto L46
            goto L84
        L46:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r7 = 0
            if (r10 != 0) goto L63
            Vg r10 = new Vg
            Lg0 r1 = r9.f8104j
            r5 = 248(0xf8, float:3.48E-43)
            r10.<init>(r1, r0, r7, r5)
            r9.f8101g = r7
            r9.f8100f = r6
            java.lang.Object r10 = r3.m35137b(r4, r10, r9)
            if (r10 != r2) goto L85
            goto L84
        L63:
            java.lang.String r10 = p000.AbstractC13426uh0.m34973p(r1)
            java.util.LinkedHashMap r0 = r3.f59059a
            java.lang.Object r10 = r0.get(r10)
            Vg r10 = (p000.C1437Vg) r10
            java.lang.String r0 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
            p000.AbstractC10379bz0.m10863o(r10, r0)
            r9.f8101g = r7
            r9.f8100f = r5
            Og r0 = p000.C0979Og.f11045a
            java.lang.Object r10 = r10.m7724e(r0, r9)
            if (r10 != r2) goto L81
            goto L82
        L81:
            r10 = r8
        L82:
            if (r10 != r2) goto L85
        L84:
            return r2
        L85:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9206Kg0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

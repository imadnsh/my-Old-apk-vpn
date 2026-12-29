package p000;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.functions.Function2;

/* renamed from: Ig0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9098Ig0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f6520f;

    /* renamed from: g */
    public /* synthetic */ Object f6521g;

    /* renamed from: h */
    public final /* synthetic */ Context f6522h;

    /* renamed from: i */
    public final /* synthetic */ C0784Lg f6523i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC9260Lg0 f6524j;

    /* renamed from: k */
    public final /* synthetic */ Bundle f6525k;

    /* renamed from: l */
    public final /* synthetic */ P32 f6526l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9098Ig0(Context context, C0784Lg c0784Lg, AbstractC9260Lg0 abstractC9260Lg0, Bundle bundle, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6522h = context;
        this.f6523i = c0784Lg;
        this.f6524j = abstractC9260Lg0;
        this.f6525k = bundle;
        this.f6526l = (P32) interfaceC9040He0;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9098Ig0 c9098Ig0 = new C9098Ig0(this.f6522h, this.f6523i, this.f6524j, this.f6525k, this.f6526l, interfaceC8489yF);
        c9098Ig0.f6521g = obj;
        return c9098Ig0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9098Ig0) create((C13551vR1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0087, code lost:
    
        if (r11.f6526l.invoke(r3, r12, r11) != r2) goto L26;
     */
    /* JADX WARN: Type inference failed for: r0v5, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            Lg r0 = r11.f6523i
            int r1 = r0.f8804a
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r11.f6520f
            android.content.Context r4 = r11.f6522h
            r5 = 3
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L32
            if (r3 == r7) goto L2a
            if (r3 == r6) goto L22
            if (r3 != r5) goto L1a
            p000.AbstractC13426uh0.m34954S(r12)
            goto L8a
        L1a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L22:
            java.lang.Object r0 = r11.f6521g
            vR1 r0 = (p000.C13551vR1) r0
            p000.AbstractC13426uh0.m34954S(r12)
            goto L6a
        L2a:
            java.lang.Object r3 = r11.f6521g
            vR1 r3 = (p000.C13551vR1) r3
            p000.AbstractC13426uh0.m34954S(r12)
            goto L4b
        L32:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.Object r12 = r11.f6521g
            vR1 r12 = (p000.C13551vR1) r12
            java.lang.String r3 = p000.AbstractC13426uh0.m34973p(r1)
            r11.f6521g = r12
            r11.f6520f = r7
            java.lang.Object r3 = r12.m35136a(r4, r3, r11)
            if (r3 != r2) goto L48
            goto L89
        L48:
            r10 = r3
            r3 = r12
            r12 = r10
        L4b:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L6b
            Vg r12 = new Vg
            android.os.Bundle r7 = r11.f6525k
            r8 = 248(0xf8, float:3.48E-43)
            Lg0 r9 = r11.f6524j
            r12.<init>(r9, r0, r7, r8)
            r11.f6521g = r3
            r11.f6520f = r6
            java.lang.Object r12 = r3.m35137b(r4, r12, r11)
            if (r12 != r2) goto L69
            goto L89
        L69:
            r0 = r3
        L6a:
            r3 = r0
        L6b:
            java.lang.String r12 = p000.AbstractC13426uh0.m34973p(r1)
            java.util.LinkedHashMap r0 = r3.f59059a
            java.lang.Object r12 = r0.get(r12)
            Vg r12 = (p000.C1437Vg) r12
            java.lang.String r0 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
            p000.AbstractC10379bz0.m10863o(r12, r0)
            r0 = 0
            r11.f6521g = r0
            r11.f6520f = r5
            P32 r0 = r11.f6526l
            java.lang.Object r12 = r0.invoke(r3, r12, r11)
            if (r12 != r2) goto L8a
        L89:
            return r2
        L8a:
            Ti2 r12 = p000.Ti2.f14964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9098Ig0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

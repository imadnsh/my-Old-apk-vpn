package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ta */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8181ta extends P32 implements Function2 {

    /* renamed from: f */
    public int f57812f;

    /* renamed from: g */
    public /* synthetic */ Object f57813g;

    /* renamed from: h */
    public final /* synthetic */ C13943xq1 f57814h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8181ta(C13943xq1 c13943xq1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57814h = c13943xq1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8181ta c8181ta = new C8181ta(this.f57814h, interfaceC8489yF);
        c8181ta.f57813g = obj;
        return c8181ta;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8181ta) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0053  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0045 -> B:5:0x0048). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f57812f
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f57813g
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r9)
            goto L48
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.Object r9 = r8.f57813g
            SG r9 = (p000.InterfaceC1218SG) r9
            r1 = r9
        L21:
            boolean r9 = p000.AbstractC1676ZI.m8906F(r1)
            if (r9 == 0) goto L6f
            i3 r9 = p000.C6734i3.f46806p
            r8.f57813g = r1
            r8.f57812f = r2
            HG r3 = r8.get$context()
            V81 r4 = p000.V81.f16066g
            FG r3 = r3.get(r4)
            if (r3 != 0) goto L69
            HG r3 = r8.get$context()
            N11 r3 = p000.IK1.m3480e0(r3)
            java.lang.Object r9 = r3.mo4880i(r9, r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            xq1 r9 = r8.f57814h
            int[] r3 = r9.f60686t
            boolean r4 = r9.isAttachedToWindow()
            if (r4 != 0) goto L53
            goto L21
        L53:
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f60670d
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L65
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L65:
            r9.m35879g()
            goto L21
        L69:
            java.lang.ClassCastException r9 = new java.lang.ClassCastException
            r9.<init>()
            throw r9
        L6f:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8181ta.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

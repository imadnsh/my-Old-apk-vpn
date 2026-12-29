package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: vK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8295vK extends P32 implements Function1 {

    /* renamed from: f */
    public Object f58970f;

    /* renamed from: g */
    public int f58971g;

    /* renamed from: h */
    public final /* synthetic */ C0022AK f58972h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC0481HG f58973i;

    /* renamed from: j */
    public final /* synthetic */ Function2 f58974j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8295vK(C0022AK c0022ak, InterfaceC0481HG interfaceC0481HG, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f58972h = c0022ak;
        this.f58973i = interfaceC0481HG;
        this.f58974j = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C8295vK(this.f58972h, this.f58973i, this.f58974j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C8295vK) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0034, code lost:
    
        if (r9 == r0) goto L29;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f58971g
            AK r2 = r8.f58972h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r0 = r8.f58970f
            p000.AbstractC13426uh0.m34954S(r9)
            return r0
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r1 = r8.f58970f
            tJ r1 = (p000.C8163tJ) r1
            p000.AbstractC13426uh0.m34954S(r9)
            goto L4f
        L27:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L37
        L2b:
            p000.AbstractC13426uh0.m34954S(r9)
            r8.f58971g = r5
            java.lang.Object r9 = p000.C0022AK.m141f(r2, r5, r8)
            if (r9 != r0) goto L37
            goto L6f
        L37:
            r1 = r9
            tJ r1 = (p000.C8163tJ) r1
            uK r9 = new uK
            kotlin.jvm.functions.Function2 r6 = r8.f58974j
            r7 = 0
            r9.<init>(r6, r1, r7)
            r8.f58970f = r1
            r8.f58971g = r4
            HG r4 = r8.f58973i
            java.lang.Object r9 = p000.AbstractC13263th0.m34711c0(r4, r9, r8)
            if (r9 != r0) goto L4f
            goto L6f
        L4f:
            java.lang.Object r4 = r1.f57649b
            if (r4 == 0) goto L58
            int r4 = r4.hashCode()
            goto L59
        L58:
            r4 = 0
        L59:
            int r6 = r1.f57650c
            if (r4 != r6) goto L71
            java.lang.Object r1 = r1.f57649b
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r9)
            if (r1 != 0) goto L70
            r8.f58970f = r9
            r8.f58971g = r3
            java.lang.Object r1 = r2.m146j(r9, r5, r8)
            if (r1 != r0) goto L70
        L6f:
            return r0
        L70:
            return r9
        L71:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8295vK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y32 extends P32 implements Function2 {

    /* renamed from: f */
    public int f18224f;

    /* renamed from: g */
    public final /* synthetic */ Z32 f18225g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y32(Z32 z32, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f18225g = z32;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Y32(this.f18225g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Y32) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r1.invoke(r5, r4) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r1.invoke(r5, r4) == r0) goto L17;
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r4.f18224f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            p000.AbstractC13426uh0.m34954S(r5)
            goto L36
        L19:
            p000.AbstractC13426uh0.m34954S(r5)
            Z32 r5 = r4.f18225g
            P32 r1 = r5.f18976c
            if (r1 == 0) goto L2b
            r4.f18224f = r3
            java.lang.Object r5 = r1.invoke(r5, r4)
            if (r5 != r0) goto L36
            goto L35
        L2b:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r1 = r5.f18977d
            r4.f18224f = r2
            java.lang.Object r5 = r1.invoke(r5, r4)
            if (r5 != r0) goto L36
        L35:
            return r0
        L36:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y32.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

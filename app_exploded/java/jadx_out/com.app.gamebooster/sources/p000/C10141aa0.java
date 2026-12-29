package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: aa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10141aa0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f20132f;

    /* renamed from: g */
    public /* synthetic */ Object f20133g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13999y90 f20134h;

    /* renamed from: i */
    public final /* synthetic */ P32 f20135i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10141aa0(InterfaceC13999y90 interfaceC13999y90, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f20134h = interfaceC13999y90;
        this.f20135i = (P32) interfaceC9040He0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10141aa0 c10141aa0 = new C10141aa0(this.f20134h, this.f20135i, interfaceC8489yF);
        c10141aa0.f20133g = obj;
        return c10141aa0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10141aa0) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Type inference failed for: r4v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.f20132f
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r5.f20133g
            Z90 r0 = (p000.Z90) r0
            p000.AbstractC13426uh0.m34954S(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L11
            goto L43
        L11:
            r6 = move-exception
            goto L38
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            p000.AbstractC13426uh0.m34954S(r6)
            java.lang.Object r6 = r5.f20133g
            A90 r6 = (p000.A90) r6
            y90 r1 = r5.f20134h
            Z90 r3 = new Z90
            P32 r4 = r5.f20135i
            r3.<init>(r4, r6)
            r5.f20133g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L36
            r5.f20132f = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L36
            java.lang.Object r6 = r1.collect(r3, r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L36
            if (r6 != r0) goto L43
            return r0
        L36:
            r6 = move-exception
            r0 = r3
        L38:
            java.lang.Object r1 = r6.f51163a
            if (r1 != r0) goto L46
            HG r6 = r5.get$context()
            p000.AbstractC13426uh0.m34977v(r6)
        L43:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        L46:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10141aa0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

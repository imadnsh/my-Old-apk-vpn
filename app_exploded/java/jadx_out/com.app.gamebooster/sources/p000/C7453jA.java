package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: jA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7453jA extends P32 implements Function2 {

    /* renamed from: f */
    public A90 f49840f;

    /* renamed from: g */
    public int f49841g;

    /* renamed from: h */
    public final /* synthetic */ C13786ws1 f49842h;

    /* renamed from: i */
    public final /* synthetic */ A90 f49843i;

    /* renamed from: j */
    public final /* synthetic */ P32 f49844j;

    /* renamed from: k */
    public final /* synthetic */ Object f49845k;

    /* renamed from: l */
    public final /* synthetic */ C10089aB0 f49846l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7453jA(C13786ws1 c13786ws1, A90 a90, InterfaceC9040He0 interfaceC9040He0, Object obj, C10089aB0 c10089aB0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f49842h = c13786ws1;
        this.f49843i = a90;
        this.f49844j = (P32) interfaceC9040He0;
        this.f49845k = obj;
        this.f49846l = c10089aB0;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7453jA(this.f49842h, this.f49843i, this.f49844j, this.f49845k, this.f49846l, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7453jA) create((Ti2) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (r1.emit(r7, r6) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (r7 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0035, code lost:
    
        if (r7 == r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r4v1, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f49841g
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            p000.AbstractC13426uh0.m34954S(r7)
            goto L6b
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            A90 r1 = r6.f49840f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L60
        L22:
            p000.AbstractC13426uh0.m34954S(r7)
            Nv r7 = (p000.C0930Nv) r7
            java.lang.Object r7 = r7.f10536a
            goto L38
        L2a:
            p000.AbstractC13426uh0.m34954S(r7)
            r6.f49841g = r5
            ws1 r7 = r6.f49842h
            java.lang.Object r7 = r7.mo130m(r6)
            if (r7 != r0) goto L38
            goto L6a
        L38:
            boolean r1 = r7 instanceof p000.C0864Mv
            if (r1 == 0) goto L4a
            java.lang.Throwable r7 = p000.C0930Nv.m5060a(r7)
            if (r7 != 0) goto L49
            kotlinx.coroutines.flow.internal.AbortFlowException r7 = new kotlinx.coroutines.flow.internal.AbortFlowException
            aB0 r0 = r6.f49846l
            r7.<init>(r0)
        L49:
            throw r7
        L4a:
            pV r1 = p000.Y51.f18240g
            if (r7 != r1) goto L4f
            r7 = r2
        L4f:
            A90 r1 = r6.f49843i
            r6.f49840f = r1
            r6.f49841g = r4
            P32 r4 = r6.f49844j
            java.lang.Object r5 = r6.f49845k
            java.lang.Object r7 = r4.invoke(r5, r7, r6)
            if (r7 != r0) goto L60
            goto L6a
        L60:
            r6.f49840f = r2
            r6.f49841g = r3
            java.lang.Object r7 = r1.emit(r7, r6)
            if (r7 != r0) goto L6b
        L6a:
            return r0
        L6b:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7453jA.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

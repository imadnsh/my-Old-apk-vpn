package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: pA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7872pA extends P32 implements Function2 {

    /* renamed from: f */
    public C10089aB0 f54617f;

    /* renamed from: g */
    public int f54618g;

    /* renamed from: h */
    public /* synthetic */ Object f54619h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC13999y90 f54620i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13999y90 f54621j;

    /* renamed from: k */
    public final /* synthetic */ A90 f54622k;

    /* renamed from: l */
    public final /* synthetic */ P32 f54623l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7872pA(InterfaceC13999y90 interfaceC13999y90, InterfaceC13999y90 interfaceC13999y902, A90 a90, InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f54620i = interfaceC13999y90;
        this.f54621j = interfaceC13999y902;
        this.f54622k = a90;
        this.f54623l = (P32) interfaceC9040He0;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7872pA c7872pA = new C7872pA(this.f54620i, this.f54621j, this.f54622k, this.f54623l, interfaceC8489yF);
        c7872pA.f54619h = obj;
        return c7872pA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7872pA) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a7 A[Catch: all -> 0x0019, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0019, blocks: (B:6:0x0015, B:12:0x009f, B:16:0x00a7), top: B:5:0x0015 }] */
    /* JADX WARN: Type inference failed for: r7v4, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            TG r0 = p000.EnumC1281TG.f14601a
            int r2 = r1.f54618g
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L27
            if (r2 != r4) goto L1f
            aB0 r2 = r1.f54617f
            java.lang.Object r0 = r1.f54619h
            r4 = r0
            AD1 r4 = (p000.AD1) r4
            p000.AbstractC13426uh0.m34954S(r20)     // Catch: java.lang.Throwable -> L19 kotlinx.coroutines.flow.internal.AbortFlowException -> L1c
            goto L8e
        L19:
            r0 = move-exception
            goto La8
        L1c:
            r0 = move-exception
            goto L9f
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L27:
            p000.AbstractC13426uh0.m34954S(r20)
            java.lang.Object r2 = r1.f54619h
            SG r2 = (p000.InterfaceC1218SG) r2
            oA r6 = new oA
            y90 r7 = r1.f54620i
            r6.<init>(r7, r5)
            cr r7 = p000.EnumC6392cr.f42842a
            VG r8 = p000.EnumC1408VG.f16167a
            r9 = 4
            r10 = 0
            jr r7 = p000.AbstractC13426uh0.m34960a(r10, r9, r7)
            p00 r9 = p000.C12505p00.f54523a
            HG r9 = p000.AbstractC0677K8.m4022T(r2, r9)
            ws1 r14 = new ws1
            r14.<init>(r9, r7)
            r14.m33463i0(r8, r14, r6)
            aB0 r6 = p000.AbstractC13426uh0.m34962c()
            H r7 = new H
            r8 = 10
            r7.<init>(r6, r8)
            r14.mo30059k(r7)
            HG r12 = r2.getCoroutineContext()     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            java.lang.Object r13 = p000.AbstractC0492HP.m3115S(r12)     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            HG r2 = r2.getCoroutineContext()     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            HG r2 = r2.plus(r6)     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            mA r10 = new mA     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            y90 r11 = r1.f54621j     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            A90 r15 = r1.f54622k     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            P32 r7 = r1.f54623l     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            r18 = 0
            r17 = r6
            r16 = r7
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L9b
            r1.f54619h = r14     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            r1.f54617f = r6     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            r1.f54618g = r4     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            java.lang.Object r4 = p000.AbstractC0492HP.m3115S(r2)     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            java.lang.Object r2 = p000.AbstractC13263th0.m34713d0(r2, r3, r4, r10, r1)     // Catch: java.lang.Throwable -> L97 kotlinx.coroutines.flow.internal.AbortFlowException -> L99
            if (r2 != r0) goto L8d
            return r0
        L8d:
            r4 = r14
        L8e:
            r4.mo128c(r5)
            return r3
        L92:
            r4 = r14
            goto La8
        L94:
            r2 = r6
            r4 = r14
            goto L9f
        L97:
            r0 = move-exception
            goto L92
        L99:
            r0 = move-exception
            goto L94
        L9b:
            r0 = move-exception
            r6 = r17
            goto L94
        L9f:
            java.lang.Object r6 = r0.f51163a     // Catch: java.lang.Throwable -> L19
            if (r6 != r2) goto La7
            r4.mo128c(r5)
            return r3
        La7:
            throw r0     // Catch: java.lang.Throwable -> L19
        La8:
            r4.mo128c(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7872pA.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

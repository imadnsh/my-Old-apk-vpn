package p000;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: Ko1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9223Ko1 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f8205f;

    /* renamed from: g */
    public C9385No1 f8206g;

    /* renamed from: h */
    public int f8207h;

    /* renamed from: i */
    public final /* synthetic */ C9385No1 f8208i;

    /* renamed from: j */
    public final /* synthetic */ P32 f8209j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9223Ko1(C9385No1 c9385No1, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8208i = c9385No1;
        this.f8209j = (P32) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9223Ko1(this.f8208i, this.f8209j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9223Ko1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x003f, code lost:
    
        if (r10.m31419e(r9) == r0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [P32, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v7, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r9.f8207h
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            p000.AbstractC13426uh0.m34954S(r10)
            return r10
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1c:
            kotlinx.coroutines.sync.Mutex r1 = r9.f8205f
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Throwable -> L22
            goto L68
        L22:
            r10 = move-exception
            goto L88
        L25:
            No1 r1 = r9.f8206g
            kotlinx.coroutines.sync.Mutex r4 = r9.f8205f
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = r4
            goto L42
        L2e:
            p000.AbstractC13426uh0.m34954S(r10)
            No1 r1 = r9.f8208i
            j41 r10 = r1.f10444e
            r9.f8205f = r10
            r9.f8206g = r1
            r9.f8207h = r4
            java.lang.Object r4 = r10.m31419e(r9)
            if (r4 != r0) goto L42
            goto L86
        L42:
            android.view.textclassifier.TextClassifier r4 = r1.f10445f     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L51
            boolean r6 = p000.AbstractC8953Fo1.m2388A(r4)     // Catch: java.lang.Throwable -> L4d
            if (r6 == 0) goto L6c
            goto L51
        L4d:
            r0 = move-exception
            r1 = r10
            r10 = r0
            goto L88
        L51:
            Jo1 r4 = new Jo1     // Catch: java.lang.Throwable -> L4d
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L4d
            r9.f8205f = r10     // Catch: java.lang.Throwable -> L4d
            r9.f8206g = r5     // Catch: java.lang.Throwable -> L4d
            r9.f8207h = r3     // Catch: java.lang.Throwable -> L4d
            r6 = 300(0x12c, double:1.48E-321)
            java.lang.Object r1 = p000.C90.m1100m0(r6, r4, r9)     // Catch: java.lang.Throwable -> L4d
            if (r1 != r0) goto L65
            goto L86
        L65:
            r8 = r1
            r1 = r10
            r10 = r8
        L68:
            r4 = r10
            android.view.textclassifier.TextClassifier r4 = (android.view.textclassifier.TextClassifier) r4     // Catch: java.lang.Throwable -> L22
            r10 = r1
        L6c:
            j41 r10 = (p000.C11537j41) r10
            r10.m31421g(r5)
            Io1 r10 = new Io1
            P32 r1 = r9.f8209j
            r10.<init>(r4, r1, r5)
            r9.f8205f = r5
            r9.f8206g = r5
            r9.f8207h = r2
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r10 = p000.C90.m1100m0(r1, r10, r9)
            if (r10 != r0) goto L87
        L86:
            return r0
        L87:
            return r10
        L88:
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r5)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9223Ko1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

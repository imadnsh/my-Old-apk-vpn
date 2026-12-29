package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: tc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13248tc0 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f57851f;

    /* renamed from: g */
    public /* synthetic */ Object f57852g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC0481HG f57853h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC11248hI1 f57854i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13248tc0(InterfaceC0481HG interfaceC0481HG, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57853h = interfaceC0481HG;
        this.f57854i = (AbstractC11248hI1) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [hI1, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C13248tc0 c13248tc0 = new C13248tc0(this.f57853h, this.f57854i, interfaceC8489yF);
        c13248tc0.f57852g = obj;
        return c13248tc0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13248tc0) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r9 != r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, ql] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, ql] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [hI1, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0059 -> B:8:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0070 -> B:8:0x0028). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f57851f
            HG r2 = r8.f57853h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f57852g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f57852g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L60
        L2c:
            java.lang.Object r1 = r8.f57852g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.Object r9 = r8.f57852g
            ql r9 = (p000.InterfaceC7978ql) r9
        L3b:
            boolean r1 = p000.AbstractC13426uh0.m34939C(r2)
            if (r1 == 0) goto L74
            hI1 r1 = r8.f57854i     // Catch: java.util.concurrent.CancellationException -> L5c
            r8.f57852g = r9     // Catch: java.util.concurrent.CancellationException -> L5c
            r8.f57851f = r5     // Catch: java.util.concurrent.CancellationException -> L5c
            java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5c
            if (r1 != r0) goto L4e
            goto L72
        L4e:
            r1 = r9
        L4f:
            r8.f57852g = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f57851f = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            Np1 r9 = p000.EnumC9387Np1.f10457c     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = p000.U51.m7254m(r1, r9, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            goto L72
        L5c:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L60:
            boolean r6 = p000.AbstractC13426uh0.m34939C(r2)
            if (r6 == 0) goto L73
            r8.f57852g = r1
            r8.f57851f = r3
            Np1 r9 = p000.EnumC9387Np1.f10457c
            java.lang.Object r9 = p000.U51.m7254m(r1, r9, r8)
            if (r9 != r0) goto L28
        L72:
            return r0
        L73:
            throw r9
        L74:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13248tc0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

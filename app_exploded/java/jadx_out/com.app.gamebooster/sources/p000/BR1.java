package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f1064f;

    /* renamed from: g */
    public /* synthetic */ Object f1065g;

    /* renamed from: h */
    public final /* synthetic */ EI0 f1066h;

    /* renamed from: i */
    public final /* synthetic */ AtomicReference f1067i;

    /* renamed from: j */
    public final /* synthetic */ Function2 f1068j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BR1(Function1 function1, AtomicReference atomicReference, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1066h = (EI0) function1;
        this.f1067i = atomicReference;
        this.f1068j = function2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [EI0, kotlin.jvm.functions.Function1] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        BR1 br1 = new BR1(this.f1066h, this.f1067i, this.f1068j, interfaceC8489yF);
        br1.f1065g = obj;
        return br1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BR1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0055, code lost:
    
        if (p000.AbstractC13426uh0.m34968k(r9, r8) == r0) goto L21;
     */
    /* JADX WARN: Type inference failed for: r7v0, types: [EI0, kotlin.jvm.functions.Function1] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f1064f
            r2 = 0
            r3 = 2
            r4 = 1
            java.util.concurrent.atomic.AtomicReference r5 = r8.f1067i
            if (r1 == 0) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r8.f1065g
            AR1 r0 = (p000.AR1) r0
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L17
            goto L68
        L17:
            r9 = move-exception
            goto L78
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f1065g
            AR1 r1 = (p000.AR1) r1
            p000.AbstractC13426uh0.m34954S(r9)
            goto L58
        L29:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.Object r9 = r8.f1065g
            SG r9 = (p000.InterfaceC1218SG) r9
            AR1 r1 = new AR1
            HG r6 = r9.getCoroutineContext()
            ZA0 r6 = p000.AbstractC13426uh0.m34980y(r6)
            EI0 r7 = r8.f1066h
            java.lang.Object r9 = r7.invoke(r9)
            r1.<init>(r6, r9)
            java.lang.Object r9 = r5.getAndSet(r1)
            AR1 r9 = (p000.AR1) r9
            if (r9 == 0) goto L58
            ZA0 r9 = r9.f220a
            r8.f1065g = r1
            r8.f1064f = r4
            java.lang.Object r9 = p000.AbstractC13426uh0.m34968k(r9, r8)
            if (r9 != r0) goto L58
            goto L66
        L58:
            kotlin.jvm.functions.Function2 r9 = r8.f1068j     // Catch: java.lang.Throwable -> L76
            java.lang.Object r4 = r1.f221b     // Catch: java.lang.Throwable -> L76
            r8.f1065g = r1     // Catch: java.lang.Throwable -> L76
            r8.f1064f = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r9.invoke(r4, r8)     // Catch: java.lang.Throwable -> L76
            if (r9 != r0) goto L67
        L66:
            return r0
        L67:
            r0 = r1
        L68:
            boolean r1 = r5.compareAndSet(r0, r2)
            if (r1 == 0) goto L6f
            goto L75
        L6f:
            java.lang.Object r1 = r5.get()
            if (r1 == r0) goto L68
        L75:
            return r9
        L76:
            r9 = move-exception
            r0 = r1
        L78:
            boolean r1 = r5.compareAndSet(r0, r2)
            if (r1 != 0) goto L85
            java.lang.Object r1 = r5.get()
            if (r1 != r0) goto L85
            goto L78
        L85:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.BR1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

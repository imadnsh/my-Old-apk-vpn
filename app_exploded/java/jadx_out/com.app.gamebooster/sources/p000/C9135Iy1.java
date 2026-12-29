package p000;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: Iy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9135Iy1 extends P32 implements Function2 {

    /* renamed from: f */
    public Mutex f6773f;

    /* renamed from: g */
    public C9513Py1 f6774g;

    /* renamed from: h */
    public int f6775h;

    /* renamed from: i */
    public int f6776i;

    /* renamed from: j */
    public final /* synthetic */ C9513Py1 f6777j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9135Iy1(C9513Py1 c9513Py1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6777j = c9513Py1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9135Iy1(this.f6777j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9135Iy1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
    
        if (r3 == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0062 A[Catch: all -> 0x0015, LOOP:0: B:9:0x005c->B:11:0x0062, LOOP_END, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0011, B:8:0x0056, B:9:0x005c, B:11:0x0062, B:13:0x006c, B:21:0x0044), top: B:2:0x0007 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f6776i
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2d
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            Py1 r0 = r6.f6774g
            kotlinx.coroutines.sync.Mutex r1 = r6.f6773f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L15
            goto L56
        L15:
            r7 = move-exception
            goto L7c
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1f:
            int r1 = r6.f6775h
            Py1 r3 = r6.f6774g
            kotlinx.coroutines.sync.Mutex r5 = r6.f6773f
            p000.AbstractC13426uh0.m34954S(r7)
            r7 = r5
            r5 = r1
            r1 = r7
            r7 = r3
            goto L44
        L2d:
            p000.AbstractC13426uh0.m34954S(r7)
            Py1 r7 = r6.f6777j
            j41 r1 = r7.f12082o
            r6.f6773f = r1
            r6.f6774g = r7
            r5 = 0
            r6.f6775h = r5
            r6.f6776i = r3
            java.lang.Object r3 = r1.m31419e(r6)
            if (r3 != r0) goto L44
            goto L54
        L44:
            QA r3 = r7.f12081n     // Catch: java.lang.Throwable -> L15
            r6.f6773f = r1     // Catch: java.lang.Throwable -> L15
            r6.f6774g = r7     // Catch: java.lang.Throwable -> L15
            r6.f6775h = r5     // Catch: java.lang.Throwable -> L15
            r6.f6776i = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r3.m32633s(r6)     // Catch: java.lang.Throwable -> L15
            if (r2 != r0) goto L55
        L54:
            return r0
        L55:
            r0 = r7
        L56:
            java.util.ArrayList r7 = r0.f12075h     // Catch: java.lang.Throwable -> L15
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L15
        L5c:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L6c
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L15
            Qy1 r2 = (p000.InterfaceC9567Qy1) r2     // Catch: java.lang.Throwable -> L15
            r2.getClass()     // Catch: java.lang.Throwable -> L15
            goto L5c
        L6c:
            r0.m5789b()     // Catch: java.lang.Throwable -> L15
            zy1 r7 = r0.f12074g     // Catch: java.lang.Throwable -> L15
            r7.onDestroy()     // Catch: java.lang.Throwable -> L15
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r4)
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        L7c:
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9135Iy1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Kh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9208Kh0 extends P32 implements Function2 {

    /* renamed from: f */
    public AD1 f8111f;

    /* renamed from: g */
    public C6523er f8112g;

    /* renamed from: h */
    public int f8113h;

    /* renamed from: i */
    public final /* synthetic */ C7496jr f8114i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9208Kh0(C7496jr c7496jr, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8114i = c7496jr;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9208Kh0(this.f8114i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9208Kh0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:6:0x000d, B:7:0x0033, B:9:0x003b, B:10:0x0049, B:17:0x0057, B:19:0x0026, B:23:0x005a, B:26:0x005f, B:27:0x0060, B:34:0x0020, B:12:0x004a, B:14:0x0050), top: B:2:0x0005, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r3v4, types: [AD1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0030 -> B:7:0x0033). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f8113h
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            er r1 = r6.f8112g
            AD1 r3 = r6.f8111f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L11
            goto L33
        L11:
            r7 = move-exception
            goto L68
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            p000.AbstractC13426uh0.m34954S(r7)
            jr r3 = r6.f8114i
            er r7 = new er     // Catch: java.lang.Throwable -> L11
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L11
            r1 = r7
        L26:
            r6.f8111f = r3     // Catch: java.lang.Throwable -> L11
            r6.f8112g = r1     // Catch: java.lang.Throwable -> L11
            r6.f8113h = r2     // Catch: java.lang.Throwable -> L11
            java.lang.Object r7 = r1.m29205a(r6)     // Catch: java.lang.Throwable -> L11
            if (r7 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L11
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L11
            if (r7 == 0) goto L61
            java.lang.Object r7 = r1.m29206c()     // Catch: java.lang.Throwable -> L11
            Ti2 r7 = (p000.Ti2) r7     // Catch: java.lang.Throwable -> L11
            java.util.concurrent.atomic.AtomicBoolean r7 = p000.AbstractC9262Lh0.f8818b     // Catch: java.lang.Throwable -> L11
            r4 = 0
            r7.set(r4)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r7 = p000.VW1.f16303c     // Catch: java.lang.Throwable -> L11
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L11
            Jh0 r5 = p000.VW1.f16310j     // Catch: java.lang.Throwable -> L5e
            P31 r5 = r5.f14365h     // Catch: java.lang.Throwable -> L5e
            if (r5 == 0) goto L57
            boolean r5 = r5.m5526h()     // Catch: java.lang.Throwable -> L5e
            if (r5 != r2) goto L57
            r4 = r2
        L57:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
            if (r4 == 0) goto L26
            p000.VW1.m7641a()     // Catch: java.lang.Throwable -> L11
            goto L26
        L5e:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
            throw r0     // Catch: java.lang.Throwable -> L11
        L61:
            r7 = 0
            r3.mo128c(r7)
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        L68:
            throw r7     // Catch: java.lang.Throwable -> L69
        L69:
            r0 = move-exception
            p000.AbstractC10216az0.m10509e(r3, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9208Kh0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

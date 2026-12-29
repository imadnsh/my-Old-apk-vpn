package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: p21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12512p21 extends P32 implements Function2 {

    /* renamed from: f */
    public int f54539f;

    /* renamed from: g */
    public /* synthetic */ Object f54540g;

    /* renamed from: h */
    public final /* synthetic */ C2018cT f54541h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12512p21(C2018cT c2018cT, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f54541h = c2018cT;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C12512p21 c12512p21 = new C12512p21(this.f54541h, interfaceC8489yF);
        c12512p21.f54540g = obj;
        return c12512p21;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12512p21) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        if (p000.C2018cT.m11040a(r5, r6, r7, r8, r9, r12) != r0) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003c A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:7:0x0013, B:9:0x0032, B:11:0x003c, B:17:0x004e, B:25:0x0027), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0073 -> B:8:0x0016). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f54539f
            r2 = 0
            r3 = 2
            r4 = 1
            cT r5 = r12.f54541h
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r1 = r12.f54540g
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.lang.Throwable -> L18
        L16:
            r13 = r1
            goto L32
        L18:
            r0 = move-exception
            r13 = r0
            goto L7b
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L23:
            java.lang.Object r1 = r12.f54540g
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.lang.Throwable -> L18
            goto L4e
        L2b:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.f54540g
            SG r13 = (p000.InterfaceC1218SG) r13
        L32:
            HG r1 = r13.getCoroutineContext()     // Catch: java.lang.Throwable -> L18
            boolean r1 = p000.AbstractC13426uh0.m34939C(r1)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L76
            java.lang.Object r1 = r5.f22512f     // Catch: java.lang.Throwable -> L18
            jr r1 = (p000.C7496jr) r1     // Catch: java.lang.Throwable -> L18
            r12.f54540g = r13     // Catch: java.lang.Throwable -> L18
            r12.f54539f = r4     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.mo129d(r12)     // Catch: java.lang.Throwable -> L18
            if (r1 != r0) goto L4b
            goto L75
        L4b:
            r11 = r1
            r1 = r13
            r13 = r11
        L4e:
            r7 = r13
            i21 r7 = (p000.C11368i21) r7     // Catch: java.lang.Throwable -> L18
            java.lang.Object r13 = r5.f22511e     // Catch: java.lang.Throwable -> L18
            cR r13 = (p000.InterfaceC2015cR) r13     // Catch: java.lang.Throwable -> L18
            float r6 = p000.AbstractC11205h21.f45994a     // Catch: java.lang.Throwable -> L18
            float r8 = r13.mo1656f0(r6)     // Catch: java.lang.Throwable -> L18
            java.lang.Object r13 = r5.f22511e     // Catch: java.lang.Throwable -> L18
            cR r13 = (p000.InterfaceC2015cR) r13     // Catch: java.lang.Throwable -> L18
            float r6 = p000.AbstractC11205h21.f45995b     // Catch: java.lang.Throwable -> L18
            float r9 = r13.mo1656f0(r6)     // Catch: java.lang.Throwable -> L18
            java.lang.Object r13 = r5.f22508b     // Catch: java.lang.Throwable -> L18
            r6 = r13
            lO1 r6 = (p000.C11912lO1) r6     // Catch: java.lang.Throwable -> L18
            r12.f54540g = r1     // Catch: java.lang.Throwable -> L18
            r12.f54539f = r3     // Catch: java.lang.Throwable -> L18
            r10 = r12
            java.lang.Object r13 = p000.C2018cT.m11040a(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L18
            if (r13 != r0) goto L16
        L75:
            return r0
        L76:
            r5.f22513g = r2
            Ti2 r13 = p000.Ti2.f14964a
            return r13
        L7b:
            r5.f22513g = r2
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12512p21.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

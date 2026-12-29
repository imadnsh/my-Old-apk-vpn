package p000;

import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L32 extends P32 implements Function2 {

    /* renamed from: f */
    public M32 f8390f;

    /* renamed from: g */
    public String f8391g;

    /* renamed from: h */
    public PromiseImpl f8392h;

    /* renamed from: i */
    public int f8393i;

    /* renamed from: j */
    public /* synthetic */ Object f8394j;

    /* renamed from: k */
    public final /* synthetic */ PromiseImpl f8395k;

    /* renamed from: l */
    public final /* synthetic */ M32 f8396l;

    /* renamed from: m */
    public final /* synthetic */ String f8397m;

    /* renamed from: n */
    public final /* synthetic */ Object[] f8398n;

    /* renamed from: o */
    public final /* synthetic */ C6709hg f8399o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L32(PromiseImpl promiseImpl, M32 m32, String str, Object[] objArr, C6709hg c6709hg, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8395k = promiseImpl;
        this.f8396l = m32;
        this.f8397m = str;
        this.f8398n = objArr;
        this.f8399o = c6709hg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        L32 l32 = new L32(this.f8395k, this.f8396l, this.f8397m, this.f8398n, this.f8399o, interfaceC8489yF);
        l32.f8394j = obj;
        return l32;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((L32) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[Catch: all -> 0x007a, TryCatch #2 {all -> 0x007a, blocks: (B:15:0x0057, B:17:0x005c, B:19:0x0060, B:20:0x0085, B:21:0x008c, B:37:0x007c, B:38:0x0082, B:43:0x0026), top: B:42:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082 A[Catch: all -> 0x007a, TryCatch #2 {all -> 0x007a, blocks: (B:15:0x0057, B:17:0x005c, B:19:0x0060, B:20:0x0085, B:21:0x008c, B:37:0x007c, B:38:0x0082, B:43:0x0026), top: B:42:0x0026 }] */
    /* JADX WARN: Type inference failed for: r7v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f8394j
            SG r0 = (p000.InterfaceC1218SG) r0
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r8.f8393i
            expo.modules.kotlin.jni.PromiseImpl r3 = r8.f8395k
            r4 = 1
            if (r2 == 0) goto L23
            if (r2 != r4) goto L1b
            expo.modules.kotlin.jni.PromiseImpl r1 = r8.f8392h
            java.lang.String r2 = r8.f8391g
            M32 r4 = r8.f8390f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L19
            goto L49
        L19:
            r9 = move-exception
            goto L57
        L1b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L23:
            p000.AbstractC13426uh0.m34954S(r9)
            M32 r9 = r8.f8396l     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = r8.f8397m     // Catch: java.lang.Throwable -> L7a
            java.lang.Object[] r5 = r8.f8398n     // Catch: java.lang.Throwable -> L7a
            hg r6 = r8.f8399o     // Catch: java.lang.Throwable -> L7a
            P32 r7 = r9.f9150h     // Catch: java.lang.Throwable -> L54
            java.lang.Object[] r5 = p000.AbstractC6707he.m30079b(r9, r5, r6)     // Catch: java.lang.Throwable -> L54
            r8.f8394j = r0     // Catch: java.lang.Throwable -> L54
            r8.f8390f = r9     // Catch: java.lang.Throwable -> L54
            r8.f8391g = r2     // Catch: java.lang.Throwable -> L54
            r8.f8392h = r3     // Catch: java.lang.Throwable -> L54
            r8.f8393i = r4     // Catch: java.lang.Throwable -> L54
            java.lang.Object r4 = r7.invoke(r0, r5, r8)     // Catch: java.lang.Throwable -> L54
            if (r4 != r1) goto L45
            return r1
        L45:
            r1 = r4
            r4 = r9
            r9 = r1
            r1 = r3
        L49:
            boolean r0 = p000.AbstractC1676ZI.m8906F(r0)     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto Lba
            r1.resolve(r9)     // Catch: java.lang.Throwable -> L19
            goto Lba
        L54:
            r0 = move-exception
            r4 = r9
            r9 = r0
        L57:
            boolean r0 = r9 instanceof expo.modules.kotlin.exception.CodedException     // Catch: java.lang.Throwable -> L7a
            if (r0 != 0) goto L82
            boolean r0 = r9 instanceof expo.modules.core.errors.CodedException     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L7c
            expo.modules.kotlin.exception.CodedException r0 = new expo.modules.kotlin.exception.CodedException     // Catch: java.lang.Throwable -> L7a
            r1 = r9
            expo.modules.core.errors.CodedException r1 = (expo.modules.core.errors.CodedException) r1     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = r1.mo29222a()     // Catch: java.lang.Throwable -> L7a
            r5 = r9
            expo.modules.core.errors.CodedException r5 = (expo.modules.core.errors.CodedException) r5     // Catch: java.lang.Throwable -> L7a
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L7a
            expo.modules.core.errors.CodedException r9 = (expo.modules.core.errors.CodedException) r9     // Catch: java.lang.Throwable -> L7a
            java.lang.Throwable r9 = r9.getCause()     // Catch: java.lang.Throwable -> L7a
            r0.<init>(r1, r5, r9)     // Catch: java.lang.Throwable -> L7a
            goto L85
        L7a:
            r9 = move-exception
            goto L8d
        L7c:
            expo.modules.kotlin.exception.UnexpectedException r0 = new expo.modules.kotlin.exception.UnexpectedException     // Catch: java.lang.Throwable -> L7a
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L7a
            goto L85
        L82:
            r0 = r9
            expo.modules.kotlin.exception.CodedException r0 = (expo.modules.kotlin.exception.CodedException) r0     // Catch: java.lang.Throwable -> L7a
        L85:
            expo.modules.kotlin.exception.FunctionCallException r9 = new expo.modules.kotlin.exception.FunctionCallException     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = r4.f46419a     // Catch: java.lang.Throwable -> L7a
            r9.<init>(r1, r2, r0)     // Catch: java.lang.Throwable -> L7a
            throw r9     // Catch: java.lang.Throwable -> L7a
        L8d:
            boolean r0 = r3.f44523a
            if (r0 != 0) goto Lbd
            boolean r0 = r9 instanceof expo.modules.kotlin.exception.CodedException
            if (r0 == 0) goto L98
            expo.modules.kotlin.exception.CodedException r9 = (expo.modules.kotlin.exception.CodedException) r9
            goto Lb7
        L98:
            boolean r0 = r9 instanceof expo.modules.core.errors.CodedException
            if (r0 == 0) goto Lb1
            expo.modules.kotlin.exception.CodedException r0 = new expo.modules.kotlin.exception.CodedException
            expo.modules.core.errors.CodedException r9 = (expo.modules.core.errors.CodedException) r9
            java.lang.String r1 = r9.mo29222a()
            java.lang.String r2 = r9.getMessage()
            java.lang.Throwable r9 = r9.getCause()
            r0.<init>(r1, r2, r9)
        Laf:
            r9 = r0
            goto Lb7
        Lb1:
            expo.modules.kotlin.exception.UnexpectedException r0 = new expo.modules.kotlin.exception.UnexpectedException
            r0.<init>(r9)
            goto Laf
        Lb7:
            r3.mo8870f(r9)
        Lba:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        Lbd:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.L32.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

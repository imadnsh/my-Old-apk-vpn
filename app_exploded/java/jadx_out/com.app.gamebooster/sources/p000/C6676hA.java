package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: hA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6676hA extends P32 implements Function2 {

    /* renamed from: f */
    public InterfaceC8203tv f46133f;

    /* renamed from: g */
    public byte[] f46134g;

    /* renamed from: h */
    public int f46135h;

    /* renamed from: i */
    public int f46136i;

    /* renamed from: j */
    public int f46137j;

    /* renamed from: k */
    public /* synthetic */ Object f46138k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC13999y90[] f46139l;

    /* renamed from: m */
    public final /* synthetic */ InterfaceC13254te0 f46140m;

    /* renamed from: n */
    public final /* synthetic */ P32 f46141n;

    /* renamed from: o */
    public final /* synthetic */ A90 f46142o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6676hA(InterfaceC8489yF interfaceC8489yF, A90 a90, InterfaceC13254te0 interfaceC13254te0, InterfaceC9040He0 interfaceC9040He0, InterfaceC13999y90[] interfaceC13999y90Arr) {
        super(2, interfaceC8489yF);
        this.f46139l = interfaceC13999y90Arr;
        this.f46140m = interfaceC13254te0;
        this.f46141n = (P32) interfaceC9040He0;
        this.f46142o = a90;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C6676hA c6676hA = new C6676hA(interfaceC8489yF, this.f46142o, this.f46140m, this.f46141n, this.f46139l);
        c6676hA.f46138k = obj;
        return c6676hA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6676hA) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0095, code lost:
    
        if (r12 == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e2, code lost:
    
        if (r14.invoke(r13, r9, r19) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fa, code lost:
    
        if (r14.invoke(r13, r12, r19) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r8 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fc, code lost:
    
        return r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a3 A[LOOP_START, PHI: r8 r12
      0x00a3: PHI (r8v3 int) = (r8v2 int), (r8v4 int) binds: [B:13:0x009e, B:31:?] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r12v4 Gu0) = (r12v3 Gu0), (r12v10 Gu0) binds: [B:13:0x009e, B:31:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r14v4, types: [He0, P32] */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e2 -> B:10:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00fa -> B:10:0x0083). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6676hA.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

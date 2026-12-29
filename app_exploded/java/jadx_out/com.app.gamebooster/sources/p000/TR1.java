package p000;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f14706f;

    /* renamed from: g */
    public /* synthetic */ Object f14707g;

    /* renamed from: h */
    public final /* synthetic */ C1437Vg f14708h;

    /* renamed from: i */
    public final /* synthetic */ VD1 f14709i;

    /* renamed from: j */
    public final /* synthetic */ XE1 f14710j;

    /* renamed from: k */
    public final /* synthetic */ C11037g02 f14711k;

    /* renamed from: l */
    public final /* synthetic */ Context f14712l;

    /* renamed from: m */
    public final /* synthetic */ KG1 f14713m;

    /* renamed from: n */
    public final /* synthetic */ C9413Ob2 f14714n;

    /* renamed from: o */
    public final /* synthetic */ C9251Lb2 f14715o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC1218SG f14716p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TR1(C1437Vg c1437Vg, VD1 vd1, XE1 xe1, C11037g02 c11037g02, Context context, KG1 kg1, C9413Ob2 c9413Ob2, C9251Lb2 c9251Lb2, InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f14708h = c1437Vg;
        this.f14709i = vd1;
        this.f14710j = xe1;
        this.f14711k = c11037g02;
        this.f14712l = context;
        this.f14713m = kg1;
        this.f14714n = c9413Ob2;
        this.f14715o = c9251Lb2;
        this.f14716p = interfaceC1218SG;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        TR1 tr1 = new TR1(this.f14708h, this.f14709i, this.f14710j, this.f14711k, this.f14712l, this.f14713m, this.f14714n, this.f14715o, this.f14716p, interfaceC8489yF);
        tr1.f14707g = obj;
        return tr1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TR1) create((PD1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        if (r2 == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        if (r13 == r0) goto L27;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f14706f
            Ti2 r2 = p000.Ti2.f14964a
            XE1 r3 = r12.f14710j
            VD1 r4 = r12.f14709i
            r5 = 2
            g02 r6 = r12.f14711k
            r7 = 1
            if (r1 == 0) goto L24
            if (r1 == r7) goto L20
            if (r1 != r5) goto L18
            p000.AbstractC13426uh0.m34954S(r13)
            goto L7c
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            p000.AbstractC13426uh0.m34954S(r13)
            goto L5e
        L24:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.f14707g
            PD1 r13 = (p000.PD1) r13
            int r13 = r13.ordinal()
            if (r13 == 0) goto L8a
            r1 = 4
            if (r13 == r1) goto L35
            return r2
        L35:
            long r8 = r4.f16133a
            long r10 = r3.f17533a
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r13 > 0) goto L49
            java.lang.Object r13 = r6.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L85
        L49:
            KG1 r13 = r12.f14713m
            zZ r13 = r13.copy()
            IZ r13 = (p000.AbstractC0565IZ) r13
            r12.f14706f = r7
            Vg r1 = r12.f14708h
            android.content.Context r7 = r12.f14712l
            java.lang.Object r13 = r1.m7721b(r7, r13, r12)
            if (r13 != r0) goto L5e
            goto L7b
        L5e:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            java.lang.Object r1 = r6.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L85
            if (r13 == 0) goto L85
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r12.f14706f = r5
            r6.emit(r13, r12)
            if (r2 != r0) goto L7c
        L7b:
            return r0
        L7c:
            Lb2 r13 = r12.f14715o
            long r0 = r13.f8780a
            Ob2 r13 = r12.f14714n
            r13.m5282b(r0)
        L85:
            long r0 = r4.f16133a
            r3.f17533a = r0
            return r2
        L8a:
            SG r13 = r12.f14716p
            r0 = 0
            p000.AbstractC1676ZI.m8932k(r13, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.TR1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

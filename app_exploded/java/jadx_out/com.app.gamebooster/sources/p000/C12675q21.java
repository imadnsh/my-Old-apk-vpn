package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: q21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12675q21 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public Object f55273f;

    /* renamed from: g */
    public int f55274g;

    /* renamed from: h */
    public /* synthetic */ Object f55275h;

    /* renamed from: i */
    public final /* synthetic */ C6552fG f55276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12675q21(C6552fG c6552fG, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55276i = c6552fG;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C12675q21 c12675q21 = new C12675q21(this.f55276i, interfaceC8489yF);
        c12675q21.f55275h = obj;
        return c12675q21;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12675q21) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0037 -> B:5:0x0038). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r4.f55274g
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r4.f55273f
            java.lang.Object r3 = r4.f55275h
            rQ1 r3 = (p000.AbstractC12897rQ1) r3
            p000.AbstractC13426uh0.m34954S(r5)
            goto L38
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1b:
            p000.AbstractC13426uh0.m34954S(r5)
            java.lang.Object r5 = r4.f55275h
            rQ1 r5 = (p000.AbstractC12897rQ1) r5
            r3 = r5
        L23:
            fG r5 = r4.f55276i
            java.lang.Object r5 = r5.invoke()
            if (r5 == 0) goto L37
            r4.f55275h = r3
            r4.f55273f = r5
            r4.f55274g = r2
            r3.mo33531b(r4, r5)
            TG r5 = p000.EnumC1281TG.f14601a
            return r0
        L37:
            r1 = 0
        L38:
            if (r1 != 0) goto L23
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12675q21.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

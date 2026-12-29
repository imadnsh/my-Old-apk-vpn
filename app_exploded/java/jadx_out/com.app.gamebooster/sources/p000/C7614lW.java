package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: lW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7614lW extends P32 implements Function2 {

    /* renamed from: f */
    public YE1 f51614f;

    /* renamed from: g */
    public int f51615g;

    /* renamed from: h */
    public /* synthetic */ Object f51616h;

    /* renamed from: i */
    public final /* synthetic */ YE1 f51617i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC7743nW f51618j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7614lW(YE1 ye1, AbstractC7743nW abstractC7743nW, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51617i = ye1;
        this.f51618j = abstractC7743nW;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7614lW c7614lW = new C7614lW(this.f51617i, this.f51618j, interfaceC8489yF);
        c7614lW.f51616h = obj;
        return c7614lW;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7614lW) create((Function1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:6:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:5:0x0050). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f51615g
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            YE1 r1 = r6.f51614f
            java.lang.Object r3 = r6.f51616h
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            p000.AbstractC13426uh0.m34954S(r7)
            goto L50
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.f51616h
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r3 = r7
        L23:
            YE1 r1 = r6.f51617i
            java.lang.Object r7 = r1.f18428a
            boolean r4 = r7 instanceof p000.C1557XV
            if (r4 != 0) goto L56
            boolean r4 = r7 instanceof p000.C1360UV
            if (r4 != 0) goto L56
            boolean r4 = r7 instanceof p000.C1423VV
            r5 = 0
            if (r4 == 0) goto L37
            VV r7 = (p000.C1423VV) r7
            goto L38
        L37:
            r7 = r5
        L38:
            if (r7 == 0) goto L3d
            r3.invoke(r7)
        L3d:
            nW r7 = r6.f51618j
            jr r7 = r7.f53255g
            if (r7 == 0) goto L53
            r6.f51616h = r3
            r6.f51614f = r1
            r6.f51615g = r2
            java.lang.Object r7 = r7.mo129d(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = r7
            YV r5 = (p000.AbstractC1622YV) r5
        L53:
            r1.f18428a = r5
            goto L23
        L56:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7614lW.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

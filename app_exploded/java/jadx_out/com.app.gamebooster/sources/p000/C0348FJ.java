package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: FJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0348FJ extends P32 implements Function2 {

    /* renamed from: f */
    public Iterator f4136f;

    /* renamed from: g */
    public InterfaceC0087BJ f4137g;

    /* renamed from: h */
    public Object f4138h;

    /* renamed from: i */
    public int f4139i;

    /* renamed from: j */
    public /* synthetic */ Object f4140j;

    /* renamed from: k */
    public final /* synthetic */ List f4141k;

    /* renamed from: l */
    public final /* synthetic */ ArrayList f4142l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0348FJ(List list, ArrayList arrayList, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4141k = list;
        this.f4142l = arrayList;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0348FJ c0348fj = new C0348FJ(this.f4141k, this.f4142l, interfaceC8489yF);
        c0348fj.f4140j = obj;
        return c0348fj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0348FJ) create(obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r9.f4139i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r9.f4136f
            java.lang.Object r4 = r9.f4140j
            java.util.List r4 = (java.util.List) r4
            p000.AbstractC13426uh0.m34954S(r10)
            goto L3e
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Object r1 = r9.f4138h
            BJ r4 = r9.f4137g
            java.util.Iterator r5 = r9.f4136f
            java.lang.Object r6 = r9.f4140j
            java.util.List r6 = (java.util.List) r6
            p000.AbstractC13426uh0.m34954S(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L60
        L2f:
            p000.AbstractC13426uh0.m34954S(r10)
            java.lang.Object r10 = r9.f4140j
            java.util.List r1 = r9.f4141k
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r9.f4142l
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.next()
            BJ r5 = (p000.InterfaceC0087BJ) r5
            r9.f4140j = r4
            r9.f4136f = r1
            r9.f4137g = r5
            r9.f4138h = r10
            r9.f4139i = r3
            java.lang.Object r6 = r5.shouldMigrate(r10, r9)
            if (r6 != r0) goto L5b
            goto L81
        L5b:
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r5
            r5 = r8
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L84
            EJ r10 = new EJ
            r7 = 0
            r10.<init>(r6, r7)
            r4.add(r10)
            r9.f4140j = r4
            r9.f4136f = r5
            r9.f4137g = r7
            r9.f4138h = r7
            r9.f4139i = r2
            java.lang.Object r10 = r6.migrate(r1, r9)
            if (r10 != r0) goto L82
        L81:
            return r0
        L82:
            r1 = r5
            goto L3e
        L84:
            r10 = r1
            goto L82
        L86:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0348FJ.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package p000;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: ju0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11669ju0 extends P32 implements Function1 {

    /* renamed from: f */
    public ArrayList f50460f;

    /* renamed from: g */
    public int f50461g;

    /* renamed from: h */
    public final /* synthetic */ C9502Pt0 f50462h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11669ju0(C9502Pt0 c9502Pt0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f50462h = c9502Pt0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11669ju0(this.f50462h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11669ju0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        if (r8 == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0064 A[LOOP:0: B:7:0x005e->B:9:0x0064, LOOP_END] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f50461g
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            Pt0 r5 = r7.f50462h
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            java.util.ArrayList r0 = r7.f50460f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L53
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L40
        L22:
            p000.AbstractC13426uh0.m34954S(r8)
            Lm0 r8 = r5.f11974k
            r7.f50461g = r4
            lu0 r8 = (p000.C11995lu0) r8
            AP r1 = p000.AbstractC0624JU.f7176a
            IO r1 = p000.ExecutorC0554IO.f6345b
            nu0 r4 = new nu0
            r6 = 0
            r4.<init>(r8, r6)
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r1, r4, r7)
            if (r8 != r0) goto L3c
            goto L3d
        L3c:
            r8 = r2
        L3d:
            if (r8 != r0) goto L40
            goto L50
        L40:
            java.util.ArrayList r8 = r5.f11958E
            Lm0 r1 = r5.f11974k
            r7.f50460f = r8
            r7.f50461g = r3
            lu0 r1 = (p000.C11995lu0) r1
            java.lang.Object r1 = r1.m32338a(r7)
            if (r1 != r0) goto L51
        L50:
            return r0
        L51:
            r0 = r8
            r8 = r1
        L53:
            java.util.Collection r8 = (java.util.Collection) r8
            r0.addAll(r8)
            java.util.ArrayList r8 = r5.f11958E
            java.util.Iterator r8 = r8.iterator()
        L5e:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r8.next()
            Ys0 r0 = (p000.C9986Ys0) r0
            r1 = 0
            r0.f18871g = r1
            goto L5e
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11669ju0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

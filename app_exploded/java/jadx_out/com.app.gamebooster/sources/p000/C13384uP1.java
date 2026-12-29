package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: uP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13384uP1 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f58431f;

    /* renamed from: g */
    public /* synthetic */ Object f58432g;

    /* renamed from: h */
    public final /* synthetic */ C0473H9 f58433h;

    /* renamed from: i */
    public final /* synthetic */ C11437iV1 f58434i;

    /* renamed from: j */
    public final /* synthetic */ B72 f58435j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13384uP1(C0473H9 c0473h9, C11437iV1 c11437iV1, B72 b72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58433h = c0473h9;
        this.f58434i = c11437iV1;
        this.f58435j = b72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C13384uP1 c13384uP1 = new C13384uP1(this.f58433h, this.f58434i, this.f58435j, interfaceC8489yF);
        c13384uP1.f58432g = obj;
        return c13384uP1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13384uP1) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
    
        if (p000.AbstractC11621je0.m31647H(r2, r17.f58434i, r8, r7, r17) != r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d8, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (p000.AbstractC11621je0.m31667a0(r2, r8, r7, r17) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d6, code lost:
    
        if (p000.AbstractC11621je0.m31674e(r2, r8, r7, r5, r17) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x003b, code lost:
    
        if (r7 == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, java.util.List] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13384uP1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

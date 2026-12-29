package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: gK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6621gK extends P32 implements Function2 {

    /* renamed from: f */
    public C8163tJ f45508f;

    /* renamed from: g */
    public int f45509g;

    /* renamed from: h */
    public /* synthetic */ Object f45510h;

    /* renamed from: i */
    public final /* synthetic */ C0022AK f45511i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6621gK(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45511i = c0022ak;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C6621gK c6621gK = new C6621gK(this.f45511i, interfaceC8489yF);
        c6621gK.f45510h = obj;
        return c6621gK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6621gK) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r4.emit(r11, r10) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if ((r1 instanceof p000.V70) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00be A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6621gK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

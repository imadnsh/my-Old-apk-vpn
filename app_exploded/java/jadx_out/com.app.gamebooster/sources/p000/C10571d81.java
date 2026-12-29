package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: d81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10571d81 extends P32 implements Function2 {

    /* renamed from: f */
    public int f43168f;

    /* renamed from: g */
    public final /* synthetic */ boolean f43169g;

    /* renamed from: h */
    public final /* synthetic */ String f43170h;

    /* renamed from: i */
    public final /* synthetic */ C8224uF f43171i;

    /* renamed from: j */
    public final /* synthetic */ Q51 f43172j;

    /* renamed from: k */
    public final /* synthetic */ Q51 f43173k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10571d81(boolean z, String str, C8224uF c8224uF, Q51 q51, Q51 q512, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f43169g = z;
        this.f43170h = str;
        this.f43171i = c8224uF;
        this.f43172j = q51;
        this.f43173k = q512;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10571d81(this.f43169g, this.f43170h, this.f43171i, this.f43172j, this.f43173k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10571d81) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r4, r6, r16) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0106, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r2, r4, r16) != r3) goto L44;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10571d81.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

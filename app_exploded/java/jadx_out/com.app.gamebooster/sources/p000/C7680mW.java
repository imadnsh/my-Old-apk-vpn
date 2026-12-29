package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: mW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7680mW extends P32 implements Function2 {

    /* renamed from: f */
    public YE1 f52497f;

    /* renamed from: g */
    public YE1 f52498g;

    /* renamed from: h */
    public int f52499h;

    /* renamed from: i */
    public /* synthetic */ Object f52500i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC7743nW f52501j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7680mW(AbstractC7743nW abstractC7743nW, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f52501j = abstractC7743nW;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7680mW c7680mW = new C7680mW(this.f52501j, interfaceC8489yF);
        c7680mW.f52500i = obj;
        return c7680mW;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7680mW) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a8, code lost:
    
        if (r3.mo11034y0(r7, r6) != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d7, code lost:
    
        if (p000.AbstractC7743nW.m32727u0(r3, r6) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
    
        if (p000.AbstractC7743nW.m32727u0(r3, r6) != r0) goto L11;
     */
    /* JADX WARN: Path cross not found for [B:30:0x00c8, B:27:0x00b1], limit reached: 56 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0082 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c3 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ca -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00d7 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e5 -> B:7:0x0027). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7680mW.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

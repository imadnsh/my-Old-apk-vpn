package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: a62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10076a62 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f19817f;

    /* renamed from: g */
    public /* synthetic */ Object f19818g;

    /* renamed from: h */
    public final /* synthetic */ EnumC9387Np1 f19819h;

    /* renamed from: i */
    public final /* synthetic */ YE1 f19820i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10076a62(EnumC9387Np1 enumC9387Np1, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19819h = enumC9387Np1;
        this.f19820i = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10076a62 c10076a62 = new C10076a62(this.f19819h, this.f19820i, interfaceC8489yF);
        c10076a62.f19818g = obj;
        return c10076a62;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10076a62) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00c0, code lost:
    
        r4.f18428a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r7 != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r7.f8966c != 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        r4.f18428a = p000.FT0.f4271a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r7 = ((java.util.Collection) r8).size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r9 >= r7) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        r10 = (p000.C9765Up1) r8.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (r10.m7424b() != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
    
        r11 = (p000.X32) r1;
        r15 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
    
        if (p000.AbstractC12586pY0.m33296x(r10, r11.f17386f.f18984k, r11.m8120k()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        r9 = r9 + 1;
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        r4.f18428a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        r6 = p000.EnumC9387Np1.f10457c;
        r14.f19818g = r1;
        r14.f19817f = 2;
        r1 = (p000.X32) r1;
        r6 = r1.m8119c(r6, r14);
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a3, code lost:
    
        if (r6 != r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
    
        return r0;
     */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a3 -> B:6:0x00a6). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10076a62.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

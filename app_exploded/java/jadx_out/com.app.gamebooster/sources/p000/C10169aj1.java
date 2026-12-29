package p000;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* renamed from: aj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10169aj1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ Context f20293f;

    /* renamed from: g */
    public final /* synthetic */ C11637jj1 f20294g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10169aj1(InterfaceC8489yF interfaceC8489yF, C11637jj1 c11637jj1, Context context) {
        super(1, interfaceC8489yF);
        this.f20293f = context;
        this.f20294g = c11637jj1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10169aj1(interfaceC8489yF, this.f20294g, this.f20293f);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10169aj1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:77|(10:87|(8:94|95|96|97|98|(1:100)|101|(1:103)(3:104|(2:106|(2:108|(1:110))(2:112|113))(2:114|(1:116))|111))|120|95|96|97|98|(0)|101|(0)(0))|121|95|96|97|98|(0)|101|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x032f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0330, code lost:
    
        r0 = p000.AbstractC13426uh0.m34972o(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x033f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0341 A[Catch: all -> 0x02ee, TRY_ENTER, TryCatch #1 {, blocks: (B:26:0x02a0, B:27:0x02b9, B:29:0x02bf, B:34:0x02d2, B:37:0x02e0, B:31:0x02cc, B:77:0x02f6, B:94:0x031b, B:98:0x0334, B:101:0x0339, B:104:0x0341, B:108:0x034c, B:110:0x0354, B:112:0x0377, B:113:0x037c, B:114:0x037d, B:116:0x0385, B:119:0x0330, B:120:0x0320, B:121:0x0323, B:97:0x0326), top: B:25:0x02a0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r57) {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10169aj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

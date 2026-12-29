package p000;

import androidx.glance.session.SessionWorker;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OR1 extends P32 implements Function1 {

    /* renamed from: f */
    public Object f10895f;

    /* renamed from: g */
    public int f10896g;

    /* renamed from: h */
    public final /* synthetic */ SessionWorker f10897h;

    /* renamed from: i */
    public final /* synthetic */ C9413Ob2 f10898i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OR1(InterfaceC8489yF interfaceC8489yF, C9413Ob2 c9413Ob2, SessionWorker sessionWorker) {
        super(1, interfaceC8489yF);
        this.f10897h = sessionWorker;
        this.f10898i = c9413Ob2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new OR1(interfaceC8489yF, this.f10898i, this.f10897h);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((OR1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bc, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r0, r2, r12) != r7) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0051, code lost:
    
        if (r1 == r7) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.OR1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

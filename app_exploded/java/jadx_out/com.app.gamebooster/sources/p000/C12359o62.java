package p000;

import bolts.ExecutorException;
import java.util.concurrent.Executor;

/* renamed from: o62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12359o62 implements InterfaceC8557zF {

    /* renamed from: a */
    public final /* synthetic */ C14213zX1 f53750a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC8557zF f53751b;

    /* renamed from: c */
    public final /* synthetic */ Executor f53752c;

    public C12359o62(C14213zX1 c14213zX1, InterfaceC8557zF interfaceC8557zF, Executor executor) {
        this.f53750a = c14213zX1;
        this.f53751b = interfaceC8557zF;
        this.f53752c = executor;
    }

    @Override // p000.InterfaceC8557zF
    /* renamed from: a */
    public final void mo32223a(C13177t62 c13177t62) {
        C14213zX1 c14213zX1 = this.f53750a;
        InterfaceC8557zF interfaceC8557zF = this.f53751b;
        try {
            this.f53752c.execute(new RunnableC8478y4(c14213zX1, interfaceC8557zF, c13177t62, false, 8));
        } catch (Exception e) {
            c14213zX1.m36328b(new ExecutorException(e));
        }
    }
}

package com.ironsource;

import android.content.Context;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.InterfaceC5057ie;
import com.ironsource.environment.NetworkStateReceiver;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C7647m;
import p000.RunnableC7710n;

/* renamed from: com.ironsource.A9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3296A9 {

    /* renamed from: a */
    private final InterfaceC4922bf f27992a;

    /* renamed from: b */
    private final Runnable f27993b;

    /* renamed from: c */
    private final Function1 f27994c;

    /* renamed from: d */
    private final Function1 f27995d;

    /* renamed from: e */
    private final InterfaceC3697Wf f27996e;

    /* renamed from: f */
    private final C3314B9 f27997f;

    /* renamed from: g */
    private final Context f27998g;

    /* renamed from: h */
    private InterfaceC3697Wf.a f27999h;

    /* renamed from: i */
    private NetworkStateReceiver f28000i;

    /* renamed from: j */
    private boolean f28001j;

    /* renamed from: k */
    private boolean f28002k;

    public C3296A9(Context context, InterfaceC4922bf interfaceC4922bf, Runnable runnable, Function1 function1, Function1 function12, InterfaceC3697Wf interfaceC3697Wf, C3314B9 c3314b9) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC4922bf, "tools");
        AbstractC10379bz0.m10865q(runnable, "attempt");
        AbstractC10379bz0.m10865q(function1, "onSucceeded");
        AbstractC10379bz0.m10865q(function12, "onExhausted");
        AbstractC10379bz0.m10865q(interfaceC3697Wf, "taskScheduler");
        AbstractC10379bz0.m10865q(c3314b9, "policy");
        this.f27992a = interfaceC4922bf;
        this.f27993b = runnable;
        this.f27994c = function1;
        this.f27995d = function12;
        this.f27996e = interfaceC3697Wf;
        this.f27997f = c3314b9;
        this.f27998g = context.getApplicationContext();
    }

    /* renamed from: f */
    private final void m17605f() {
        NetworkStateReceiver networkStateReceiver = this.f28000i;
        if (networkStateReceiver != null) {
            InterfaceC4922bf interfaceC4922bf = this.f27992a;
            Context context = this.f27998g;
            AbstractC10379bz0.m10864p(context, "appContext");
            interfaceC4922bf.mo21129a(context, networkStateReceiver);
            this.f28000i = null;
        }
    }

    /* renamed from: g */
    private final void m17606g() {
        this.f28001j = true;
        this.f27997f.m17831a("noInternetConnection");
        InterfaceC4922bf interfaceC4922bf = this.f27992a;
        Context context = this.f27998g;
        AbstractC10379bz0.m10864p(context, "appContext");
        NetworkStateReceiver mo21125a = interfaceC4922bf.mo21125a(context, new C7647m(this, 0));
        this.f28000i = mo21125a;
        if (mo21125a == null) {
            this.f28001j = false;
            this.f27993b.run();
        }
    }

    /* renamed from: a */
    public final int m17607a() {
        return this.f27997f.m17835c();
    }

    /* renamed from: d */
    public final String m17611d() {
        return this.f27997f.m17834b();
    }

    @InterfaceC3460Jb
    /* renamed from: e */
    public final void m17612e() {
        InterfaceC4922bf interfaceC4922bf = this.f27992a;
        Context context = this.f27998g;
        AbstractC10379bz0.m10864p(context, "appContext");
        if (interfaceC4922bf.mo21137b(context)) {
            this.f27993b.run();
        } else {
            m17606g();
        }
    }

    /* renamed from: c */
    private final void m17603c() {
        this.f28002k = true;
        this.f28001j = false;
        InterfaceC3697Wf.a aVar = this.f27999h;
        if (aVar != null) {
            aVar.m20147a();
        }
        this.f27999h = null;
        m17605f();
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m17608a(C3427He c3427He) {
        AbstractC10379bz0.m10865q(c3427He, "sdkConfig");
        if (this.f28002k) {
            return;
        }
        m17603c();
        this.f27994c.invoke(c3427He);
    }

    /* renamed from: b */
    public final boolean m17610b() {
        return this.f27997f.m17836d();
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m17609a(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        if (this.f28002k) {
            return;
        }
        if (!this.f27997f.m17832a(c3463Je)) {
            m17603c();
            this.f27995d.invoke(c3463Je);
            return;
        }
        InterfaceC5057ie m17833b = this.f27997f.m17833b(c3463Je);
        if (m17833b instanceof InterfaceC5057ie.b) {
            this.f27999h = this.f27996e.mo19993b(this.f27993b, ((InterfaceC5057ie.b) m17833b).m22061b());
        } else {
            if (AbstractC10379bz0.m10859k(m17833b, InterfaceC5057ie.a.f35291a)) {
                m17603c();
                this.f27995d.invoke(c3463Je);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C3296A9(android.content.Context r7, com.ironsource.InterfaceC4922bf r8, java.lang.Runnable r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, com.ironsource.InterfaceC3697Wf r12, com.ironsource.C3314B9 r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r14 = r14 & 64
            if (r14 == 0) goto L17
            com.ironsource.B9 r0 = new com.ironsource.B9
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r14 = r0
        Lf:
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            goto L19
        L17:
            r14 = r13
            goto Lf
        L19:
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3296A9.<init>(android.content.Context, com.ironsource.bf, java.lang.Runnable, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.ironsource.Wf, com.ironsource.B9, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m17601a(boolean z) {
        this.f27992a.mo21140c(new RunnableC7710n(this, z, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17600a(C3296A9 c3296a9, boolean z) {
        if (c3296a9.f28001j && z) {
            c3296a9.f28001j = false;
            c3296a9.m17605f();
            c3296a9.f27997f.m17837e();
            c3296a9.f27992a.mo21144e();
            c3296a9.f27993b.run();
        }
    }
}

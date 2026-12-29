package com.ironsource;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.RunnableC11010fr2;
import p000.RunnableC11173gr2;
import p000.RunnableC11336hr2;
import p000.Rv2;
import p000.Zn2;

/* renamed from: com.ironsource.Xe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3714Xe implements InterfaceC3748Zc {

    /* renamed from: a */
    public static final C3714Xe f30197a = new C3714Xe();

    /* renamed from: b */
    private static final InterfaceC4922bf f30198b = new C4903af(null, 1, 0 == true ? 1 : 0);

    /* renamed from: com.ironsource.Xe$a */
    public static final class a implements InterfaceC3553Oe {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3553Oe f30199a;

        public a(InterfaceC3553Oe interfaceC3553Oe) {
            this.f30199a = interfaceC3553Oe;
        }

        @Override // com.ironsource.InterfaceC3553Oe
        /* renamed from: a */
        public void mo18645a(C3427He c3427He) {
            AbstractC10379bz0.m10865q(c3427He, "sdkConfig");
            C3714Xe.f30198b.mo21140c(new RunnableC11010fr2(c3427He, this.f30199a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m20214a(C3427He c3427He, InterfaceC3553Oe interfaceC3553Oe) {
            C3714Xe.f30197a.m20193a(c3427He, interfaceC3553Oe);
        }

        @Override // com.ironsource.InterfaceC3553Oe
        /* renamed from: a */
        public void mo18646a(C3463Je c3463Je) {
            AbstractC10379bz0.m10865q(c3463Je, "error");
            C3714Xe.f30198b.mo21136b(new RunnableC11173gr2(this.f30199a, c3463Je, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m20215a(InterfaceC3553Oe interfaceC3553Oe, C3463Je c3463Je) {
            interfaceC3553Oe.mo18646a(c3463Je);
        }
    }

    private C3714Xe() {
    }

    @Override // com.ironsource.InterfaceC3748Zc
    public void onInitFailed(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        f30198b.mo21140c(new Zn2(ironSourceError, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m20200b(Context context, C3589Qe c3589Qe, InterfaceC3553Oe interfaceC3553Oe) {
        new C5198na().m23126a(EnumC3571Pe.f29592b);
        f30197a.m20192a(context, c3589Qe, interfaceC3553Oe, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m20204d(Context context, C3589Qe c3589Qe, InterfaceC3553Oe interfaceC3553Oe) {
        C5176p m22887g = C5176p.m22887g();
        String m19418d = c3589Qe.m19418d();
        IronSource.EnumC5137a[] enumC5137aArr = (IronSource.EnumC5137a[]) c3589Qe.m19419e().toArray(new IronSource.EnumC5137a[0]);
        List<IronSource.EnumC5137a> m22908a = m22887g.m22908a(context, m19418d, false, (IronSource.EnumC5137a[]) Arrays.copyOf(enumC5137aArr, enumC5137aArr.length));
        AbstractC10379bz0.m10862n(m22908a);
        c3589Qe.m19415a(m22908a);
        new C5198na().m23126a(EnumC3571Pe.f29593c);
        f30197a.m20192a(context, c3589Qe, interfaceC3553Oe, true);
    }

    /* renamed from: c */
    public final void m20213c(Context context, C3589Qe c3589Qe, InterfaceC3553Oe interfaceC3553Oe) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c3589Qe, "initRequest");
        AbstractC10379bz0.m10865q(interfaceC3553Oe, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f30198b.mo21140c(new Rv2(context, c3589Qe, interfaceC3553Oe, 0));
    }

    /* renamed from: a */
    public final void m20211a(Context context, C3589Qe c3589Qe, InterfaceC3553Oe interfaceC3553Oe) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c3589Qe, "initRequest");
        AbstractC10379bz0.m10865q(interfaceC3553Oe, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f30198b.mo21140c(new Rv2(context, c3589Qe, interfaceC3553Oe, 1));
    }

    /* renamed from: a */
    private final void m20192a(Context context, C3589Qe c3589Qe, InterfaceC3553Oe interfaceC3553Oe, boolean z) {
        String m19420f = c3589Qe.m19420f();
        if (m19420f != null && m19420f.length() > 0) {
            C5176p.m22887g().m22932j(c3589Qe.m19420f());
        } else {
            c3589Qe = new C3589Qe(c3589Qe.m19418d(), C5176p.m22887g().m22930i(), AbstractC8207tz.m34826v1(c3589Qe.m19419e()));
        }
        C5176p m22887g = C5176p.m22887g();
        String m19418d = c3589Qe.m19418d();
        IronSource.EnumC5137a[] enumC5137aArr = (IronSource.EnumC5137a[]) c3589Qe.m19419e().toArray(new IronSource.EnumC5137a[0]);
        IronSourceError m22907a = m22887g.m22907a(context, m19418d, z, this, (IronSource.EnumC5137a[]) Arrays.copyOf(enumC5137aArr, enumC5137aArr.length));
        if (m22907a != null && m22907a.getErrorCode() != 2020) {
            if (m22907a.getErrorCode() == 2040) {
                C5115lf m22926d = C5176p.m22887g().m22926d();
                if (m22926d != null) {
                    f30198b.mo21140c(new RunnableC11336hr2(7, m22926d, interfaceC3553Oe));
                    return;
                }
            } else if (m22907a.getErrorCode() == 2030) {
                C3696We.f30142m.m20141a().m20140g();
                return;
            }
            f30198b.mo21136b(new RunnableC11336hr2(8, interfaceC3553Oe, m22907a));
            return;
        }
        C3696We.f30142m.m20141a().m20136a(context, c3589Qe, new a(interfaceC3553Oe), !z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m20201b(C5115lf c5115lf) {
        C3696We.f30142m.m20141a().m20137a(new C3606Re(c5115lf));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20198a(C5115lf c5115lf, InterfaceC3553Oe interfaceC3553Oe) {
        f30197a.m20193a(new C3427He(new C3606Re(c5115lf)), interfaceC3553Oe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20196a(InterfaceC3553Oe interfaceC3553Oe, IronSourceError ironSourceError) {
        interfaceC3553Oe.mo18646a(new C3463Je(ironSourceError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m20193a(C3427He c3427He, InterfaceC3553Oe interfaceC3553Oe) {
        if (!C5176p.m22887g().m22915a(C3696We.f30142m.m20141a().m20139e(), c3427He.m18539d())) {
            f30198b.mo21136b(new Zn2(interfaceC3553Oe, 6));
        } else {
            f30198b.mo21136b(new RunnableC11010fr2(interfaceC3553Oe, c3427He, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20194a(InterfaceC3553Oe interfaceC3553Oe) {
        interfaceC3553Oe.mo18646a(new C3463Je(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "An unknown error has occurred"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20195a(InterfaceC3553Oe interfaceC3553Oe, C3427He c3427He) {
        interfaceC3553Oe.mo18645a(c3427He);
    }

    @Override // com.ironsource.InterfaceC3748Zc
    /* renamed from: a */
    public void mo20212a(C5115lf c5115lf) {
        AbstractC10379bz0.m10865q(c5115lf, "serverResponse");
        f30198b.mo21140c(new Zn2(c5115lf, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20199a(IronSourceError ironSourceError) {
        C3696We.f30142m.m20141a().m20138b(new C3463Je(ironSourceError));
    }
}

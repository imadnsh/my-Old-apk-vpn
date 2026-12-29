package p000;

import android.content.Context;
import android.os.Build;
import com.google.firebase.messaging.Constants;
import com.ironsource.C4933c7;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: w22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13654w22 implements InterfaceC11491ip0, InterfaceC12300nn0, InterfaceC10032Zo0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f59484a;

    /* renamed from: b */
    public final InterfaceC10349bp0 f59485b;

    /* renamed from: c */
    public final C13980y22 f59486c;

    /* renamed from: d */
    public final F20 f59487d;

    /* renamed from: e */
    public C12676q22 f59488e;

    public C13654w22(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC10349bp0 interfaceC10349bp0, C13980y22 c13980y22) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_sessionService");
        AbstractC10379bz0.m10865q(c13980y22, "_subscriptionModelStore");
        this.f59484a = interfaceC9864Wl0;
        this.f59485b = interfaceC10349bp0;
        this.f59486c = c13980y22;
        this.f59487d = new F20();
        this.f59488e = new C12676q22(C12994s00.f56619a, new Ri2());
        Iterator it = c13980y22.m10931f().iterator();
        while (it.hasNext()) {
            m35306b((C13817x22) it.next());
        }
        this.f59486c.f22225c.mo2069i(this);
        ((HR1) this.f59485b).mo2069i(this);
    }

    /* renamed from: a */
    public final void m35305a(L22 l22, String str, K22 k22) {
        String str2;
        if (l22 != L22.PUSH) {
            C9591Rj1.f13307a.getClass();
            str2 = C9591Rj1.m6470a(str);
        } else {
            str2 = str;
        }
        PS0.m5637d(EnumC10941fS0.DEBUG, "SubscriptionManager.addSubscription(type: " + l22 + ", address: " + str2 + ')');
        C13817x22 c13817x22 = new C13817x22();
        C11645jm0.f50358a.getClass();
        c13817x22.m5843z(C11645jm0.m31771a());
        c13817x22.m35643P(true);
        c13817x22.m35646T(l22);
        Q01.m5820J(c13817x22, SafeDKWebAppInterface.f40850j, str, 12);
        if (k22 == null) {
            k22 = K22.SUBSCRIBED;
        }
        c13817x22.m35645S(k22);
        this.f59486c.m10927a(c13817x22, "NORMAL");
    }

    /* renamed from: b */
    public final void m35306b(C13817x22 c13817x22) {
        InterfaceC11002fp0 c14211zW1;
        int i = AbstractC12839r22.f55915a[c13817x22.getType().ordinal()];
        if (i == 1) {
            c14211zW1 = new C14211zW1(c13817x22);
        } else if (i == 2) {
            c14211zW1 = new C8310vZ(c13817x22);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c14211zW1 = new C8697Av1(c13817x22);
        }
        ArrayList m34826v1 = AbstractC8207tz.m34826v1(this.f59488e.f55277a);
        if (c13817x22.getType() == L22.PUSH) {
            InterfaceC9006Go0 m33467a = this.f59488e.m33467a();
            AbstractC10379bz0.m10863o(m33467a, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            C8697Av1 c8697Av1 = (C8697Av1) m33467a;
            F20 f20 = ((C8697Av1) c14211zW1).f669b;
            F20 f202 = c8697Av1.f669b;
            f20.getClass();
            AbstractC10379bz0.m10865q(f202, Constants.MessagePayloadKeys.FROM);
            synchronized (f20.f3923a) {
                Iterator it = f202.f3923a.iterator();
                while (it.hasNext()) {
                    f20.mo2069i(it.next());
                }
            }
            m34826v1.remove(c8697Av1);
        }
        m34826v1.add(c14211zW1);
        this.f59488e = new C12676q22(m34826v1, new Ri2());
        this.f59487d.m2065a(new C13002s22(c14211zW1));
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: c */
    public final void mo5664c(T01 t01, String str) {
        Object obj;
        AbstractC10379bz0.m10865q(t01, "args");
        Q01 q01 = t01.f14305a;
        AbstractC10379bz0.m10865q(str, "tag");
        Iterator it = this.f59488e.f55277a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            InterfaceC11002fp0 interfaceC11002fp0 = (InterfaceC11002fp0) obj;
            AbstractC10379bz0.m10863o(interfaceC11002fp0, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
            if (AbstractC10379bz0.m10859k(q01, ((AbstractC11369i22) interfaceC11002fp0).f46786a)) {
                break;
            }
        }
        InterfaceC11002fp0 interfaceC11002fp02 = (InterfaceC11002fp0) obj;
        if (interfaceC11002fp02 == null) {
            AbstractC10379bz0.m10863o(q01, "null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionModel");
            m35306b((C13817x22) q01);
        } else {
            if (interfaceC11002fp02 instanceof C8697Av1) {
                ((C8697Av1) interfaceC11002fp02).f669b.m2066b(new C13165t22(interfaceC11002fp02));
            }
            this.f59487d.m2065a(new C13328u22(interfaceC11002fp02, t01));
        }
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: e */
    public final void mo5687e(long j) {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: f */
    public final void mo5688f() {
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: g */
    public final void mo5666g(Q01 q01, String str) {
        C13817x22 c13817x22 = (C13817x22) q01;
        AbstractC10379bz0.m10865q(c13817x22, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        m35306b(c13817x22);
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: h */
    public final void mo5667h(Q01 q01, String str) {
        Object obj;
        C13817x22 c13817x22 = (C13817x22) q01;
        AbstractC10379bz0.m10865q(c13817x22, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (c13817x22.getType() == L22.PUSH) {
            return;
        }
        Iterator it = this.f59488e.f55277a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC10379bz0.m10859k(((AbstractC11369i22) ((InterfaceC11002fp0) obj)).m30166a(), c13817x22.getId())) {
                    break;
                }
            }
        }
        InterfaceC11002fp0 interfaceC11002fp0 = (InterfaceC11002fp0) obj;
        if (interfaceC11002fp0 != null) {
            ArrayList m34826v1 = AbstractC8207tz.m34826v1(this.f59488e.f55277a);
            m34826v1.remove(interfaceC11002fp0);
            this.f59488e = new C12676q22(m34826v1, new Ri2());
            this.f59487d.m2065a(new C13491v22(interfaceC11002fp0));
        }
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        this.f59487d.mo2069i((InterfaceC11328hp0) obj);
    }

    /* renamed from: k */
    public final void m35307k(AbstractC11369i22 abstractC11369i22) {
        PS0.m5637d(EnumC10941fS0.DEBUG, "SubscriptionManager.removeSubscription(subscription: " + abstractC11369i22 + ')');
        ((AbstractC10386c11) this.f59486c).m10934k(abstractC11369i22.m30166a(), "NORMAL");
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: q */
    public final void mo5689q() {
        InterfaceC11002fp0 m33467a = this.f59488e.m33467a();
        if (m33467a instanceof Ri2) {
            return;
        }
        AbstractC10379bz0.m10863o(m33467a, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        C13817x22 c13817x22 = ((AbstractC11369i22) m33467a).f46786a;
        C10157af1.f20200a.getClass();
        c13817x22.m35644R(C10157af1.m9308a());
        String str = Build.VERSION.RELEASE;
        AbstractC10379bz0.m10864p(str, "RELEASE");
        c13817x22.m35642O(str);
        C6696hT c6696hT = C6696hT.f46304a;
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f59484a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context);
        c6696hT.getClass();
        String m30065a = C6696hT.m30065a(context);
        if (m30065a != null) {
            c13817x22.m35641N(m30065a);
        }
        AndroidUtils androidUtils = AndroidUtils.f38450a;
        Context context2 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context2);
        androidUtils.getClass();
        String m24979a = AndroidUtils.m24979a(context2);
        if (m24979a != null) {
            c13817x22.m35640L(m24979a);
        }
    }
}

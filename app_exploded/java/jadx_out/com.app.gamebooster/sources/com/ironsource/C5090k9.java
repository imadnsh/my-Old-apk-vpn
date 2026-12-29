package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import io.sentry.android.core.RunnableC6909J0;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8539yz;
import p000.C11441iX1;
import p000.RunnableC11393iA2;

/* renamed from: com.ironsource.k9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5090k9 implements InterfaceC3689W7 {

    /* renamed from: a */
    private final InterfaceC3564P7 f35405a;

    /* renamed from: b */
    private final C3478Kb f35406b;

    /* renamed from: c */
    private final C5071j9 f35407c;

    /* renamed from: d */
    private boolean f35408d;

    /* renamed from: e */
    private final List<Pair<String, LevelPlayImpressionDataListener>> f35409e;

    /* renamed from: f */
    private Set<String> f35410f;

    public C5090k9() {
        this(null, null, null, 7, null);
    }

    @Override // com.ironsource.InterfaceC3689W7
    /* renamed from: a */
    public void mo20038a(String str, LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        AbstractC10379bz0.m10865q(str, "subscriberId");
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35406b.m18872a(new RunnableC11393iA2(this, str, levelPlayImpressionDataListener, 0));
    }

    public C5090k9(InterfaceC3564P7 interfaceC3564P7, C3478Kb c3478Kb, C5071j9 c5071j9) {
        AbstractC10379bz0.m10865q(interfaceC3564P7, "epService");
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        AbstractC10379bz0.m10865q(c5071j9, "reporter");
        this.f35405a = interfaceC3564P7;
        this.f35406b = c3478Kb;
        this.f35407c = c5071j9;
        this.f35409e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22192a(C5090k9 c5090k9, String str, LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        c5090k9.f35407c.m22101a(str, levelPlayImpressionDataListener.getClass());
        if (c5090k9.f35408d) {
            c5090k9.m22197b(str, levelPlayImpressionDataListener);
        } else {
            IronLog.INTERNAL.verbose("queuing listener pre-init: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
            c5090k9.f35409e.add(new Pair<>(str, levelPlayImpressionDataListener));
        }
    }

    /* renamed from: b */
    private final void m22197b(String str, LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        if (!m22198b(str)) {
            IronLog.INTERNAL.verbose("subscription denied for: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
            this.f35407c.m22102a(str, levelPlayImpressionDataListener.getClass(), m22195a(str));
        } else {
            IronLog.INTERNAL.verbose("subscription approved for: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
            C5176p.m22887g().mo22921b(new C5256qb(levelPlayImpressionDataListener));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C5090k9(InterfaceC3564P7 interfaceC3564P7, C3478Kb c3478Kb, C5071j9 c5071j9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4957dc.f34873x.m21537d().mo20259h() : interfaceC3564P7, (i & 2) != 0 ? new C3478Kb() : c3478Kb, (i & 4) != 0 ? new C5071j9(null, 1, 0 == true ? 1 : 0) : c5071j9);
    }

    /* renamed from: b */
    private final boolean m22198b(String str) {
        Set<String> set;
        if (this.f35405a.mo18068J() && (set = this.f35410f) != null) {
            return set.contains(str);
        }
        return true;
    }

    @Override // com.ironsource.InterfaceC3689W7
    /* renamed from: a */
    public void mo20037a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35406b.m18872a(new RunnableC6909J0(18, this, levelPlayImpressionDataListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22191a(C5090k9 c5090k9, LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        c5090k9.f35407c.m22100a(levelPlayImpressionDataListener.getClass());
        if (!c5090k9.f35408d) {
            IronLog.INTERNAL.verbose("removing listener pre-init: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
            AbstractC8539yz.m36248A0(c5090k9.f35409e, new C11441iX1(levelPlayImpressionDataListener, 15));
        } else {
            C5176p.m22887g().mo22911a(new C5256qb(levelPlayImpressionDataListener));
        }
    }

    @Override // com.ironsource.InterfaceC3689W7
    /* renamed from: a */
    public void mo20039a(Set<String> set) {
        this.f35406b.m18872a(new RunnableC6909J0(19, this, set));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22193a(C5090k9 c5090k9, Set set) {
        c5090k9.f35410f = set;
        c5090k9.f35408d = true;
        List<Pair> m34825u1 = AbstractC8207tz.m34825u1(c5090k9.f35409e);
        c5090k9.f35409e.clear();
        for (Pair pair : m34825u1) {
            c5090k9.m22197b((String) pair.f51157a, (LevelPlayImpressionDataListener) pair.f51158b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final boolean m22194a(LevelPlayImpressionDataListener levelPlayImpressionDataListener, Pair pair) {
        AbstractC10379bz0.m10865q(pair, "it");
        return AbstractC10379bz0.m10859k(pair.f51158b, levelPlayImpressionDataListener);
    }

    /* renamed from: a */
    private final boolean m22195a(String str) {
        Set<String> set = this.f35410f;
        return (set == null || set.isEmpty() || set.contains(str)) ? false : true;
    }
}

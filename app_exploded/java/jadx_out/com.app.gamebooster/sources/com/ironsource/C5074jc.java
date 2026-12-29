package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C5142d;
import io.sentry.android.core.RunnableC6909J0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.RunnableC12808qs1;
import p000.RunnableC6677hB;

@InterfaceC3460Jb
/* renamed from: com.ironsource.jc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5074jc {

    /* renamed from: a */
    private final C4908b1 f35338a;

    /* renamed from: b */
    private final C3505M2 f35339b;

    /* renamed from: c */
    private int f35340c;

    /* renamed from: com.ironsource.jc$a */
    public static final class a implements InterfaceC3523N2 {

        /* renamed from: b */
        final /* synthetic */ InterfaceC3523N2 f35342b;

        public a(InterfaceC3523N2 interfaceC3523N2) {
            this.f35342b = interfaceC3523N2;
        }

        @Override // com.ironsource.InterfaceC3523N2
        /* renamed from: a */
        public void mo18933a(C3469K2 c3469k2) {
            AbstractC10379bz0.m10865q(c3469k2, "result");
            C5074jc.this.f35338a.m18872a(new RunnableC12808qs1(C5074jc.this, this.f35342b, c3469k2, 26));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m22121a(C5074jc c5074jc, InterfaceC3523N2 interfaceC3523N2, C3469K2 c3469k2) {
            c5074jc.m22111a(interfaceC3523N2, c3469k2);
        }

        @Override // com.ironsource.InterfaceC3523N2
        /* renamed from: a */
        public void mo18934a(C5247q2 c5247q2) {
            AbstractC10379bz0.m10865q(c5247q2, "result");
            C5074jc.this.f35338a.m18872a(new RunnableC6909J0(12, this.f35342b, c5247q2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m22120a(InterfaceC3523N2 interfaceC3523N2, C5247q2 c5247q2) {
            interfaceC3523N2.mo18934a(c5247q2);
        }

        @Override // com.ironsource.InterfaceC3523N2
        /* renamed from: a */
        public void mo18932a(int i, String str) {
            AbstractC10379bz0.m10865q(str, "errorReason");
            C5074jc.this.f35338a.m18872a(new RunnableC6677hB(this.f35342b, i, str, 12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m22119a(InterfaceC3523N2 interfaceC3523N2, int i, String str) {
            interfaceC3523N2.mo18932a(i, str);
        }
    }

    public C5074jc(C4908b1 c4908b1, C3505M2 c3505m2) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c3505m2, "auctioneer");
        this.f35338a = c4908b1;
        this.f35339b = c3505m2;
        this.f35340c = 1;
    }

    /* renamed from: b */
    private final Boolean m22116b(C3469K2 c3469k2) {
        String m17555p;
        boolean z;
        C5419x6 m18782s = c3469k2.m18782s();
        if (m18782s == null || (m17555p = m18782s.m17555p()) == null) {
            return null;
        }
        List<C3415H2> m18785v = c3469k2.m18785v();
        if (!(m18785v instanceof Collection) || !m18785v.isEmpty()) {
            Iterator<T> it = m18785v.iterator();
            while (it.hasNext()) {
                if (AbstractC10379bz0.m10859k(((C3415H2) it.next()).m18508c(), m17555p)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }

    /* renamed from: c */
    private final void m22117c(C3469K2 c3469k2) {
        String m18784u = c3469k2.m18784u();
        if (m18784u != null && m18784u.length() != 0) {
            this.f35338a.m24638f().m19313h().m18449a(c3469k2.m18783t(), c3469k2.m18784u());
        }
        this.f35338a.m24638f().m19307b().m22074a(c3469k2.m18779p(), c3469k2.m18776m(), c3469k2.m18777n(), c3469k2.m18781r());
        this.f35338a.m24638f().m19313h().m18452a(c3469k2.m18779p(), this.f35340c, c3469k2.m18776m(), c3469k2.m18777n(), c3469k2.m18781r(), c3469k2.m18785v().size(), m22116b(c3469k2));
    }

    /* renamed from: a */
    public final void m22118a(InterfaceC3523N2 interfaceC3523N2) {
        AbstractC10379bz0.m10865q(interfaceC3523N2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        m22113a(interfaceC3523N2, (String) null, (C5419x6) null);
    }

    /* renamed from: a */
    private final void m22113a(InterfaceC3523N2 interfaceC3523N2, String str, C5419x6 c5419x6) {
        this.f35339b.m19010a(new a(interfaceC3523N2), str, c5419x6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m22111a(InterfaceC3523N2 interfaceC3523N2, C3469K2 c3469k2) {
        String m22110a = m22110a(c3469k2);
        if (m22110a != null) {
            m22112a(interfaceC3523N2, c3469k2, m22110a);
        } else {
            interfaceC3523N2.mo18933a(c3469k2);
        }
    }

    /* renamed from: a */
    private final void m22112a(InterfaceC3523N2 interfaceC3523N2, C3469K2 c3469k2, String str) {
        m22117c(c3469k2);
        this.f35340c++;
        m22113a(interfaceC3523N2, str, c3469k2.m18782s());
    }

    /* renamed from: a */
    private final String m22110a(C3469K2 c3469k2) {
        JSONObject m18778o = c3469k2.m18778o();
        if (m18778o == null || m18778o.isNull(C5142d.f36181C)) {
            return null;
        }
        JSONObject optJSONObject = m18778o.optJSONObject(C5142d.f36181C);
        if (optJSONObject != null && m22115a(optJSONObject, C5142d.f36182D)) {
            if (!optJSONObject.optBoolean(C5142d.f36182D)) {
                return null;
            }
            Object opt = optJSONObject.opt(C5142d.f36183E);
            String str = opt instanceof String ? (String) opt : null;
            if (str != null && str.length() != 0) {
                return str;
            }
            this.f35338a.m24638f().m19313h().m18461a("invalid ctx", c3469k2.m18776m(), c3469k2.m18785v().size());
            return null;
        }
        this.f35338a.m24638f().m19313h().m18461a("invalid next", c3469k2.m18776m(), c3469k2.m18785v().size());
        return null;
    }

    /* renamed from: a */
    private final boolean m22115a(JSONObject jSONObject, String str) {
        return jSONObject.optBoolean(str, true) == jSONObject.optBoolean(str, false);
    }
}

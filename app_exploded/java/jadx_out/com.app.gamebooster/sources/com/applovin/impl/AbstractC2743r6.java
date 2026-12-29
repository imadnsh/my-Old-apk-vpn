package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.C3335Cc;
import java.util.concurrent.TimeUnit;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.r6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2743r6 extends AbstractRunnableC2695n5 implements C2737r0.e {

    /* renamed from: g */
    private final C2797a f25389g;

    /* renamed from: h */
    private final C2737r0.e f25390h;

    /* renamed from: i */
    private C2609i6.b f25391i;

    /* renamed from: j */
    private C2548c5 f25392j;

    /* renamed from: k */
    private C2548c5 f25393k;

    /* renamed from: l */
    private String f25394l;

    /* renamed from: m */
    protected C2737r0.b f25395m;

    public AbstractC2743r6(C2797a c2797a, C2782l c2782l) {
        this(c2797a, c2782l, false);
    }

    /* renamed from: a */
    public abstract void mo11565a(String str, int i, String str2, Object obj);

    /* renamed from: a */
    public abstract void mo11567a(String str, Object obj, int i);

    @Override // java.lang.Runnable
    public void run() {
        C2737r0 m14715x = m13518b().m14715x();
        if (!m13518b().m14622G0() && !m13518b().m14616D0()) {
            C2803p.m15046h("AppLovinSdk", "AppLovin SDK is disabled");
            mo11565a(this.f25389g.m14898f(), -22, null, null);
            return;
        }
        m14003e();
        if (!StringUtils.isValidString(this.f25389g.m14898f()) || this.f25389g.m14898f().length() < 4) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Task has an invalid or null request endpoint.");
            }
            mo11565a(this.f25389g.m14898f(), AppLovinErrorCodes.INVALID_URL, null, null);
        } else {
            if (TextUtils.isEmpty(this.f25389g.m14900h())) {
                this.f25389g.m14895c(this.f25389g.m14892b() != null ? "POST" : C3335Cc.f28222a);
            }
            m14715x.m13916a(this.f25389g, this.f25395m, this.f25390h);
        }
    }

    public AbstractC2743r6(C2797a c2797a, C2782l c2782l, boolean z) {
        super("TaskRepeatRequest", c2782l, z);
        this.f25391i = C2609i6.b.OTHER;
        if (c2797a == null) {
            throw new IllegalArgumentException("No request specified");
        }
        m13515a(c2797a.m14898f());
        this.f25389g = c2797a;
        this.f25395m = new C2737r0.b();
        this.f25390h = new a(c2782l);
    }

    /* renamed from: e */
    private void m14003e() {
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23434B3)).booleanValue() && m13518b().m14715x().m13917a(StringUtils.getHostAndPath(this.f25389g.m14898f()))) {
            if (C2803p.m15039a()) {
                this.f25140c.m15054d(this.f25139b, "Swapping primary endpoint with backup endpoint " + this.f25389g.m14889a());
            }
            String m14898f = this.f25389g.m14898f();
            C2797a c2797a = this.f25389g;
            c2797a.m14893b(c2797a.m14889a());
            this.f25389g.m14891a(m14898f);
        }
    }

    /* renamed from: b */
    public void m14005b(C2548c5 c2548c5) {
        this.f25393k = c2548c5;
    }

    /* renamed from: c */
    public void m14006c(C2548c5 c2548c5) {
        this.f25392j = c2548c5;
    }

    /* renamed from: com.applovin.impl.r6$a */
    public class a implements C2737r0.e {

        /* renamed from: a */
        final /* synthetic */ C2782l f25396a;

        public a(C2782l c2782l) {
            this.f25396a = c2782l;
        }

        @Override // com.applovin.impl.C2737r0.e
        /* renamed from: a */
        public void mo11567a(String str, Object obj, int i) {
            AbstractC2743r6.this.m13518b().m14715x().m13918b(AbstractC2743r6.this.f25394l);
            AbstractC2743r6.this.f25389g.m14890a(0);
            AbstractC2743r6.this.mo11567a(str, obj, i);
        }

        @Override // com.applovin.impl.C2737r0.e
        /* renamed from: a */
        public void mo11565a(String str, int i, String str2, Object obj) {
            long millis;
            boolean z = false;
            boolean z2 = i < 200 || i >= 500;
            boolean z3 = i == 429;
            boolean z4 = i != -1009 || AbstractC2743r6.this.f25389g.m14909q();
            boolean z5 = (i == -900 || i == -1000) ? false : true;
            if (z4 && z5 && (z2 || z3 || AbstractC2743r6.this.f25389g.m14908p())) {
                String m14889a = AbstractC2743r6.this.f25389g.m14889a();
                if (AbstractC2743r6.this.f25389g.m14902j() <= 0) {
                    if (m14889a != null && m14889a.equals(AbstractC2743r6.this.f25389g.m14898f())) {
                        AbstractC2743r6 abstractC2743r6 = AbstractC2743r6.this;
                        abstractC2743r6.m13997a(abstractC2743r6.f25393k);
                    } else {
                        AbstractC2743r6 abstractC2743r62 = AbstractC2743r6.this;
                        abstractC2743r62.m13997a(abstractC2743r62.f25392j);
                    }
                    AbstractC2743r6 abstractC2743r63 = AbstractC2743r6.this;
                    abstractC2743r63.mo11565a(abstractC2743r63.f25389g.m14898f(), i, str2, obj);
                    return;
                }
                C2803p c2803p = AbstractC2743r6.this.f25140c;
                if (C2803p.m15039a()) {
                    AbstractC2743r6 abstractC2743r64 = AbstractC2743r6.this;
                    C2803p c2803p2 = abstractC2743r64.f25140c;
                    String str3 = abstractC2743r64.f25139b;
                    StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Unable to send request due to server failure (code ", "). ");
                    m4814u.append(AbstractC2743r6.this.f25389g.m14902j());
                    m4814u.append(" attempts left, retrying in ");
                    m4814u.append(TimeUnit.MILLISECONDS.toSeconds(AbstractC2743r6.this.f25389g.m14903k()));
                    m4814u.append(" seconds...");
                    c2803p2.m15057k(str3, m4814u.toString());
                }
                int m14902j = AbstractC2743r6.this.f25389g.m14902j() - 1;
                AbstractC2743r6.this.f25389g.m14890a(m14902j);
                if (m14902j == 0) {
                    AbstractC2743r6 abstractC2743r65 = AbstractC2743r6.this;
                    abstractC2743r65.m13997a(abstractC2743r65.f25392j);
                    if (StringUtils.isValidString(m14889a) && m14889a.length() >= 4) {
                        C2803p c2803p3 = AbstractC2743r6.this.f25140c;
                        if (C2803p.m15039a()) {
                            AbstractC2743r6 abstractC2743r66 = AbstractC2743r6.this;
                            abstractC2743r66.f25140c.m15054d(abstractC2743r66.f25139b, "Switching to backup endpoint ".concat(m14889a));
                        }
                        AbstractC2743r6 abstractC2743r67 = AbstractC2743r6.this;
                        abstractC2743r67.f25394l = abstractC2743r67.f25389g.m14898f();
                        AbstractC2743r6.this.f25389g.m14893b(m14889a);
                        z = true;
                    }
                }
                if (((Boolean) this.f25396a.m14652a(C2548c5.f23758o3)).booleanValue() && z) {
                    millis = 0;
                } else {
                    millis = AbstractC2743r6.this.f25389g.m14906n() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, AbstractC2743r6.this.f25389g.m14894c())) : AbstractC2743r6.this.f25389g.m14903k();
                }
                C2609i6 m14706s0 = this.f25396a.m14706s0();
                AbstractC2743r6 abstractC2743r68 = AbstractC2743r6.this;
                m14706s0.m12643a(abstractC2743r68, abstractC2743r68.f25391i, millis);
                return;
            }
            AbstractC2743r6 abstractC2743r69 = AbstractC2743r6.this;
            abstractC2743r69.mo11565a(abstractC2743r69.f25389g.m14898f(), i, str2, obj);
        }
    }

    /* renamed from: a */
    public void m14004a(C2609i6.b bVar) {
        this.f25391i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13997a(C2548c5 c2548c5) {
        if (c2548c5 != null) {
            m13518b().m14702q0().m12107a(c2548c5, c2548c5.m11996a());
        }
    }
}

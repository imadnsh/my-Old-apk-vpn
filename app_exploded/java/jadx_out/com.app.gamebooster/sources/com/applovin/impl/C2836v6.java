package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.ironsource.C3335Cc;

/* renamed from: com.applovin.impl.v6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class C2836v6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final AbstractC2864y7 f26222g;

    /* renamed from: h */
    private final AppLovinAdLoadListener f26223h;

    public C2836v6(AbstractC2864y7 abstractC2864y7, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        super("TaskResolveVastWrapper", c2782l);
        this.f26223h = appLovinAdLoadListener;
        this.f26222g = abstractC2864y7;
    }

    @Override // java.lang.Runnable
    public void run() {
        String m12443a = AbstractC2591g8.m12443a(this.f26222g);
        if (!StringUtils.isValidString(m12443a)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Resolving VAST failed. Could not find resolution URL");
            }
            m15463a(-1);
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Resolving VAST ad with depth " + this.f26222g.m15817d() + " at " + m12443a);
        }
        try {
            this.f25138a.m14706s0().m12641a(new a(C2797a.m14888a(this.f25138a).mo14920b(m12443a).mo14924c(C3335Cc.f28222a).mo14913a(C2818t8.f26009f).mo14911a(((Integer) this.f25138a.m14652a(C2548c5.f23670e5)).intValue()).mo14923c(((Integer) this.f25138a.m14652a(C2548c5.f23679f5)).intValue()).mo14917a(false).mo14918a(), this.f25138a));
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Unable to resolve VAST wrapper", th);
            }
            m15463a(-1);
        }
    }

    /* renamed from: com.applovin.impl.v6$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, C2818t8 c2818t8, int i) {
            this.f25138a.m14706s0().m12641a(AbstractC2696n6.m13522a(c2818t8, C2836v6.this.f26222g, C2836v6.this.f26223h, C2836v6.this.f25138a));
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, C2818t8 c2818t8) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to resolve VAST wrapper. Server returned " + i);
            }
            C2836v6.this.m15463a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15463a(int i) {
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Failed to resolve VAST wrapper due to error code " + i);
        }
        if (i == -1009) {
            AppLovinAdLoadListener appLovinAdLoadListener = this.f26223h;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(i);
                return;
            }
            return;
        }
        AbstractC2591g8.m12447a(this.f26222g, this.f26223h, i == -1001 ? EnumC2873z7.TIMED_OUT : EnumC2873z7.GENERAL_WRAPPER_ERROR, i, this.f25138a);
    }
}

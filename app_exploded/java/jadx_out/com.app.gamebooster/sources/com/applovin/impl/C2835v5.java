package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.network.C2801e;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.v5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2835v5 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final C2801e f26216g;

    /* renamed from: h */
    private final AppLovinPostbackListener f26217h;

    /* renamed from: i */
    private final C2609i6.b f26218i;

    /* renamed from: com.applovin.impl.v5$a */
    public class a implements AppLovinPostbackListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i) {
            C2835v5.this.m15461e();
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            if (C2835v5.this.f26217h != null) {
                C2835v5.this.f26217h.onPostbackSuccess(C2835v5.this.f26216g.m14898f());
            }
        }
    }

    public C2835v5(C2801e c2801e, C2609i6.b bVar, C2782l c2782l, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", c2782l);
        if (c2801e == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.f26216g = c2801e;
        this.f26217h = appLovinPostbackListener;
        this.f26218i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15461e() {
        b bVar = new b(this.f26216g, m13518b());
        bVar.m14004a(this.f26218i);
        m13518b().m14706s0().m12641a(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (StringUtils.isValidString(this.f26216g.m14898f())) {
            if (this.f26216g.m14998u()) {
                m13518b().m14720z0().m13896a(this.f26216g, new a());
                return;
            } else {
                m15461e();
                return;
            }
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15054d(this.f25139b, "Requested URL is not valid; nothing to do...");
        }
        AppLovinPostbackListener appLovinPostbackListener = this.f26217h;
        if (appLovinPostbackListener != null) {
            appLovinPostbackListener.onPostbackFailure(this.f26216g.m14898f(), AppLovinErrorCodes.INVALID_URL);
        }
    }

    /* renamed from: com.applovin.impl.v5$b */
    public class b extends AbstractC2743r6 {

        /* renamed from: n */
        private final String f26220n;

        public b(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
            this.f26220n = C2835v5.this.f26216g.m14898f();
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a */
        public void mo11567a(String str, Object obj, int i) {
            if (obj instanceof String) {
                Iterator it = this.f25138a.m14674c(C2548c5.f23701i0).iterator();
                while (it.hasNext()) {
                    if (this.f26220n.startsWith((String) it.next())) {
                        String str2 = (String) obj;
                        if (TextUtils.isEmpty(str2)) {
                            continue;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(str2);
                                AbstractC2747s0.m14043c(jSONObject, this.f25138a);
                                AbstractC2747s0.m14041b(jSONObject, this.f25138a);
                                AbstractC2747s0.m14032a(jSONObject, this.f25138a);
                                break;
                            } catch (JSONException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (C2835v5.this.f26217h != null) {
                C2835v5.this.f26217h.onPostbackSuccess(this.f26220n);
            }
            if (C2835v5.this.f26216g.m14997t()) {
                this.f25138a.m14709u().m14551a(C2835v5.this.f26216g.m14996s(), this.f26220n, i, obj, null, true);
            }
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a */
        public void mo11565a(String str, int i, String str2, Object obj) {
            if (C2803p.m15039a()) {
                C2803p c2803p = this.f25140c;
                String str3 = this.f25139b;
                StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Failed to dispatch postback. Error code: ", " URL: ");
                m4814u.append(this.f26220n);
                c2803p.m15053b(str3, m4814u.toString());
            }
            if (C2835v5.this.f26217h != null) {
                C2835v5.this.f26217h.onPostbackFailure(this.f26220n, i);
            }
            if (C2835v5.this.f26216g.m14997t()) {
                this.f25138a.m14709u().m14551a(C2835v5.this.f26216g.m14996s(), this.f26220n, i, obj, str2, false);
            }
        }
    }
}

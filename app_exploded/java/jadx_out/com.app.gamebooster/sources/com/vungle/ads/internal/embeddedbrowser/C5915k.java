package com.vungle.ads.internal.embeddedbrowser;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.media3.common.C1848C;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.embeddedbrowser.C5915k;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import java.lang.ref.WeakReference;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5915k extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ String f41757a;

    /* renamed from: b */
    public final /* synthetic */ EnumC5906f0 f41758b;

    /* renamed from: c */
    public final /* synthetic */ C6362u f41759c;

    /* renamed from: d */
    public final /* synthetic */ C5928x f41760d;

    /* renamed from: e */
    public final /* synthetic */ Context f41761e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC13254te0 f41762f;

    /* renamed from: g */
    public final /* synthetic */ Object f41763g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5915k(Context context, C5928x c5928x, EnumC5906f0 enumC5906f0, C6362u c6362u, Object obj, String str, InterfaceC13254te0 interfaceC13254te0) {
        super(0);
        this.f41757a = str;
        this.f41758b = enumC5906f0;
        this.f41759c = c6362u;
        this.f41760d = c5928x;
        this.f41761e = context;
        this.f41762f = interfaceC13254te0;
        this.f41763g = obj;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41165d);
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC13254te0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() {
        int m27761e = C5925u.m27761e(this.f41757a);
        if (m27761e != 0) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("[launch] landing url rejected (");
            m17298a.append(AbstractC5924t.m27754a(m27761e));
            m17298a.append("), original click behavior: ");
            m17298a.append(C5925u.m27760d(this.f41757a));
            AbstractC6363v.m28583a("EmbeddedBrowser", m17298a.toString());
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_LANDING_URL;
            EnumC5906f0 enumC5906f0 = this.f41758b;
            C6362u c6362u = this.f41759c;
            StringBuilder m17298a2 = AbstractC3251l.m17298a("reason=");
            m17298a2.append(AbstractC5924t.m27754a(m27761e));
            AbstractC5908g0.m27727a(reason, enumC5906f0, c6362u, m17298a2.toString());
            AbstractC5908g0.m27724a(this.f41758b, this.f41759c, "invalid_landing_url");
            return Boolean.FALSE;
        }
        C5919o c5919o = C5919o.f41767a;
        if (C5919o.f41773g) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowser", "browser already active, duplicate click consumed");
            return Boolean.TRUE;
        }
        AbstractC5908g0.m27725a(this.f41760d, this.f41758b, this.f41759c);
        String str = this.f41757a;
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C5928x c5928x = this.f41760d;
        C6362u c6362u2 = this.f41759c;
        EnumC5906f0 enumC5906f02 = this.f41758b;
        Context context = this.f41761e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        C5919o.f41769c = new C5911i(str, c5928x, c6362u2, enumC5906f02, activity != null ? activity.getRequestedOrientation() : -1, this.f41762f);
        boolean z3 = true;
        C5919o.f41773g = true;
        Object obj = this.f41763g;
        C5919o.f41771e = obj != null ? new WeakReference(obj) : null;
        Intent intent = new Intent(this.f41761e, (Class<?>) EmbeddedBrowserActivity.class);
        if (!(this.f41761e instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.f41761e, intent);
            boolean z4 = AbstractC6364w.f42790a;
            StringBuilder sb = new StringBuilder("[launch] embedded browser started url=");
            sb.append(C5925u.m27760d(this.f41757a));
            sb.append(" hasIiUrl=");
            sb.append(this.f41760d.f41780b != null);
            AbstractC6363v.m28583a("EmbeddedBrowser", sb.toString());
            final int i = C5919o.f41772f + 1;
            C5919o.f41772f = i;
            C5919o.m27744a().postDelayed(new Runnable() { // from class: eA2
                @Override // java.lang.Runnable
                public final void run() {
                    C5915k.m27742a(i);
                }
            }, C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS);
        } catch (Throwable th) {
            C5919o.f41769c = null;
            C5919o.f41773g = false;
            C5919o.f41771e = null;
            boolean z5 = AbstractC6364w.f42790a;
            StringBuilder m17298a3 = AbstractC3251l.m17298a("embedded browser could not be presented: ");
            m17298a3.append(th.getClass().getSimpleName());
            AbstractC6363v.m28589c("EmbeddedBrowser", m17298a3.toString());
            AbstractC5908g0.m27727a(Sdk.SDKError.Reason.EMBEDDED_BROWSER_PRESENTATION_FAILED, this.f41758b, this.f41759c, "reason=unavailable_context");
            AbstractC5908g0.m27724a(this.f41758b, this.f41759c, "presentation_failed");
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }

    /* renamed from: a */
    public static final void m27742a(int i) {
        if (i != C5919o.f41772f || C5919o.f41769c == null) {
            return;
        }
        C5919o.f41769c = null;
        C5919o.f41771e = null;
        C5919o.f41773g = false;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28589c("EmbeddedBrowser", "embedded browser did not start within 5000ms, state reset");
    }
}

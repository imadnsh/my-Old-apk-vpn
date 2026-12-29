package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6251r0;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.embeddedbrowser.AbstractC5902d0;
import com.vungle.ads.internal.embeddedbrowser.AbstractC5904e0;
import com.vungle.ads.internal.embeddedbrowser.AbstractC5909h;
import com.vungle.ads.internal.embeddedbrowser.C5900c0;
import com.vungle.ads.internal.embeddedbrowser.C5919o;
import com.vungle.ads.internal.embeddedbrowser.EnumC5906f0;
import com.vungle.ads.internal.model.C6050i;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.omsdk.C6187b;
import com.vungle.ads.internal.omsdk.C6188c;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6355n;
import com.vungle.ads.internal.util.C6362u;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;
import p000.DialogInterfaceOnClickListenerC10655di0;
import p000.DialogInterfaceOnDismissListenerC12329nw2;
import p000.OM0;
import p000.Uv2;

/* renamed from: com.vungle.ads.internal.presenter.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6207b0 {

    /* renamed from: a */
    public final Context f42384a;

    /* renamed from: b */
    public final InterfaceC6209c0 f42385b;

    /* renamed from: c */
    public final C6071m0 f42386c;

    /* renamed from: d */
    public final InterfaceC6202f f42387d;

    /* renamed from: e */
    public Long f42388e;

    /* renamed from: f */
    public C6204a f42389f;

    /* renamed from: g */
    public final Lazy f42390g;

    /* renamed from: h */
    public AlertDialog f42391h;

    /* renamed from: i */
    public final Lazy f42392i;

    /* renamed from: j */
    public final LinkedHashMap f42393j;

    /* renamed from: k */
    public final Map f42394k;

    /* renamed from: l */
    public final LinkedHashMap f42395l;

    /* renamed from: m */
    public final Map f42396m;

    /* renamed from: n */
    public C6187b f42397n;

    /* renamed from: o */
    public C5919o f42398o;

    /* renamed from: p */
    public C6251r0 f42399p;

    public C6207b0(Context context, C6252r1 c6252r1, C6071m0 c6071m0, InterfaceC6202f interfaceC6202f) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6252r1, "delegate");
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        AbstractC10379bz0.m10865q(interfaceC6202f, "platform");
        this.f42384a = context;
        this.f42385b = c6252r1;
        this.f42386c = c6071m0;
        this.f42387d = interfaceC6202f;
        this.f42390g = AbstractC13019s81.m34079V(OM0.f10861a, new C6205a0(context));
        this.f42392i = AbstractC13019s81.m34078U(new C6237w(this));
        this.f42393j = new LinkedHashMap();
        Boolean bool = Boolean.TRUE;
        this.f42394k = AbstractC10949fW0.m29437j0(new Pair("video.mute", bool), new Pair("video.unmute", bool));
        this.f42395l = new LinkedHashMap();
        this.f42396m = AbstractC10949fW0.m29437j0(new Pair(8, bool), new Pair(9, bool), new Pair(10, bool));
        this.f42398o = C5919o.f41767a;
        this.f42399p = new C6251r0(context, c6071m0);
    }

    /* renamed from: a */
    public final C6362u m28231a() {
        return (C6362u) this.f42392i.getValue();
    }

    /* renamed from: b */
    public final C6173r m28237b() {
        return (C6173r) this.f42390g.getValue();
    }

    /* renamed from: c */
    public final void m28238c() {
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m27601m()) {
            PrivacyManager.INSTANCE.getClass();
            if ("unknown".equals(PrivacyManager.m28285b())) {
                m28239d();
            }
        }
        C6204a c6204a = this.f42389f;
        if (c6204a != null) {
            c6204a.m28227a("start", null, ((C6252r1) this.f42385b).m28313p());
        }
        this.f42388e = Long.valueOf(System.currentTimeMillis());
    }

    /* renamed from: d */
    public final void m28239d() {
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.m28283a("opted_out_by_timeout", "vungle_modal", null);
        if (!(this.f42384a instanceof Activity)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("NativeAdPresenter", "We can not show GDPR dialog with application context.");
            return;
        }
        DialogInterfaceOnClickListenerC10655di0 dialogInterfaceOnClickListenerC10655di0 = new DialogInterfaceOnClickListenerC10655di0(this, 1);
        ConfigManager.INSTANCE.getClass();
        String m27600l = ConfigManager.m27600l();
        String m27599k = ConfigManager.m27599k();
        String m27597i = ConfigManager.m27597i();
        String m27598j = ConfigManager.m27598j();
        Context context = this.f42384a;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context, ((Activity) context).getApplicationInfo().theme));
        if (m27600l != null && m27600l.length() != 0) {
            builder.setTitle(m27600l);
        }
        if (m27599k != null && m27599k.length() != 0) {
            builder.setMessage(m27599k);
        }
        builder.setPositiveButton(m27597i, dialogInterfaceOnClickListenerC10655di0);
        builder.setNegativeButton(m27598j, dialogInterfaceOnClickListenerC10655di0);
        builder.setCancelable(false);
        AlertDialog create = builder.create();
        create.setOnDismissListener(new DialogInterfaceOnDismissListenerC12329nw2(this, 1));
        this.f42391h = create;
        create.show();
    }

    /* renamed from: a */
    public static final boolean m28230a(C6207b0 c6207b0) {
        C6050i m27958k = c6207b0.f42386c.m27958k();
        return (m27958k != null ? m27958k.f42011D : null) != null;
    }

    /* renamed from: a */
    public final void m28235a(C6204a c6204a) {
        this.f42389f = c6204a;
    }

    /* renamed from: a */
    public final void m28236a(String str, String str2, String str3) {
        List m27948b;
        C6204a c6204a;
        AbstractC10379bz0.m10865q(str, "action");
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("processCommand: action=", str, " event=", str2, " value=");
        m34593k.append(str3);
        AbstractC6363v.m28583a("NativeAdPresenter", m34593k.toString());
        int hashCode = str.hashCode();
        if (hashCode != -511324706) {
            if (hashCode != 3566511) {
                if (hashCode == 1427818632 && str.equals("download")) {
                    m28236a("tpat", "clickUrl", (String) null);
                    m28236a("tpat", "cta_url", str3);
                    C6050i m27950c = this.f42386c.m27950c();
                    String m27902a = m27950c != null ? m27950c.m27902a() : null;
                    C6240z c6240z = new C6240z(this, m27902a);
                    C6050i m27950c2 = this.f42386c.m27950c();
                    AbstractC5902d0 m27710a = AbstractC5904e0.m27710a(m27950c2 != null ? m27950c2.m27903b() : null, 0);
                    if (!AbstractC10379bz0.m10859k(m27710a, C5900c0.f41722a)) {
                        AbstractC5909h.m27729a(this.f42384a, str3, m27902a, m27710a, EnumC5906f0.NATIVE, m28231a(), c6240z, this.f42398o, this, new C6238x(this), new C6239y(this));
                        return;
                    }
                    boolean m28538a = C6355n.m28538a(m27902a, str3, this.f42384a, m28231a(), c6240z, false, 32);
                    C6204a c6204a2 = this.f42389f;
                    if (c6204a2 != null) {
                        c6204a2.m28227a("open", "adClick", ((C6252r1) this.f42385b).m28313p());
                    }
                    if (!m28538a || (c6204a = this.f42389f) == null) {
                        return;
                    }
                    c6204a.m28227a("open", "adLeftApplication", ((C6252r1) this.f42385b).m28313p());
                    return;
                }
            } else if (str.equals("tpat")) {
                if (str2 != null && str2.length() != 0) {
                    Object obj = this.f42394k.get(str2);
                    Boolean bool = Boolean.TRUE;
                    if (!AbstractC10379bz0.m10859k(obj, bool) && AbstractC10379bz0.m10859k(this.f42393j.get(str2), bool)) {
                        AbstractC6363v.m28583a("NativeAdPresenter", "Ignore this already fired TPAT: " + str2);
                        return;
                    }
                    this.f42393j.put(str2, bool);
                    int hashCode2 = str2.hashCode();
                    if (hashCode2 == -2125915830) {
                        if (str2.equals("checkpoint.0")) {
                            m27948b = this.f42386c.m27948b(str2, ((C6199c) this.f42387d).m28203e(), String.valueOf(((C6199c) this.f42387d).m28209k()));
                        }
                        m27948b = C6071m0.m27933a(this.f42386c, str2, (String) null, 6);
                    } else if (hashCode2 == -747709511) {
                        if (str2.equals("video.length")) {
                            m27948b = C6071m0.m27933a(this.f42386c, str2, str3, 4);
                        }
                        m27948b = C6071m0.m27933a(this.f42386c, str2, (String) null, 6);
                    } else {
                        if (hashCode2 == 1082060480 && str2.equals("cta_url")) {
                            m27948b = str3 != null ? Uv2.m7483R(str3) : null;
                        }
                        m27948b = C6071m0.m27933a(this.f42386c, str2, (String) null, 6);
                    }
                    if (m27948b != null && !m27948b.isEmpty()) {
                        Iterator it = m27948b.iterator();
                        while (it.hasNext()) {
                            m28237b().m28159a(new C6171p((String) it.next()).m28143b(str2).m28138a(m28231a()).m28142a(), false);
                        }
                    } else {
                        new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, AbstractC9327Mm1.m4812s("Empty urls for tpat: ", str2, " value=", str3)).setLogEntry$vungle_ads_release(m28231a()).logErrorNoReturnValue$vungle_ads_release();
                    }
                    if (str2.equals("checkpoint.0")) {
                        AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), m28231a(), 4);
                        C6204a c6204a3 = this.f42389f;
                        if (c6204a3 != null) {
                            c6204a3.m28227a("adViewed", null, ((C6252r1) this.f42385b).m28313p());
                        }
                    }
                    if (str2.equals("clickUrl")) {
                        AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT), m28231a(), 4);
                        return;
                    }
                    return;
                }
                new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(m28231a()).logErrorNoReturnValue$vungle_ads_release();
                return;
            }
        } else if (str.equals("openPrivacy")) {
            AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, new C6003m2(Sdk.SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), m28231a(), 4);
            if (str3 != null) {
                if (!AbstractC6357p.m28547a(str3)) {
                    new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(m28231a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                if (C6355n.m28538a(null, str3, this.f42384a, m28231a(), null, false, 48)) {
                    C6204a c6204a4 = this.f42389f;
                    if (c6204a4 != null) {
                        c6204a4.m28227a("open", "adLeftApplication", ((C6252r1) this.f42385b).m28313p());
                        return;
                    }
                    return;
                }
                new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(m28231a()).logErrorNoReturnValue$vungle_ads_release();
                return;
            }
            return;
        }
        AbstractC6363v.m28589c("NativeAdPresenter", "Unknown native ad action: ".concat(str));
    }

    /* renamed from: a */
    public final void m28233a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("NativeAdPresenter", "user interaction on Native ad");
            this.f42399p.m28291a(motionEvent);
        }
    }

    /* renamed from: a */
    public static final void m28229a(C6207b0 c6207b0, DialogInterface dialogInterface, int i) {
        String value;
        AbstractC10379bz0.m10865q(c6207b0, "this$0");
        if (i == -2) {
            value = PrivacyConsent.OPT_OUT.getValue();
        } else if (i != -1) {
            value = "opted_out_by_timeout";
        } else {
            value = PrivacyConsent.OPT_IN.getValue();
        }
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.m28283a(value, "vungle_modal", null);
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m27601m() && "unknown".equals(PrivacyManager.m28285b())) {
            c6207b0.m28239d();
        }
    }

    /* renamed from: a */
    public static final void m28228a(C6207b0 c6207b0, DialogInterface dialogInterface) {
        AbstractC10379bz0.m10865q(c6207b0, "this$0");
        c6207b0.f42391h = null;
    }

    /* renamed from: a */
    public final void m28234a(View view, String str) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(str, "omSdkData");
        boolean m27973z = this.f42386c.m27973z();
        if (str.length() <= 0 || !m27973z) {
            return;
        }
        String m28176a = ((C6188c) AbstractC13019s81.m34079V(OM0.f10861a, new C6236v(this.f42384a)).getValue()).m28176a();
        if (m28176a != null) {
            C6187b c6187b = new C6187b(str, m28176a, ((C6252r1) this.f42385b).m28316s());
            c6187b.m28169a(view);
            this.f42397n = c6187b;
        }
    }

    /* renamed from: a */
    public final void m28232a(int i, Map map) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAdPresenter", "onOMEvent: event=" + i + " value=" + map);
        Object obj = this.f42396m.get(Integer.valueOf(i));
        Boolean bool = Boolean.TRUE;
        if (!AbstractC10379bz0.m10859k(obj, bool) && AbstractC10379bz0.m10859k(this.f42395l.get(Integer.valueOf(i)), bool)) {
            AbstractC6363v.m28583a("NativeAdPresenter", "Ignore this already fired om event: " + i);
        }
        this.f42395l.put(Integer.valueOf(i), bool);
        switch (i) {
            case 1:
                C6187b c6187b = this.f42397n;
                if (c6187b != null) {
                    c6187b.m28173d();
                    break;
                }
                break;
            case 2:
                C6187b c6187b2 = this.f42397n;
                if (c6187b2 != null) {
                    c6187b2.m28172c();
                    break;
                }
                break;
            case 3:
                C6187b c6187b3 = this.f42397n;
                if (c6187b3 != null) {
                    c6187b3.m28171b();
                    break;
                }
                break;
            case 4:
                Object obj2 = map != null ? map.get("OM_KEY_DURATION") : null;
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                float floatValue = number != null ? number.floatValue() : 0.0f;
                Object obj3 = map != null ? map.get("OM_KEY_VOLUME") : null;
                Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                if (number2 != null) {
                    f = number2.floatValue();
                }
                C6187b c6187b4 = this.f42397n;
                if (c6187b4 != null) {
                    c6187b4.m28167a(floatValue, f);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
                C6187b c6187b5 = this.f42397n;
                if (c6187b5 != null) {
                    c6187b5.m28168a(i);
                    break;
                }
                break;
            case 8:
                C6187b c6187b6 = this.f42397n;
                if (c6187b6 != null) {
                    c6187b6.m28174e();
                    break;
                }
                break;
            case 9:
                C6187b c6187b7 = this.f42397n;
                if (c6187b7 != null) {
                    c6187b7.m28170a(true);
                    break;
                }
                break;
            case 10:
                C6187b c6187b8 = this.f42397n;
                if (c6187b8 != null) {
                    c6187b8.m28170a(false);
                    break;
                }
                break;
            case 11:
                C6187b c6187b9 = this.f42397n;
                if (c6187b9 != null) {
                    c6187b9.m28166a();
                    break;
                }
                break;
        }
    }
}

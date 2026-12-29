package com.unity3d.ads.core.data.manager;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import android.webkit.WebView;
import com.iab.omid.library.unity3d.Omid;
import com.ironsource.C3447Ig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0138C5;
import p000.AbstractC0535I5;
import p000.AbstractC10379bz0;
import p000.AbstractC11819kp2;
import p000.By2;
import p000.C0269E5;
import p000.C0333F5;
import p000.C10341bm1;
import p000.C11034fz2;
import p000.C11680jx2;
import p000.C11707k62;
import p000.C13252td1;
import p000.C14130yy2;
import p000.C6408d5;
import p000.C8389wm;
import p000.CU1;
import p000.Cw2;
import p000.EnumC0398G5;
import p000.EnumC8226uH;
import p000.EnumC8690As0;
import p000.EnumC9105Ij1;
import p000.Ts2;
import p000.Ww2;
import p000.Wx2;

@Metadata(m32049d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J7\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, m32050d2 = {"Lcom/unity3d/ads/core/data/manager/AndroidOmidManager;", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "<init>", "()V", "Landroid/content/Context;", "context", "LTi2;", "activate", "(Landroid/content/Context;)V", "Lbm1;", "partner", "Landroid/webkit/WebView;", "adView", "", "contentUrl", "customReferenceData", "LF5;", "createHtmlAdSessionContext", "(Lbm1;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)LF5;", "createJavaScriptAdSessionContext", "LuH;", "creativeType", "LAs0;", "impressionType", "LIj1;", "owner", "mediaEventsOwner", "", "isolateVerificationScripts", "LE5;", "createAdSessionConfiguration", "(LuH;LAs0;LIj1;LIj1;Z)LE5;", "adSessionConfiguration", "LC5;", "createAdSession", "(LE5;LF5;)LC5;", "adSession", "Ld5;", "createAdEvents", "(LC5;)Ld5;", "isActive", "()Z", C3447Ig.f28626b, "()Ljava/lang/String;", "version", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidOmidManager implements OmidManager {
    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public void activate(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Context applicationContext = context.getApplicationContext();
        Ts2.m7151a(applicationContext, "Application Context cannot be null");
        CU1 cu1 = Omid.f27765a;
        if (cu1.f1940a) {
            return;
        }
        cu1.f1940a = true;
        C8389wm m35504b = C8389wm.m35504b();
        Object obj = m35504b.f59950c;
        m35504b.f59951d = new By2(new Handler(), applicationContext, new C13252td1(11), m35504b);
        boolean z = applicationContext instanceof Application;
        if (z) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(C11680jx2.f50500e);
        }
        AbstractC11819kp2.f51176d = (UiModeManager) applicationContext.getSystemService("uimode");
        WindowManager windowManager = Wx2.f17327a;
        Wx2.f17329c = applicationContext.getResources().getDisplayMetrics().density;
        Wx2.f17327a = (WindowManager) applicationContext.getSystemService("window");
        applicationContext.registerReceiver(new C11707k62(5), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        C11034fz2.f45324b.f45325a = applicationContext.getApplicationContext();
        Cw2 cw2 = Cw2.f2313f;
        C14130yy2 c14130yy2 = cw2.f2317d;
        if (cw2.f2316c) {
            return;
        }
        c14130yy2.getClass();
        if (z) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(c14130yy2);
        }
        c14130yy2.f61531d = cw2;
        c14130yy2.f61529b = true;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        c14130yy2.f61530c = runningAppProcessInfo.importance == 100;
        cw2.f2318e = c14130yy2.f61530c;
        cw2.f2316c = true;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public C6408d5 createAdEvents(AbstractC0138C5 adSession) {
        AbstractC10379bz0.m10865q(adSession, "adSession");
        Ww2 ww2 = (Ww2) adSession;
        AbstractC0535I5 abstractC0535I5 = ww2.f17308e;
        if (((C6408d5) abstractC0535I5.f6185f) != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        if (ww2.f17310g) {
            throw new IllegalStateException("AdSession is finished");
        }
        C6408d5 c6408d5 = new C6408d5(ww2);
        abstractC0535I5.f6185f = c6408d5;
        return c6408d5;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public AbstractC0138C5 createAdSession(C0269E5 adSessionConfiguration, C0333F5 context) {
        AbstractC10379bz0.m10865q(adSessionConfiguration, "adSessionConfiguration");
        AbstractC10379bz0.m10865q(context, "context");
        if (Omid.f27765a.f1940a) {
            return new Ww2(adSessionConfiguration, context);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public C0269E5 createAdSessionConfiguration(EnumC8226uH creativeType, EnumC8690As0 impressionType, EnumC9105Ij1 owner, EnumC9105Ij1 mediaEventsOwner, boolean isolateVerificationScripts) {
        AbstractC10379bz0.m10865q(creativeType, "creativeType");
        AbstractC10379bz0.m10865q(impressionType, "impressionType");
        AbstractC10379bz0.m10865q(owner, "owner");
        AbstractC10379bz0.m10865q(mediaEventsOwner, "mediaEventsOwner");
        if (owner == EnumC9105Ij1.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        EnumC8226uH enumC8226uH = EnumC8226uH.DEFINED_BY_JAVASCRIPT;
        EnumC9105Ij1 enumC9105Ij1 = EnumC9105Ij1.NATIVE;
        if (creativeType == enumC8226uH && owner == enumC9105Ij1) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (impressionType == EnumC8690As0.DEFINED_BY_JAVASCRIPT && owner == enumC9105Ij1) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new C0269E5(creativeType, impressionType, owner, mediaEventsOwner, isolateVerificationScripts);
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public C0333F5 createHtmlAdSessionContext(C10341bm1 partner, WebView adView, String contentUrl, String customReferenceData) {
        Ts2.m7151a(partner, "Partner is null");
        Ts2.m7151a(adView, "WebView is null");
        if (customReferenceData == null || customReferenceData.length() <= 256) {
            return new C0333F5(partner, adView, contentUrl, customReferenceData, EnumC0398G5.HTML);
        }
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public C0333F5 createJavaScriptAdSessionContext(C10341bm1 partner, WebView adView, String contentUrl, String customReferenceData) {
        Ts2.m7151a(partner, "Partner is null");
        Ts2.m7151a(adView, "WebView is null");
        if (customReferenceData == null || customReferenceData.length() <= 256) {
            return new C0333F5(partner, adView, contentUrl, customReferenceData, EnumC0398G5.JAVASCRIPT);
        }
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public String getVersion() {
        return "1.4.9-Unity3d";
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public boolean isActive() {
        return Omid.f27765a.f1940a;
    }
}

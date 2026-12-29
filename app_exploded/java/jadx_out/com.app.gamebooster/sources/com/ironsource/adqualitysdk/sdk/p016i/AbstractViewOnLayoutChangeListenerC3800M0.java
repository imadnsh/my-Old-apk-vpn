package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.M0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractViewOnLayoutChangeListenerC3800M0 extends AbstractC4690 implements View.OnLayoutChangeListener {

    /* renamed from: ﮉ */
    public static final String f30628 = StringFog.decrypt("fDctuE0tTPBPGi6AQCReww==\n", "K1JP7iRIO7E=\n");

    /* renamed from: ﮐ */
    public C3817V0 f30630;

    /* renamed from: ﱡ */
    public C3823Y0 f30632;

    /* renamed from: ﺙ */
    public boolean f30633;

    /* renamed from: ﻏ */
    public boolean f30634;

    /* renamed from: ﻐ */
    public String f30635;

    /* renamed from: ﻛ */
    public List f30636;

    /* renamed from: ﱟ */
    public final WeakHashMap f30631 = new WeakHashMap();

    /* renamed from: ﮌ */
    public final ArrayList f30629 = new ArrayList();

    /* renamed from: ﾒ */
    public static JSONObject m20474(AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M0, String str) {
        abstractViewOnLayoutChangeListenerC3800M0.getClass();
        try {
            String decode = URLDecoder.decode(str, StringFog.decrypt("PwTACvM=\n", "alCGJ8scv+U=\n"));
            if (!TextUtils.isEmpty(decode)) {
                return IronSourceNetworkBridge.jsonObjectInit(decode);
            }
        } catch (Exception e) {
            String str2 = f30628;
            AbstractC4050.m20627(str2, str2, StringFog.decrypt("rWlSXUhsmV2cb0lcXWyaWZx6\n", "6BsgMjpM/jg=\n"), e, null, false);
        }
        return IronSourceNetworkBridge.jsonObjectInit();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            if (view instanceof WebView) {
                WebView webView = (WebView) view;
                if (this.f30631.containsKey(webView)) {
                    m20476(webView);
                }
            }
        } catch (Throwable th) {
            AbstractC4831.m21035(f30628, StringFog.decrypt("2A+CjRTGmKi9Ep6uB5+es+k+mIMIgZQ=\n", "nX3w4mbm8cY=\n"), th, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4690, com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4237
    /* renamed from: ﻛ */
    public final void mo20475(JSONObject jSONObject, View view, Object obj) {
        jSONObject.remove(AbstractC4760.f34159);
        super.mo20475(jSONObject, (WebView) view, obj);
    }

    /* renamed from: ﾇ */
    public abstract Object mo20478(WebView webView);

    /* renamed from: ｋ */
    public final void m20476(WebView webView) {
        C3823Y0 c3823y0 = (C3823Y0) this.f30631.get(webView);
        if (this.f30634 && c3823y0.f30747.f30647) {
            if (!(AbstractC3852i1.m20514(webView) instanceof C3806P0)) {
                c3823y0.m20491();
            }
            C3817V0 c3817v0 = this.f30630;
            c3817v0.getClass();
            try {
                AbstractC3865n.m20533(new C3815U0(c3817v0, webView));
            } catch (Exception e) {
                AbstractC4050.m20618(C3817V0.f30664, StringFog.decrypt("RS4nOiVfpaRqOTYhPhGr6movdSE4X7uvYgo8MCBF7A==\n", "AFxVVVd/zMo=\n") + e.getLocalizedMessage());
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m20480(WebView webView) {
        if (webView == null || this.f30631.containsKey(webView)) {
            return;
        }
        String decrypt = StringFog.decrypt("/nEZbjY3HEKw\n", "nxV6AlRcJm0=\n");
        WeakHashMap weakHashMap = C3823Y0.f30745;
        C3823Y0 c3823y0 = (C3823Y0) weakHashMap.get(webView);
        if (c3823y0 == null) {
            c3823y0 = new C3823Y0(webView, decrypt);
            weakHashMap.put(webView, c3823y0);
        }
        if (this.f30632 == null) {
            this.f30632 = c3823y0;
        }
        this.f30631.put(webView, c3823y0);
        C3798L0 c3798l0 = new C3798L0(this);
        this.f30629.add(c3798l0);
        c3823y0.f30746.add(c3798l0);
        m20476(webView);
        webView.addOnLayoutChangeListener(this);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4690
    /* renamed from: ﾒ */
    public final String mo20479(Object obj) {
        return this.f30635;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4690, com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4237
    /* renamed from: ﾒ, reason: merged with bridge method [inline-methods] */
    public final void mo20477(JSONObject jSONObject, WebView webView, Object obj) {
        if (webView != null) {
            try {
                jSONObject.put(AbstractC4760.f34116, webView.getWindowToken() != null);
            } catch (JSONException unused) {
            }
        }
        super.mo20477(jSONObject, webView, obj);
    }
}

package com.applovin.impl.adview;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.unity3d.ads.adplayer.AndroidWebViewClient;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AppLovinWebViewBase extends WebView {
    public AppLovinWebViewBase(Context context) {
        super(context);
    }

    public void applySettings(AbstractC2770b abstractC2770b) {
        Boolean m11792m;
        AppLovinNetworkBridge.webviewLoadUrl(this, AndroidWebViewClient.BLANK_PAGE);
        int m14387o0 = abstractC2770b.m14387o0();
        if (m14387o0 >= 0) {
            setLayerType(m14387o0, null);
        }
        getSettings().setMediaPlaybackRequiresUserGesture(abstractC2770b.m14307E());
        if (abstractC2770b.m14308E0()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        C2523l m14389p0 = abstractC2770b.m14389p0();
        if (m14389p0 != null) {
            WebSettings settings = getSettings();
            WebSettings.PluginState m11781b = m14389p0.m11781b();
            if (m11781b != null) {
                settings.setPluginState(m11781b);
            }
            Boolean m11784e = m14389p0.m11784e();
            if (m11784e != null) {
                settings.setAllowFileAccess(m11784e.booleanValue());
            }
            Boolean m11788i = m14389p0.m11788i();
            if (m11788i != null) {
                settings.setLoadWithOverviewMode(m11788i.booleanValue());
            }
            Boolean m11796q = m14389p0.m11796q();
            if (m11796q != null) {
                settings.setUseWideViewPort(m11796q.booleanValue());
            }
            Boolean m11783d = m14389p0.m11783d();
            if (m11783d != null) {
                settings.setAllowContentAccess(m11783d.booleanValue());
            }
            Boolean m11795p = m14389p0.m11795p();
            if (m11795p != null) {
                settings.setBuiltInZoomControls(m11795p.booleanValue());
            }
            Boolean m11787h = m14389p0.m11787h();
            if (m11787h != null) {
                settings.setDisplayZoomControls(m11787h.booleanValue());
            }
            Boolean m11791l = m14389p0.m11791l();
            if (m11791l != null) {
                settings.setSaveFormData(m11791l.booleanValue());
            }
            Boolean m11782c = m14389p0.m11782c();
            if (m11782c != null) {
                settings.setGeolocationEnabled(m11782c.booleanValue());
            }
            Boolean m11789j = m14389p0.m11789j();
            if (m11789j != null) {
                settings.setNeedInitialFocus(m11789j.booleanValue());
            }
            Boolean m11785f = m14389p0.m11785f();
            if (m11785f != null) {
                settings.setAllowFileAccessFromFileURLs(m11785f.booleanValue());
            }
            Boolean m11786g = m14389p0.m11786g();
            if (m11786g != null) {
                settings.setAllowUniversalAccessFromFileURLs(m11786g.booleanValue());
            }
            Boolean m11794o = m14389p0.m11794o();
            if (m11794o != null) {
                settings.setLoadsImagesAutomatically(m11794o.booleanValue());
            }
            Boolean m11793n = m14389p0.m11793n();
            if (m11793n != null) {
                settings.setBlockNetworkImage(m11793n.booleanValue());
            }
            Integer m11780a = m14389p0.m11780a();
            if (m11780a != null) {
                settings.setMixedContentMode(m11780a.intValue());
            }
            Boolean m11790k = m14389p0.m11790k();
            if (m11790k != null) {
                settings.setOffscreenPreRaster(m11790k.booleanValue());
            }
            if (!AbstractC2710p0.m13665g() || (m11792m = m14389p0.m11792m()) == null) {
                return;
            }
            settings.setAlgorithmicDarkeningAllowed(m11792m.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}

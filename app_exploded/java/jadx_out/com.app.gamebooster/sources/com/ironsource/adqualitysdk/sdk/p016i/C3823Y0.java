package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3823Y0 implements InterfaceC3979 {

    /* renamed from: ﻛ */
    public static final WeakHashMap f30745;

    /* renamed from: ｋ */
    public final HashSet f30746 = new HashSet();

    /* renamed from: ﾇ */
    public final C3809R0 f30747;

    /* renamed from: ﾒ */
    public final String f30748;

    static {
        StringFog.decrypt("kyktbMR1/3StPztfw3X6\n", "xExPOq0QiDg=\n");
        f30745 = new WeakHashMap();
    }

    public C3823Y0(WebView webView, String str) {
        this.f30748 = str;
        C3809R0 c3809r0 = new C3809R0(webView);
        this.f30747 = c3809r0;
        m20491();
        new C3821X0(this);
        WebView webView2 = (WebView) c3809r0.f30649.get();
        if (webView2 != null) {
            try {
                AbstractC3852i1.m20515(webView2);
            } catch (Exception e) {
                AbstractC4831.m21035(C3809R0.f30646, StringFog.decrypt("9PN4lGsJiBHF9WOVfgm4EdPCYol2RIo33ehvlW0=\n", "sYEK+xkp73Q=\n"), (Throwable) e, false);
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m20491() {
        C3809R0 c3809r0 = this.f30747;
        C3819W0 c3819w0 = new C3819W0(this);
        WebView webView = (WebView) c3809r0.f30649.get();
        if (webView != null) {
            try {
                C3806P0 c3806p0 = new C3806P0(AbstractC3852i1.m20514(webView), c3819w0);
                c3809r0.f30648 = new WeakReference(c3806p0);
                webView.setWebViewClient(c3806p0);
                c3809r0.f30647 = true;
                return;
            } catch (Exception e) {
                AbstractC4831.m21035(C3809R0.f30646, StringFog.decrypt("SlYb34ONCJt7UADelo04m21yANWG7gOXakod\n", "DyRpsPGtb/4=\n"), (Throwable) e, false);
            }
        }
        c3809r0.f30647 = false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20470(WebView webView) {
        Iterator it = new HashSet(this.f30746).iterator();
        while (it.hasNext()) {
            InterfaceC3979 interfaceC3979 = (InterfaceC3979) it.next();
            if (interfaceC3979 != null) {
                interfaceC3979.mo20470(webView);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20472(WebView webView, String str, String str2) {
        Iterator it = new HashSet(this.f30746).iterator();
        while (it.hasNext()) {
            InterfaceC3979 interfaceC3979 = (InterfaceC3979) it.next();
            if (interfaceC3979 != null) {
                interfaceC3979.mo20472(webView, str, str2);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20473(WebView webView, String str, boolean z) {
        Iterator it = new HashSet(this.f30746).iterator();
        while (it.hasNext()) {
            InterfaceC3979 interfaceC3979 = (InterfaceC3979) it.next();
            if (interfaceC3979 != null) {
                interfaceC3979.mo20473(webView, str, z);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20471(WebView webView, String str) {
        Iterator it = new HashSet(this.f30746).iterator();
        while (it.hasNext()) {
            InterfaceC3979 interfaceC3979 = (InterfaceC3979) it.next();
            if (interfaceC3979 != null) {
                interfaceC3979.mo20471(webView, str);
            }
        }
    }
}

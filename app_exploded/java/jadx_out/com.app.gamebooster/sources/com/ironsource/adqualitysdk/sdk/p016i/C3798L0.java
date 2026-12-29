package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.L0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3798L0 implements InterfaceC3979 {

    /* renamed from: ﾒ */
    public final /* synthetic */ AbstractViewOnLayoutChangeListenerC3800M0 f30626;

    public C3798L0(AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M0) {
        this.f30626 = abstractViewOnLayoutChangeListenerC3800M0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20472(WebView webView, String str, String str2) {
        WeakReference weakReference;
        String substring = str2.substring(0, str2.indexOf(63));
        String substring2 = str2.substring(str2.indexOf(63) + 1);
        if (substring.equals(StringFog.decrypt("RwtzuHnc\n", "NH8R2xi532M=\n"))) {
            this.f30626.m20476(webView);
            return;
        }
        if (substring.equals(StringFog.decrypt("IS/phOLa\n", "UluL54O42Rg=\n"))) {
            JSONObject m20474 = AbstractViewOnLayoutChangeListenerC3800M0.m20474(this.f30626, substring2);
            AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M0 = this.f30626;
            abstractViewOnLayoutChangeListenerC3800M0.mo20477(m20474, webView, abstractViewOnLayoutChangeListenerC3800M0.mo20478(webView));
            return;
        }
        if (substring.equals(StringFog.decrypt("STiXuM4m\n", "Okz1269HHJk=\n"))) {
            JSONObject m204742 = AbstractViewOnLayoutChangeListenerC3800M0.m20474(this.f30626, substring2);
            AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M02 = this.f30626;
            C3823Y0 c3823y0 = abstractViewOnLayoutChangeListenerC3800M02.f30632;
            abstractViewOnLayoutChangeListenerC3800M02.mo20504(m204742, webView, (c3823y0 == null || (weakReference = c3823y0.f30747.f30648) == null) ? null : (InterfaceC3808Q0) weakReference.get(), this.f30626.mo20478(webView));
            return;
        }
        if (substring.equals(StringFog.decrypt("3dsZNx6m\n", "rq97VH/FCJg=\n"))) {
            JSONObject m204743 = AbstractViewOnLayoutChangeListenerC3800M0.m20474(this.f30626, substring2);
            m204743.remove(AbstractC4760.f34159);
            AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M03 = this.f30626;
            abstractViewOnLayoutChangeListenerC3800M03.mo20499(m204743, webView, abstractViewOnLayoutChangeListenerC3800M03.mo20478(webView));
            return;
        }
        if (substring.equals(StringFog.decrypt("pssX8GWG\n", "1b91kwTiBZM=\n"))) {
            JSONObject m204744 = AbstractViewOnLayoutChangeListenerC3800M0.m20474(this.f30626, substring2);
            try {
                AbstractC4831.m21033(m204744.optString(StringFog.decrypt("EbgK\n", "ZdltXBH4RvY=\n")), m204744.optString(StringFog.decrypt("VmZ9wkM=\n", "MxQQsSS1DOg=\n")), m204744.optString(StringFog.decrypt("TKUmZ7c1\n", "KddFCNNQMx8=\n")), m204744.optString(StringFog.decrypt("TELoLP8=\n", "KTCbWJRJfkA=\n")));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20473(WebView webView, String str, boolean z) {
        AbstractC3865n.m20536(new C3792I0(this, webView, str, z));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20470(WebView webView) {
        this.f30626.m20476(webView);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3979
    /* renamed from: ﾒ */
    public final void mo20471(WebView webView, String str) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.put(AbstractC4760.f34155, str);
            jsonObjectInit.put(AbstractC4760.f34154, AbstractC4760.f34153);
            JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit2.put(AbstractC4760.f34156, jsonObjectInit);
            AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M0 = this.f30626;
            abstractViewOnLayoutChangeListenerC3800M0.mo20508(jsonObjectInit2, webView, this, abstractViewOnLayoutChangeListenerC3800M0.mo20478(webView));
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("i/9ari6Rllq40lmWI5iEaQ==\n", "3Jo4+Ef04Rs=\n"), StringFog.decrypt("Entd1/clzz0yaFvR62KMODRqD93zYMI7d2Nc1+s=\n", "VwkvuIUFrE8=\n"), (Throwable) e, false);
        }
    }
}

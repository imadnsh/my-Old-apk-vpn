package com.ironsource;

import android.webkit.JavascriptInterface;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* renamed from: com.ironsource.y8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5439y8 {

    /* renamed from: a */
    private C3313B8 f38285a;

    public C5439y8(C3313B8 c3313b8) {
        this.f38285a = c3313b8;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/y8;->receiveMessageFromExternal(Ljava/lang/String;)V");
        CreativeInfoManager.onReceiveMessageFromExternal(C5666h.f41167f, this, str);
        m24803x3ec971fa(str);
    }

    @JavascriptInterface
    /* renamed from: safedk_y8_receiveMessageFromExternal_ff92036d013bed401082efb9c3ce54e7 */
    public void m24803x3ec971fa(String p0) {
        this.f38285a.handleMessageFromAd(p0);
    }
}

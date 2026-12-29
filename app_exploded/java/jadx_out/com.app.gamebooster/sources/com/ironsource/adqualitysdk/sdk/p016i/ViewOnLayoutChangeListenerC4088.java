package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Т */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnLayoutChangeListenerC4088 implements View.OnLayoutChangeListener {

    /* renamed from: ﾇ */
    public final /* synthetic */ AbstractC4052 f31761;

    /* renamed from: ﾒ */
    public final /* synthetic */ Object f31762;

    public ViewOnLayoutChangeListenerC4088(AbstractC4052 abstractC4052, Object obj) {
        this.f31761 = abstractC4052;
        this.f31762 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            ArrayList arrayList = new ArrayList();
            this.f31761.mo20529(this.f31762, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            View mo20527 = this.f31761.mo20527(this.f31762);
            if (mo20527 != null && !this.f31761.f31597.f31713) {
                mo20527.removeOnLayoutChangeListener(this);
            }
            this.f31761.m20633(this.f31762, arrayList);
            this.f31761.mo20511(IronSourceNetworkBridge.jsonObjectInit(), (WebView) arrayList.get(0), this.f31762);
        } catch (Throwable th) {
            AbstractC4831.m21035(StringFog.decrypt("Gv6RVjHQ8oA55bxeCtLugTDujw==\n", "XIv9OkKzgOU=\n"), StringFog.decrypt("PVc7QwDnQiVYSidgE75EPgxmIU0coE4=\n", "eCVJLHLHK0s=\n"), th, false);
        }
    }
}

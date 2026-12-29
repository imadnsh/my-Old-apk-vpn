package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ŀ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewOnClickListenerC3928 extends AbstractC4765 implements View.OnClickListener {

    /* renamed from: ｋ */
    public static final String f31261 = StringFog.decrypt("UWJg0tfDRKt3f1fb0MVdo3tvTMzf1ECV\n", "Hgwjvr6gL+c=\n");

    /* renamed from: ﾇ */
    public final InterfaceC3930 f31262;

    public ViewOnClickListenerC3928(View.OnClickListener onClickListener, InterfaceC3930 interfaceC3930) {
        super(onClickListener);
        this.f31262 = interfaceC3930;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f31262.mo20587(this, view);
        } catch (Throwable th) {
            AbstractC4831.m21035(f31261, StringFog.decrypt("XgQ5wYhfjsg7Gx/MthaU0n4YLtzaEInldx8oxQ==\n", "G3ZLrvp/56Y=\n"), th, false);
        }
        Object obj = this.f34172;
        if (obj != null) {
            ((View.OnClickListener) obj).onClick(view);
        }
    }
}

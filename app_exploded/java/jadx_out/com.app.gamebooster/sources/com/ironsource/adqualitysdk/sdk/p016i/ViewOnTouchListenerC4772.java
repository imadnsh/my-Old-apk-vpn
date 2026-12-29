package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.MotionEvent;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﯧ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnTouchListenerC4772 extends AbstractC4765 implements View.OnTouchListener {

    /* renamed from: ｋ */
    public static final String f34187 = StringFog.decrypt("+1CKc9Ge/CDdTap5ypjmKNFdsW7Fifse\n", "tD7eHKT9lGw=\n");

    /* renamed from: ﾇ */
    public final InterfaceC4776 f34188;

    public ViewOnTouchListenerC4772(View.OnTouchListener onTouchListener, InterfaceC4776 interfaceC4776) {
        super(onTouchListener);
        this.f34188 = interfaceC4776;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            this.f34188.mo20588(this, view, motionEvent);
        } catch (Throwable th) {
            AbstractC4831.m21035(f34187, StringFog.decrypt("xK75Z8pLstuhsd9q9AKoweSy7nqYBLXh7qnoYA==\n", "gdyLCLhr27U=\n"), th, false);
        }
        Object obj = this.f34172;
        if (obj != null) {
            return ((View.OnTouchListener) obj).onTouch(view, motionEvent);
        }
        return false;
    }
}

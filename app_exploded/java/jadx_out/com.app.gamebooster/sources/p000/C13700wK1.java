package p000;

import android.provider.Telephony;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: wK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13700wK1 extends AbstractC10622dV1 {

    /* renamed from: f */
    public ReactApplicationContext f59665f;

    @Override // p000.AbstractC7457jE
    /* renamed from: b */
    public final String mo29432b() {
        return null;
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: c */
    public final String mo29433c() {
        return Telephony.Sms.getDefaultSmsPackage(this.f59665f);
    }

    @Override // p000.AbstractC7457jE
    /* renamed from: d */
    public final String mo29434d() {
        return "market://details?id=com.android.mms";
    }

    @Override // p000.AbstractC10622dV1, p000.AbstractC7457jE
    /* renamed from: f */
    public final void mo28824f(ReadableMap readableMap) {
        super.mo28824f(readableMap);
        m28825k(null);
    }
}

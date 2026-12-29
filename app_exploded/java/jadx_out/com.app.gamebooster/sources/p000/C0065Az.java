package p000;

import android.content.Context;
import android.graphics.Color;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.executor.FutureC5932b;

/* renamed from: Az */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0065Az extends AbstractC0239Dc {

    /* renamed from: e */
    public final L41 f720e;

    /* renamed from: f */
    public final ReactApplicationContext f721f;

    /* renamed from: g */
    public int f722g;

    /* renamed from: h */
    public int f723h;

    /* renamed from: i */
    public int f724i;

    /* renamed from: j */
    public int f725j;

    /* renamed from: k */
    public ReadableMap f726k;

    /* renamed from: l */
    public boolean f727l;

    public C0065Az(ReadableMap readableMap, L41 l41, ReactApplicationContext reactApplicationContext) {
        this.f720e = l41;
        this.f721f = reactApplicationContext;
        m403f(readableMap);
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        int i = this.f2785d;
        int i2 = this.f722g;
        int i3 = this.f723h;
        int i4 = this.f724i;
        int i5 = this.f725j;
        StringBuilder m2533o = GD0.m2533o(i, "ColorAnimatedNode[", i2, "]: r: ", "  g: ");
        AbstractC0804Lz.m4601r(i3, i4, " b: ", " a: ", m2533o);
        m2533o.append(i5);
        return m2533o.toString();
    }

    /* renamed from: e */
    public final int m402e() {
        m404g();
        int i = this.f722g;
        L41 l41 = this.f720e;
        C13766wl2 c13766wl2 = (C13766wl2) l41.m4250i(i);
        C13766wl2 c13766wl22 = (C13766wl2) l41.m4250i(this.f723h);
        C13766wl2 c13766wl23 = (C13766wl2) l41.m4250i(this.f724i);
        C13766wl2 c13766wl24 = (C13766wl2) l41.m4250i(this.f725j);
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d2 = c13766wl2 != null ? c13766wl2.f59943e : 0.0d;
        double d3 = c13766wl22 != null ? c13766wl22.f59943e : 0.0d;
        double d4 = c13766wl23 != null ? c13766wl23.f59943e : 0.0d;
        if (c13766wl24 != null) {
            d = c13766wl24.f59943e;
        }
        return Math.max(0, Math.min(255, C10987fk0.m29574k0(d4))) | (Math.max(0, Math.min(255, C10987fk0.m29574k0(d * 255))) << 24) | (Math.max(0, Math.min(255, C10987fk0.m29574k0(d2))) << 16) | (Math.max(0, Math.min(255, C10987fk0.m29574k0(d3))) << 8);
    }

    /* renamed from: f */
    public final void m403f(ReadableMap readableMap) {
        this.f722g = readableMap.getInt(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
        this.f723h = readableMap.getInt("g");
        this.f724i = readableMap.getInt(FutureC5932b.f41786b);
        this.f725j = readableMap.getInt("a");
        this.f726k = readableMap.getMap("nativeColor");
        this.f727l = false;
        m404g();
    }

    /* renamed from: g */
    public final void m404g() {
        Integer color;
        if (this.f726k == null || this.f727l) {
            return;
        }
        Context currentActivity = this.f721f.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AbstractC11188gw2.m29919w(this);
        }
        if (currentActivity == null || (color = ColorPropConverter.getColor(this.f726k, currentActivity)) == null) {
            return;
        }
        int intValue = color.intValue();
        int i = this.f722g;
        L41 l41 = this.f720e;
        C13766wl2 c13766wl2 = (C13766wl2) l41.m4250i(i);
        C13766wl2 c13766wl22 = (C13766wl2) l41.m4250i(this.f723h);
        C13766wl2 c13766wl23 = (C13766wl2) l41.m4250i(this.f724i);
        C13766wl2 c13766wl24 = (C13766wl2) l41.m4250i(this.f725j);
        if (c13766wl2 != null) {
            c13766wl2.f59943e = Color.red(intValue);
        }
        if (c13766wl22 != null) {
            c13766wl22.f59943e = Color.green(intValue);
        }
        if (c13766wl23 != null) {
            c13766wl23.f59943e = Color.blue(intValue);
        }
        if (c13766wl24 != null) {
            c13766wl24.f59943e = Color.alpha(intValue) / 255.0d;
        }
        this.f727l = true;
    }
}

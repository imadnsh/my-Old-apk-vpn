package p000;

import android.content.SharedPreferences;
import com.facebook.react.bridge.ReactApplicationContext;

/* renamed from: cf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10483cf1 {

    /* renamed from: b */
    public static final Object f22696b = new Object();

    /* renamed from: a */
    public final SharedPreferences f22697a;

    public C10483cf1(ReactApplicationContext reactApplicationContext) {
        this.f22697a = reactApplicationContext.getSharedPreferences("app_one_time_events", 0);
    }
}

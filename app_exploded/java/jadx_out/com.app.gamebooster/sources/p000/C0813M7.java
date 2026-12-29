package p000;

import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Map;

/* renamed from: M7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0813M7 {

    /* renamed from: a */
    public final ReactApplicationContext f9181a;

    public C0813M7(ReactApplicationContext reactApplicationContext) {
        this.f9181a = reactApplicationContext;
    }

    /* renamed from: a */
    public static Bundle m4635a(Map map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                bundle.putLong(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                bundle.putLong(str, ((Number) value).longValue());
            } else if (value instanceof Double) {
                bundle.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Float) {
                bundle.putDouble(str, ((Number) value).floatValue());
            } else {
                bundle.putString(str, value.toString());
            }
        }
        return bundle;
    }
}

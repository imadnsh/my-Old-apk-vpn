package io.sentry.react;

import com.facebook.react.bridge.ReadableMap;
import io.sentry.C6863U1;
import io.sentry.C6871W1;
import io.sentry.C7167f;
import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.C7393i;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.react.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C7325e implements InterfaceC6816I1 {

    /* renamed from: a */
    public final /* synthetic */ int f49217a;

    /* renamed from: b */
    public final /* synthetic */ ReadableMap f49218b;

    public /* synthetic */ C7325e(int i, ReadableMap readableMap) {
        this.f49217a = i;
        this.f49218b = readableMap;
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public final void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        C7176g c7176g;
        C6871W1 c6871w1;
        switch (this.f49217a) {
            case 0:
                ReadableMap readableMap = this.f49218b;
                C7322b c7322b = C7328g.f49221r;
                try {
                    HashMap m31236c = AbstractC7323c.m31236c(readableMap);
                    Object obj = m31236c.get("timestamp");
                    if (obj instanceof Number) {
                        m31236c.put("timestamp", AbstractC7152a.m31018E(new Date((long) (((Number) obj).doubleValue() * 1000.0d)).getTime()));
                    }
                    c7176g = C7167f.m31099b(new C7393i(m31236c), c7322b);
                    if (c7176g.f48732i == null) {
                        c7176g.f48732i = EnumC7361t2.INFO;
                    }
                    if (c7176g.f48731h == null) {
                        c7176g.f48731h = "react-native";
                    }
                } catch (Exception e) {
                    c7322b.mo30504f(EnumC7361t2.ERROR, "Failed to deserialize breadcrumb from map.", e);
                    c7176g = new C7176g();
                    c7176g.f48731h = "react-native";
                }
                interfaceC7168f0.mo30479e(c7176g);
                String str = null;
                String string = readableMap.hasKey("category") ? readableMap.getString("category") : null;
                if (string != null && "navigation".equals(string)) {
                    ReadableMap map = readableMap.hasKey("data") ? readableMap.getMap("data") : null;
                    if (map != null) {
                        try {
                            if (map.hasKey("to")) {
                                str = map.getString("to");
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (str != null) {
                    interfaceC7168f0.mo30466M(str);
                    break;
                }
                break;
            default:
                HashMap<String, Object> hashMap = this.f49218b.toHashMap();
                if (hashMap == null) {
                    c6871w1 = new C6871W1(new ConcurrentHashMap(), 0);
                } else {
                    C6871W1 c6871w12 = new C6871W1(new ConcurrentHashMap(hashMap.size()), 0);
                    for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                        String key = entry.getKey();
                        if (key != null) {
                            ((ConcurrentHashMap) c6871w12.f47566b).put(key, new C6863U1(key, entry.getValue()));
                        }
                    }
                    c6871w1 = c6871w12;
                }
                interfaceC7168f0.mo30468O(c6871w1);
                break;
        }
    }
}

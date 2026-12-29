package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XJ0 {

    /* renamed from: a */
    public int f17589a;

    /* renamed from: b */
    public float f17590b;

    public XJ0(int i, float f) {
        this.f17589a = i;
        this.f17590b = f;
    }

    /* renamed from: a */
    public void m8188a(Dynamic dynamic) {
        if (dynamic.isNull()) {
            this.f17589a = 1;
            this.f17590b = Float.NaN;
            return;
        }
        if (dynamic.getType() != ReadableType.String) {
            if (dynamic.getType() == ReadableType.Number) {
                this.f17589a = 2;
                this.f17590b = AbstractC13263th0.m34703X((float) dynamic.asDouble());
                return;
            } else {
                this.f17589a = 1;
                this.f17590b = Float.NaN;
                return;
            }
        }
        String asString = dynamic.asString();
        if (asString.equals("auto")) {
            this.f17589a = 4;
            this.f17590b = Float.NaN;
        } else if (asString.endsWith("%")) {
            this.f17589a = 3;
            this.f17590b = Float.parseFloat(asString.substring(0, asString.length() - 1));
        } else {
            AbstractC13498v50.m35073s("ReactNative", "Unknown value: ".concat(asString));
            this.f17589a = 1;
            this.f17590b = Float.NaN;
        }
    }
}

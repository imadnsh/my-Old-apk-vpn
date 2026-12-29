package p000;

import com.facebook.react.bridge.ReadableMap;

/* renamed from: iC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11398iC1 {
    private final ReadableMap backingMap;

    public C11398iC1(ReadableMap readableMap) {
        AbstractC10379bz0.m10865q(readableMap, "props");
        this.backingMap = readableMap;
    }

    /* renamed from: a */
    public final boolean m30253a() {
        if (this.backingMap.isNull("collapsable")) {
            return true;
        }
        return this.backingMap.getBoolean("collapsable");
    }

    /* renamed from: b */
    public final String m30254b() {
        return this.backingMap.getString("textAlign");
    }

    /* renamed from: c */
    public final boolean m30255c(String str) {
        return this.backingMap.hasKey(str);
    }

    /* renamed from: d */
    public final ReadableMap m30256d() {
        return this.backingMap;
    }

    public final String toString() {
        return "{ " + C11398iC1.class.getSimpleName() + ": " + this.backingMap + " }";
    }
}

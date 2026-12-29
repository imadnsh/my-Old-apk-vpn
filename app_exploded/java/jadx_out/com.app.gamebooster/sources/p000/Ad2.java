package p000;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ad2 extends AbstractC0239Dc {

    /* renamed from: e */
    public final L41 f376e;

    /* renamed from: f */
    public final Object f377f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, yd2, zd2] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, xd2, zd2] */
    public Ad2(ReadableMap readableMap, L41 l41) {
        Object obj;
        ?? c14067yd2;
        this.f376e = l41;
        ReadableArray array = readableMap.getArray("transforms");
        if (array == null) {
            obj = C12994s00.f56619a;
        } else {
            int size = array.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                ReadableMap map = array.getMap(i);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String string = map.getString("property");
                if (AbstractC10379bz0.m10859k(map.getString("type"), "animated")) {
                    c14067yd2 = new C13905xd2();
                    c14067yd2.f61918a = string;
                    c14067yd2.f60494b = map.getInt("nodeTag");
                } else {
                    c14067yd2 = new C14067yd2();
                    c14067yd2.f61918a = string;
                    c14067yd2.f61308b = map.getDouble("value");
                }
                arrayList.add(c14067yd2);
            }
            obj = arrayList;
        }
        this.f377f = obj;
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        return "TransformAnimatedNode[" + this.f2785d + "]: transformConfigs: " + this.f377f;
    }
}

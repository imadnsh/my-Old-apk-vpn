package p000;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J12 extends AbstractC0239Dc {

    /* renamed from: e */
    public final L41 f6808e;

    /* renamed from: f */
    public final GV0 f6809f;

    public J12(ReadableMap readableMap, L41 l41) {
        this.f6808e = l41;
        ReadableMap map = readableMap.getMap("style");
        ReadableMapKeySetIterator keySetIterator = map != null ? map.keySetIterator() : null;
        GV0 gv0 = new GV0();
        while (keySetIterator != null && keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            gv0.put(nextKey, Integer.valueOf(map.getInt(nextKey)));
        }
        this.f6809f = gv0.m2639b();
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        return "StyleAnimatedNode[" + this.f2785d + "] mPropMapping: " + this.f6809f;
    }
}

package p000;

import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: Jw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9185Jw1 {

    /* renamed from: a */
    public final SparseArray f7521a = new SparseArray();

    /* renamed from: b */
    public final SparseArray f7522b = new SparseArray();

    /* renamed from: c */
    public final SparseArray f7523c = new SparseArray();

    /* renamed from: b */
    public static int[] m3932b(ReadableMap readableMap, String str) {
        ReadableArray array = readableMap.getArray(str);
        AbstractC10379bz0.m10862n(array);
        int size = array.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = array.getInt(i);
        }
        return iArr;
    }

    /* renamed from: a */
    public final void m3933a(AbstractC11627jg0 abstractC11627jg0, ReadableMap readableMap) {
        AbstractC10379bz0.m10865q(readableMap, "config");
        abstractC11627jg0.f50193B = this;
        if (readableMap.hasKey("waitFor")) {
            this.f7521a.put(abstractC11627jg0.f50203d, m3932b(readableMap, "waitFor"));
        }
        if (readableMap.hasKey("simultaneousHandlers")) {
            this.f7522b.put(abstractC11627jg0.f50203d, m3932b(readableMap, "simultaneousHandlers"));
        }
        if (readableMap.hasKey("blocksHandlers")) {
            this.f7523c.put(abstractC11627jg0.f50203d, m3932b(readableMap, "blocksHandlers"));
        }
    }
}

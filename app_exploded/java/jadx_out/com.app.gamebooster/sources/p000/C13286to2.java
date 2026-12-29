package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: to2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13286to2 {

    /* renamed from: a */
    public final LinkedHashMap f58010a = new LinkedHashMap();

    /* renamed from: a */
    public final void m34757a() {
        LinkedHashMap linkedHashMap = this.f58010a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC12305no2) it.next()).clear$lifecycle_viewmodel_release();
        }
        linkedHashMap.clear();
    }
}

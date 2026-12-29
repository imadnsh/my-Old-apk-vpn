package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: kz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7578kz extends LinkedHashMap {

    /* renamed from: a */
    public final /* synthetic */ int f51291a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7578kz(int i) {
        super(64, 0.75f, true);
        this.f51291a = i;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > this.f51291a;
    }
}

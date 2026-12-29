package p000;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Cj2 implements Map.Entry, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ Map.Entry f2175a;

    public Cj2(Map.Entry entry) {
        AbstractC10379bz0.m10865q(entry, "delegate");
        this.f2175a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2175a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2175a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

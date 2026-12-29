package com.google.android.gms.internal.ads;

import java.util.Map;
import p000.AbstractC10379bz0;
import p000.InterfaceC13687wE0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzike implements Map.Entry, InterfaceC13687wE0 {
    private final /* synthetic */ Map.Entry zza;

    public zzike(Map.Entry entry) {
        AbstractC10379bz0.m10865q(entry, "delegate");
        this.zza = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zza.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

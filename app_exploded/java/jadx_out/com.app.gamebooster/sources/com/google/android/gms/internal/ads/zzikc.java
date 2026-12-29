package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import p000.InterfaceC13687wE0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzikc implements Iterator, InterfaceC13687wE0 {
    final /* synthetic */ Iterator zza;
    private final /* synthetic */ Iterator zzb;

    public zzikc(Iterator it) {
        this.zza = it;
        this.zzb = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new zzike((Map.Entry) this.zza.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

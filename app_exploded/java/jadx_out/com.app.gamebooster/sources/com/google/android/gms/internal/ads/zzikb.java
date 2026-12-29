package com.google.android.gms.internal.ads;

import java.util.Iterator;
import p000.AbstractC10379bz0;
import p000.InterfaceC13687wE0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzikb implements Iterator, InterfaceC13687wE0 {
    private final /* synthetic */ Iterator zza;

    public zzikb(Iterator it) {
        AbstractC10379bz0.m10865q(it, "delegate");
        this.zza = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziix implements Iterator {
    private final ArrayDeque zza;
    private zzifu zzb;

    public /* synthetic */ zziix(zzifx zzifxVar, byte[] bArr) {
        if (!(zzifxVar instanceof zziiy)) {
            this.zza = null;
            this.zzb = (zzifu) zzifxVar;
            return;
        }
        zziiy zziiyVar = (zziiy) zzifxVar;
        ArrayDeque arrayDeque = new ArrayDeque(zziiyVar.zzp());
        this.zza = arrayDeque;
        arrayDeque.push(zziiyVar);
        this.zzb = zzb(zziiyVar.zzo());
    }

    private final zzifu zzb(zzifx zzifxVar) {
        while (zzifxVar instanceof zziiy) {
            zziiy zziiyVar = (zziiy) zzifxVar;
            this.zza.push(zziiyVar);
            zzifxVar = zziiyVar.zzo();
        }
        return (zzifu) zzifxVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzifu next() {
        zzifu zzifuVar;
        zzifu zzifuVar2 = this.zzb;
        if (zzifuVar2 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.zza;
            zzifuVar = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzifuVar = zzb(((zziiy) arrayDeque.pop()).zzF());
        } while (zzifuVar.zzs());
        this.zzb = zzifuVar;
        return zzifuVar2;
    }
}

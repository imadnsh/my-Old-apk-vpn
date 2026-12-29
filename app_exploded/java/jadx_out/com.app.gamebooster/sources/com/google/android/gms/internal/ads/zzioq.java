package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class zzioq implements Iterator, Closeable, zzavm {
    private static final zzavl zza = new zziop("eof ");
    protected zzavi zzb;
    protected zzior zzc;
    zzavl zzd = null;
    long zze = 0;
    long zzf = 0;
    private final List zzg = new ArrayList();

    static {
        zziox.zzb(zzioq.class);
    }

    public void close() throws IOException {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzavl zzavlVar = this.zzd;
        if (zzavlVar == zza) {
            return false;
        }
        if (zzavlVar != null) {
            return true;
        }
        try {
            this.zzd = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.zzd = zza;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(C5126m4.j.f36037d);
        int i = 0;
        while (true) {
            List list = this.zzg;
            if (i >= list.size()) {
                sb.append(C5126m4.j.f36039e);
                return sb.toString();
            }
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((zzavl) list.get(i)).toString());
            i++;
        }
    }

    public final List zzc() {
        return (this.zzc == null || this.zzd == zza) ? this.zzg : new zziow(this.zzg, this);
    }

    public final void zzd(zzior zziorVar, long j, zzavi zzaviVar) throws IOException {
        this.zzc = zziorVar;
        this.zze = zziorVar.zzc();
        zziorVar.zzd(zziorVar.zzc() + j);
        this.zzf = zziorVar.zzc();
        this.zzb = zzaviVar;
    }

    @Override // java.util.Iterator
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzavl next() {
        zzavl zzb;
        zzavl zzavlVar = this.zzd;
        if (zzavlVar != null && zzavlVar != zza) {
            this.zzd = null;
            return zzavlVar;
        }
        zzior zziorVar = this.zzc;
        if (zziorVar == null || this.zze >= this.zzf) {
            this.zzd = zza;
            throw new NoSuchElementException();
        }
        try {
            synchronized (zziorVar) {
                this.zzc.zzd(this.zze);
                zzb = this.zzb.zzb(this.zzc, this);
                this.zze = this.zzc.zzc();
            }
            return zzb;
        } catch (EOFException unused) {
            throw new NoSuchElementException();
        } catch (IOException unused2) {
            throw new NoSuchElementException();
        }
    }
}

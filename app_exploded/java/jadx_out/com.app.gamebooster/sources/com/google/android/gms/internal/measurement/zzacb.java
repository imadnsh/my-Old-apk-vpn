package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzaca;
import com.google.android.gms.internal.measurement.zzacb;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzacb<MessageType extends zzacb<MessageType, BuilderType>, BuilderType extends zzaca<MessageType, BuilderType>> implements zzafc {
    protected transient int zza = 0;

    public static void zzcg(Iterable iterable, List list) {
        zzaca.zzaV(iterable, list);
    }

    @Override // com.google.android.gms.internal.measurement.zzafc
    public final zzacr zzcc() {
        try {
            int zzcq = zzcq();
            zzacr zzacrVar = zzacr.zza;
            byte[] bArr = new byte[zzcq];
            int i = zzada.zzb;
            zzacx zzacxVar = new zzacx(bArr, 0, zzcq);
            zzcH(zzacxVar);
            return zzaco.zza(zzacxVar, bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            throw new RuntimeException(GD0.m2530l("Serializing ", name, new StringBuilder(name.length() + 72), " to a ByteString threw an IOException (should never happen)."), e);
        }
    }

    public final byte[] zzcd() {
        try {
            int zzcq = zzcq();
            byte[] bArr = new byte[zzcq];
            int i = zzada.zzb;
            zzacx zzacxVar = new zzacx(bArr, 0, zzcq);
            zzcH(zzacxVar);
            zzacxVar.zzH();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            throw new RuntimeException(GD0.m2530l("Serializing ", name, new StringBuilder(name.length() + 72), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzafc
    public final void zzce(OutputStream outputStream) throws IOException {
        int zzcq = zzcq();
        int i = zzada.zzb;
        if (zzcq > 4096) {
            zzcq = 4096;
        }
        zzacz zzaczVar = new zzacz(outputStream, zzcq);
        zzcH(zzaczVar);
        zzaczVar.zzx();
    }

    public int zzcf(zzafp zzafpVar) {
        throw null;
    }
}

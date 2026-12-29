package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhgi {
    private final List zza = new ArrayList();
    private zzhfz zzb;
    private final Map zzc;
    private boolean zzd;

    public zzhgi() {
        this.zzb = zzhnl.zzb.zza() ? null : zze();
        this.zzc = new HashMap();
        this.zzd = false;
    }

    private static zzhfz zze() {
        try {
            return zzhhf.zza();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final void zzd() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzhgg) it.next()).zzd(false);
        }
    }

    public final zzhgi zza(zzhgg zzhggVar) {
        if (zzhggVar.zzh() != null) {
            throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
        }
        if (zzhggVar.zzc()) {
            zzd();
        }
        zzhggVar.zzi(this);
        this.zza.add(zzhggVar);
        return this;
    }

    public final zzhgi zzb(zzhfz zzhfzVar) {
        this.zzb = zzhfzVar;
        return this;
    }

    public final zzhgn zzc() throws GeneralSecurityException {
        zzhgh zzhghVar;
        int i;
        zzhgj zzhgjVar;
        zzhgh zzhghVar2;
        zzhgh zzhghVar3;
        if (this.zzd) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        this.zzd = true;
        List<zzhgg> list = this.zza;
        ArrayList arrayList = new ArrayList(list.size());
        int i2 = 0;
        while (i2 < list.size() - 1) {
            int i3 = i2 + 1;
            zzhgh zzg = ((zzhgg) list.get(i2)).zzg();
            zzhghVar2 = zzhgh.zza;
            if (zzg == zzhghVar2) {
                zzhgh zzg2 = ((zzhgg) list.get(i3)).zzg();
                zzhghVar3 = zzhgh.zza;
                if (zzg2 != zzhghVar3) {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
            i2 = i3;
        }
        HashSet hashSet = new HashSet();
        byte[] bArr = null;
        Integer num = null;
        for (zzhgg zzhggVar : list) {
            zzhggVar.zze();
            if (zzhggVar.zzg() == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            zzhgh zzg3 = zzhggVar.zzg();
            zzhghVar = zzhgh.zza;
            int i4 = 3;
            if (zzg3 == zzhghVar) {
                int i5 = 0;
                while (true) {
                    if (i5 != 0 && !hashSet.contains(Integer.valueOf(i5))) {
                        break;
                    }
                    int i6 = zzhqq.zza;
                    i5 = 0;
                    while (i5 == 0) {
                        byte[] zza = zzhqk.zza(4);
                        i5 = (zza[3] & 255) | ((zza[0] & 255) << 24) | ((zza[1] & 255) << 16) | ((zza[2] & 255) << 8);
                    }
                }
                i = i5;
            } else {
                zzhggVar.zzg();
                i = 0;
            }
            Integer valueOf = Integer.valueOf(i);
            if (hashSet.contains(valueOf)) {
                int i7 = i;
                throw new GeneralSecurityException(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(i7).length() + 31), "Id ", i7, " is used twice in the keyset"));
            }
            hashSet.add(valueOf);
            if (this.zzb == null) {
                throw new GeneralSecurityException("Cannot build keyset: a target Configuration is required to generate a key from Parameters. Use Builder#setConfiguration.");
            }
            zzhgc zzc = zzhpd.zza().zzc(zzhggVar.zzf(), true != zzhggVar.zzf().zza() ? null : valueOf);
            zzhge zze = zzhggVar.zze();
            zzhge zzhgeVar = zzhge.zza;
            if (!zzhgeVar.equals(zze)) {
                if (zzhge.zzb.equals(zze)) {
                    i4 = 4;
                } else {
                    if (!zzhge.zzc.equals(zze)) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    i4 = 5;
                }
            }
            boolean zzc2 = zzhggVar.zzc();
            zzhgjVar = zzhgl.zza;
            zzhgl zzhglVar = new zzhgl(zzc, i4, i, zzc2, false, zzhgjVar, null);
            if (zzhggVar.zzc()) {
                if (num != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                if (zzhggVar.zze() != zzhgeVar) {
                    throw new GeneralSecurityException("Primary key is not enabled");
                }
                num = valueOf;
            }
            arrayList.add(zzhglVar);
        }
        if (num != null) {
            return zzhgn.zzj(new zzhgn(arrayList, this.zzc, bArr));
        }
        throw new GeneralSecurityException("No primary was set");
    }
}

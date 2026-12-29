package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p000.AbstractC9327Mm1;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhgn implements zzhgo {
    private final List zza;
    private final Map zzb;
    private final zzhgn zzc;

    private zzhgn(List list, Map map) throws GeneralSecurityException {
        this.zza = list;
        this.zzb = map;
        this.zzc = null;
    }

    public static final zzhgn zza(zzhvp zzhvpVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        if (zzhvpVar == null || zzhvpVar.zzc() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        List<zzhgl> zzl = zzl(zzhvpVar, zzhfzVar);
        if (zzk(zzhfzVar)) {
            HashSet hashSet = new HashSet();
            boolean z = false;
            for (zzhgl zzhglVar : zzl) {
                if (hashSet.contains(Integer.valueOf(zzhglVar.zzc()))) {
                    int zzc = zzhglVar.zzc();
                    throw new GeneralSecurityException(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(zzc).length() + Sdk.SDKError.Reason.TPAT_ERROR_VALUE), "KeyID ", zzc, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                }
                hashSet.add(Integer.valueOf(zzhglVar.zzc()));
                z |= zzhglVar.zzd();
            }
            if (!z) {
                throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
        }
        return new zzhgn(zzl, new HashMap());
    }

    @Deprecated
    public static final zzhgn zzh(zzhgf zzhgfVar) throws GeneralSecurityException {
        zzhgt zzc = zzhgfVar.zzc();
        zzhfz zza = zzhhf.zza();
        zzhgi zzhgiVar = new zzhgi();
        zzhgiVar.zzb(zza);
        zzhgg zzhggVar = new zzhgg(zzc, null);
        zzhggVar.zzb();
        zzhggVar.zza();
        zzhgiVar.zza(zzhggVar);
        return zzhgiVar.zzc();
    }

    public static /* synthetic */ zzhgn zzj(final zzhgn zzhgnVar) {
        final zzhox zzhoxVar = (zzhox) zzhgnVar.zzf(zzhox.class);
        if (zzhoxVar == null) {
            return zzhgnVar;
        }
        zzhgj zzhgjVar = new zzhgj() { // from class: com.google.android.gms.internal.ads.zzhgm
            @Override // com.google.android.gms.internal.ads.zzhgj
            public final /* synthetic */ void zza(zzhgl zzhglVar) {
                zzhph.zza().zzb().zza(zzhgn.this, zzhoxVar, "keyset_handle", "get_key");
            }
        };
        List<zzhgl> list = zzhgnVar.zza;
        ArrayList arrayList = new ArrayList(list.size());
        for (zzhgl zzhglVar : list) {
            arrayList.add(new zzhgl(zzhglVar.zzf(), zzhglVar.zzj(), zzhglVar.zzg(), zzhglVar.zzh(), zzhglVar.zzi(), zzhgjVar, null));
        }
        return new zzhgn(arrayList, zzhgnVar.zzb, zzhgnVar);
    }

    private static boolean zzk(zzhfz zzhfzVar) {
        return zzhfzVar.zzb(zzhqn.class) == null;
    }

    private static List zzl(zzhvp zzhvpVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        zzhgc zzhouVar;
        boolean z;
        zzhgj zzhgjVar;
        zzhgx zzn;
        zzhgy zzhgyVar;
        ArrayList arrayList = new ArrayList(zzhvpVar.zzc());
        for (zzhvo zzhvoVar : zzhvpVar.zzb()) {
            int zzb = zzhvoVar.zzb();
            try {
                zzn = zzn(zzhvoVar);
                zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
            } catch (GeneralSecurityException e) {
                if (zzk(zzhfzVar)) {
                    throw e;
                }
                zzhouVar = new zzhou(zzn(zzhvoVar), zzhhg.zza());
                z = true;
            }
            if (zzhgyVar == null) {
                throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
            }
            zzhouVar = zzhgyVar.zza(zzn, zzhhg.zza());
            z = false;
            if (zzk(zzhfzVar) && !zzo(zzhvoVar.zzh())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            int zzh = zzhvoVar.zzh();
            boolean z2 = zzb == zzhvpVar.zza();
            zzhgjVar = zzhgl.zza;
            arrayList.add(new zzhgl(zzhouVar, zzh, zzb, z2, z, zzhgjVar, null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private final zzhgn zzm() {
        zzhgn zzhgnVar = this.zzc;
        return zzhgnVar == null ? this : zzhgnVar;
    }

    private static zzhgx zzn(zzhvo zzhvoVar) throws GeneralSecurityException {
        return zzhgx.zza(zzhvoVar.zza().zza(), zzhvoVar.zza().zzb(), zzhqi.zzc(zzhvoVar.zza().zzi()), zzhqi.zzd(zzhvoVar.zzi()), zzhvoVar.zzi() == 5 ? null : Integer.valueOf(zzhvoVar.zzb()));
    }

    private static boolean zzo(int i) {
        int i2 = i - 2;
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    public final String toString() {
        return zzg().toString();
    }

    public final zzhvp zzb(zzhfz zzhfzVar) throws GeneralSecurityException {
        List<zzhgl> list = this.zza;
        zzhvm zzg = zzhvp.zzg();
        for (zzhgl zzhglVar : list) {
            zzhgc zza = zzhglVar.zza();
            int zzj = zzhglVar.zzj();
            int zzc = zzhglVar.zzc();
            zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
            if (zzhgyVar == null) {
                throw new GeneralSecurityException("Passed in configuration cannot be used to parse and serialize proto keysets.");
            }
            zzhgx zzb = zzhgyVar.zzb(zza, zzhhg.zza());
            Integer zzb2 = zza.zzb();
            if (zzb2 != null && zzb2.intValue() != zzc) {
                throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
            }
            zzhvn zzc2 = zzhvo.zzc();
            zzhvf zzc3 = zzhvg.zzc();
            zzc3.zza(zzb.zzb());
            zzc3.zzb(zzb.zzc());
            zzc3.zzc(zzhqi.zzb(zzb.zzd()));
            zzc2.zzb(zzc3);
            zzc2.zzd(zzj);
            zzc2.zzc(zzc);
            zzc2.zze(zzhqi.zze(zzb.zze()));
            zzg.zzb((zzhvo) zzc2.zzbu());
            if (zzhglVar.zzd()) {
                zzg.zza(zzhglVar.zzc());
            }
        }
        return (zzhvp) zzg.zzbu();
    }

    public final zzhgl zzc() {
        for (zzhgl zzhglVar : this.zza) {
            if (zzhglVar != null && zzhglVar.zzd()) {
                if (zzhglVar.zzb() == zzhge.zza) {
                    return zzhglVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    @Override // com.google.android.gms.internal.ads.zzhgo
    public final int zzd() {
        return this.zza.size();
    }

    public final zzhgl zze(int i) {
        if (i < 0 || i >= zzd()) {
            int zzd = zzd();
            throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4804k(i, zzd, "Invalid index ", " for keyset of size ", new StringBuilder(String.valueOf(i).length() + 34 + String.valueOf(zzd).length())));
        }
        List list = this.zza;
        zzhgl zzhglVar = (zzhgl) list.get(i);
        if (!zzo(zzhglVar.zzj())) {
            throw new IllegalStateException(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(i).length() + 42), "Keyset-Entry at position ", i, " has wrong status"));
        }
        if (zzhglVar.zzi()) {
            throw new IllegalStateException(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(i).length() + 48), "Keyset-Entry at position ", i, " didn't parse correctly"));
        }
        return (zzhgl) list.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzhgo
    public final zzhfx zzf(Class cls) {
        return (zzhfx) this.zzb.get(cls);
    }

    @Deprecated
    public final zzhvt zzg() {
        try {
            zzhvp zzb = zzb(zzhhf.zza());
            int i = zzhhk.zza;
            zzhvq zza = zzhvt.zza();
            zza.zza(zzb.zza());
            for (zzhvo zzhvoVar : zzb.zzb()) {
                zzhvr zza2 = zzhvs.zza();
                zza2.zza(zzhvoVar.zza().zza());
                zza2.zzc(zzhvoVar.zzh());
                zza2.zzd(zzhvoVar.zzi());
                zza2.zzb(zzhvoVar.zzb());
                zza.zzb((zzhvs) zza2.zzbu());
            }
            return (zzhvt) zza.zzbu();
        } catch (GeneralSecurityException e) {
            throw new IllegalArgumentException("Cannot get keyset info: key cannot be serialized", e);
        }
    }

    public final Object zzi(zzhfz zzhfzVar, Class cls) throws GeneralSecurityException {
        for (int i = 0; i < zzd(); i++) {
            List list = this.zza;
            zzhge zzb = ((zzhgl) list.get(i)).zzb();
            zzhge zzhgeVar = zzhge.zza;
            if (zzb == zzhgeVar) {
                for (int i2 = 0; i2 < zzd(); i2++) {
                    if (((zzhgl) list.get(i2)).zzi() || !zzo(((zzhgl) list.get(i2)).zzj())) {
                        zzhgc zzf = ((zzhgl) list.get(i2)).zzf();
                        String zzb2 = zzf instanceof zzhou ? ((zzhou) zzf).zzc(zzhhg.zza()).zzb() : "(unknown)";
                        StringBuilder sb = new StringBuilder(String.valueOf(zzb2).length() + String.valueOf(i2).length() + 44 + 32);
                        MA2.m4664m(i2, "Key parsing of key with index ", " and type_url ", zzb2, sb);
                        sb.append(" failed, unable to get primitive");
                        throw new GeneralSecurityException(sb.toString());
                    }
                }
                zzhgn zzm = zzm();
                int i3 = zzhhk.zza;
                boolean z = false;
                for (int i4 = 0; i4 < zzm.zzd(); i4++) {
                    zzhgl zze = zzm.zze(i4);
                    if (zze.zzb() == zzhgeVar && zze.zzd()) {
                        if (z) {
                            throw new GeneralSecurityException("keyset contains multiple primary keys");
                        }
                        z = true;
                    }
                }
                return zzhfzVar.zza(zzm(), cls);
            }
        }
        throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
    }

    private zzhgn(List list, Map map, zzhgn zzhgnVar) {
        this.zza = list;
        this.zzb = map;
        this.zzc = zzhgnVar;
    }

    public /* synthetic */ zzhgn(List list, Map map, byte[] bArr) {
        this(list, map);
    }
}

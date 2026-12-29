package com.google.android.gms.internal.ads;

import com.adapty.p007ui.internal.text.ProductTags;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzakq implements zzao {
    public final String zza;
    public final String zzb;

    public zzakq(String str, String str2) {
        this.zza = zzgvh.zzb(str);
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakq.class == obj.getClass()) {
            zzakq zzakqVar = (zzakq) obj;
            if (this.zza.equals(zzakqVar.zza) && this.zzb.equals(zzakqVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return this.zzb.hashCode() + (hashCode * 31);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        return AbstractC8432xM.m35722h(new StringBuilder(length + 5 + String.valueOf(str2).length()), "VC: ", str, "=", str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.zzao
    public final void zza(zzam zzamVar) {
        char c;
        String str = this.zza;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 79833656:
                if (str.equals(ProductTags.title)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 428414940:
                if (str.equals(ProductTags.description)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                zzamVar.zza(this.zzb);
                break;
            case 1:
                zzamVar.zzb(this.zzb);
                break;
            case 2:
                zzamVar.zzc(this.zzb);
                break;
            case 3:
                zzamVar.zzd(this.zzb);
                break;
            case 4:
                Integer zzg = zzhcr.zzg(this.zzb, 10);
                if (zzg != null) {
                    zzamVar.zzg(zzg);
                    break;
                }
                break;
            case 5:
                Integer zzg2 = zzhcr.zzg(this.zzb, 10);
                if (zzg2 != null) {
                    zzamVar.zzh(zzg2);
                    break;
                }
                break;
            case 6:
                zzamVar.zzr(this.zzb);
                break;
            case 7:
                Integer zzg3 = zzhcr.zzg(this.zzb, 10);
                if (zzg3 != null) {
                    zzamVar.zzs(zzg3);
                    break;
                }
                break;
            case '\b':
                Integer zzg4 = zzhcr.zzg(this.zzb, 10);
                if (zzg4 != null) {
                    zzamVar.zzt(zzg4);
                    break;
                }
                break;
            case '\t':
                zzamVar.zzu(this.zzb);
                break;
            case '\n':
                zzamVar.zze(this.zzb);
                break;
        }
    }
}

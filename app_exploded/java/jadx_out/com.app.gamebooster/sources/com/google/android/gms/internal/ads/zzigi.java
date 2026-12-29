package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzigi {
    private final zzigh zza;

    private zzigi(zzigh zzighVar) {
        zzighVar.getClass();
        this.zza = zzighVar;
        zzighVar.zza = this;
    }

    public static zzigi zza(zzigh zzighVar) {
        Object obj = zzighVar.zza;
        return obj != null ? (zzigi) obj : new zzigi(zzighVar);
    }

    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzu(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i2 < zziiaVar.size()) {
                this.zza.zzg(i, zziiaVar.zzc(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziiaVar.size(); i6++) {
            zziiaVar.zzc(i6);
            i5 += 8;
        }
        zzighVar2.zzr(i5);
        while (i2 < zziiaVar.size()) {
            zzighVar2.zzu(zziiaVar.zzc(i2));
            i2++;
        }
    }

    public final void zzB(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzigt)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzs(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzigt zzigtVar = (zzigt) list;
        if (!z) {
            while (i2 < zzigtVar.size()) {
                this.zza.zze(i, Float.floatToRawIntBits(zzigtVar.zzf(i2)));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzigtVar.size(); i6++) {
            zzigtVar.zzf(i6);
            i5 += 4;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzigtVar.size()) {
            zzighVar2.zzs(Float.floatToRawIntBits(zzigtVar.zzf(i2)));
            i2++;
        }
    }

    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzigj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzu(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzigj zzigjVar = (zzigj) list;
        if (!z) {
            while (i2 < zzigjVar.size()) {
                this.zza.zzg(i, Double.doubleToRawLongBits(zzigjVar.zzf(i2)));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzigjVar.size(); i6++) {
            zzigjVar.zzf(i6);
            i5 += 8;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzigjVar.size()) {
            zzighVar2.zzu(Double.doubleToRawLongBits(zzigjVar.zzf(i2)));
            i2++;
        }
    }

    public final void zzD(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzc(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += AbstractC8323vk.m35191b(9, 640, ((Integer) list.get(i4)).intValue()) >>> 6;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzq(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i2 < zzihdVar.size()) {
                this.zza.zzc(i, zzihdVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzihdVar.size(); i6++) {
            i5 += AbstractC8323vk.m35191b(9, 640, zzihdVar.zzf(i6)) >>> 6;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzihdVar.size()) {
            zzighVar2.zzq(zzihdVar.zzf(i2));
            i2++;
        }
    }

    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzifn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzp(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzifn zzifnVar = (zzifn) list;
        if (!z) {
            while (i2 < zzifnVar.size()) {
                this.zza.zzh(i, zzifnVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzifnVar.size(); i6++) {
            zzifnVar.zzf(i6);
            i5++;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzifnVar.size()) {
            zzighVar2.zzp(zzifnVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public final void zzF(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihx)) {
            while (i2 < list.size()) {
                this.zza.zzi(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzihx zzihxVar = (zzihx) list;
        while (i2 < list.size()) {
            Object zzc = zzihxVar.zzc();
            if (zzc instanceof String) {
                this.zza.zzi(i, (String) zzc);
            } else {
                this.zza.zzj(i, (zzifx) zzc);
            }
            i2++;
        }
    }

    public final void zzG(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzj(i, (zzifx) list.get(i2));
        }
    }

    public final void zzH(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i4)).intValue()) * 9)) >>> 6;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzr(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i2 < zzihdVar.size()) {
                this.zza.zzd(i, zzihdVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzihdVar.size(); i6++) {
            i5 += AbstractC8323vk.m35190a(zzihdVar.zzf(i6), 9, 352) >>> 6;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzihdVar.size()) {
            zzighVar2.zzr(zzihdVar.zzf(i2));
            i2++;
        }
    }

    public final void zzI(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzs(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i2 < zzihdVar.size()) {
                this.zza.zze(i, zzihdVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzihdVar.size(); i6++) {
            zzihdVar.zzf(i6);
            i5 += 4;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzihdVar.size()) {
            zzighVar2.zzs(zzihdVar.zzf(i2));
            i2++;
        }
    }

    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzu(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i2 < zziiaVar.size()) {
                this.zza.zzg(i, zziiaVar.zzc(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziiaVar.size(); i6++) {
            zziiaVar.zzc(i6);
            i5 += 8;
        }
        zzighVar2.zzr(i5);
        while (i2 < zziiaVar.size()) {
            zzighVar2.zzu(zziiaVar.zzc(i2));
            i2++;
        }
    }

    public final void zzK(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzigh zzighVar = this.zza;
                    int intValue = ((Integer) list.get(i2)).intValue();
                    zzighVar.zzd(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            zzigh zzighVar2 = this.zza;
            zzighVar2.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += AbstractC8323vk.m35190a((intValue2 >> 31) ^ (intValue2 + intValue2), 9, 352) >>> 6;
            }
            zzighVar2.zzr(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                zzighVar2.zzr((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i2 < zzihdVar.size()) {
                zzigh zzighVar3 = this.zza;
                int zzf = zzihdVar.zzf(i2);
                zzighVar3.zzd(i, (zzf >> 31) ^ (zzf + zzf));
                i2++;
            }
            return;
        }
        zzigh zzighVar4 = this.zza;
        zzighVar4.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzihdVar.size(); i6++) {
            int zzf2 = zzihdVar.zzf(i6);
            i5 += AbstractC8323vk.m35190a((zzf2 >> 31) ^ (zzf2 + zzf2), 9, 352) >>> 6;
        }
        zzighVar4.zzr(i5);
        while (i2 < zzihdVar.size()) {
            int zzf3 = zzihdVar.zzf(i2);
            zzighVar4.zzr((zzf3 >> 31) ^ (zzf3 + zzf3));
            i2++;
        }
    }

    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzigh zzighVar = this.zza;
                    long longValue = ((Long) list.get(i2)).longValue();
                    zzighVar.zzf(i, (longValue >> 63) ^ (longValue + longValue));
                    i2++;
                }
                return;
            }
            zzigh zzighVar2 = this.zza;
            zzighVar2.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long longValue2 = ((Long) list.get(i4)).longValue();
                i3 += AbstractC8323vk.m35191b(9, 640, (longValue2 >> 63) ^ (longValue2 + longValue2)) >>> 6;
            }
            zzighVar2.zzr(i3);
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                zzighVar2.zzt((longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i2 < zziiaVar.size()) {
                zzigh zzighVar3 = this.zza;
                long zzc = zziiaVar.zzc(i2);
                zzighVar3.zzf(i, (zzc >> 63) ^ (zzc + zzc));
                i2++;
            }
            return;
        }
        zzigh zzighVar4 = this.zza;
        zzighVar4.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziiaVar.size(); i6++) {
            long zzc2 = zziiaVar.zzc(i6);
            i5 += AbstractC8323vk.m35191b(9, 640, (zzc2 >> 63) ^ (zzc2 + zzc2)) >>> 6;
        }
        zzighVar4.zzr(i5);
        while (i2 < zziiaVar.size()) {
            long zzc3 = zziiaVar.zzc(i2);
            zzighVar4.zzt((zzc3 >> 63) ^ (zzc3 + zzc3));
            i2++;
        }
    }

    public final void zzM(int i, zziib zziibVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            zzighVar.zzr(zziic.zzc(zziibVar, entry.getKey(), entry.getValue()));
            zziic.zzb(zzighVar, zziibVar, entry.getKey(), entry.getValue());
        }
    }

    public final void zzb(int i, int i2) throws IOException {
        this.zza.zze(i, i2);
    }

    public final void zzc(int i, long j) throws IOException {
        this.zza.zzf(i, j);
    }

    public final void zzd(int i, long j) throws IOException {
        this.zza.zzg(i, j);
    }

    public final void zze(int i, float f) throws IOException {
        this.zza.zze(i, Float.floatToRawIntBits(f));
    }

    public final void zzf(int i, double d) throws IOException {
        this.zza.zzg(i, Double.doubleToRawLongBits(d));
    }

    public final void zzg(int i, int i2) throws IOException {
        this.zza.zzc(i, i2);
    }

    public final void zzh(int i, long j) throws IOException {
        this.zza.zzf(i, j);
    }

    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzc(i, i2);
    }

    public final void zzj(int i, long j) throws IOException {
        this.zza.zzg(i, j);
    }

    public final void zzk(int i, int i2) throws IOException {
        this.zza.zze(i, i2);
    }

    public final void zzl(int i, boolean z) throws IOException {
        this.zza.zzh(i, z);
    }

    public final void zzm(int i, String str) throws IOException {
        this.zza.zzi(i, str);
    }

    public final void zzn(int i, zzifx zzifxVar) throws IOException {
        this.zza.zzj(i, zzifxVar);
    }

    public final void zzo(int i, int i2) throws IOException {
        this.zza.zzd(i, i2);
    }

    public final void zzp(int i, int i2) throws IOException {
        this.zza.zzd(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void zzq(int i, long j) throws IOException {
        this.zza.zzf(i, (j >> 63) ^ (j + j));
    }

    public final void zzr(int i, Object obj, zziiz zziizVar) throws IOException {
        zzigh zzighVar = this.zza;
        zzifg zzifgVar = (zzifg) obj;
        zzighVar.zzb(i, 2);
        zzighVar.zzr(zzifgVar.zzaT(zziizVar));
        zziizVar.zzf(zzifgVar, this);
    }

    public final void zzs(int i, Object obj, zziiz zziizVar) throws IOException {
        zzigh zzighVar = this.zza;
        zzighVar.zzb(i, 3);
        zziizVar.zzf((zzifg) obj, this);
        zzighVar.zzb(i, 4);
    }

    @Deprecated
    public final void zzt(int i) throws IOException {
        this.zza.zzb(i, 3);
    }

    @Deprecated
    public final void zzu(int i) throws IOException {
        this.zza.zzb(i, 4);
    }

    public final void zzv(int i, Object obj) throws IOException {
        if (obj instanceof zzifx) {
            this.zza.zzn(i, (zzifx) obj);
        } else {
            this.zza.zzm(i, (zziii) obj);
        }
    }

    public final void zzw(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzc(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += AbstractC8323vk.m35191b(9, 640, ((Integer) list.get(i4)).intValue()) >>> 6;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzq(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i2 < zzihdVar.size()) {
                this.zza.zzc(i, zzihdVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzihdVar.size(); i6++) {
            i5 += AbstractC8323vk.m35191b(9, 640, zzihdVar.zzf(i6)) >>> 6;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzihdVar.size()) {
            zzighVar2.zzq(zzihdVar.zzf(i2));
            i2++;
        }
    }

    public final void zzx(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzihd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzs(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzihd zzihdVar = (zzihd) list;
        if (!z) {
            while (i2 < zzihdVar.size()) {
                this.zza.zze(i, zzihdVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzihdVar.size(); i6++) {
            zzihdVar.zzf(i6);
            i5 += 4;
        }
        zzighVar2.zzr(i5);
        while (i2 < zzihdVar.size()) {
            zzighVar2.zzs(zzihdVar.zzf(i2));
            i2++;
        }
    }

    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzt(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i2 < zziiaVar.size()) {
                this.zza.zzf(i, zziiaVar.zzc(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziiaVar.size(); i6++) {
            i5 += AbstractC8323vk.m35191b(9, 640, zziiaVar.zzc(i6)) >>> 6;
        }
        zzighVar2.zzr(i5);
        while (i2 < zziiaVar.size()) {
            zzighVar2.zzt(zziiaVar.zzc(i2));
            i2++;
        }
    }

    public final void zzz(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zziia)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzigh zzighVar = this.zza;
            zzighVar.zzb(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
            }
            zzighVar.zzr(i3);
            while (i2 < list.size()) {
                zzighVar.zzt(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zziia zziiaVar = (zziia) list;
        if (!z) {
            while (i2 < zziiaVar.size()) {
                this.zza.zzf(i, zziiaVar.zzc(i2));
                i2++;
            }
            return;
        }
        zzigh zzighVar2 = this.zza;
        zzighVar2.zzb(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zziiaVar.size(); i6++) {
            i5 += AbstractC8323vk.m35191b(9, 640, zziiaVar.zzc(i6)) >>> 6;
        }
        zzighVar2.zzr(i5);
        while (i2 < zziiaVar.size()) {
            zzighVar2.zzt(zziiaVar.zzc(i2));
            i2++;
        }
    }
}

package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p000.AbstractC10075a61;
import p000.GD0;

@ShowFirstParty
@SafeParcelable.Class(creator = "ExperimentTokensCreator")
@SafeParcelable.Reserved({1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzjl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjl> CREATOR = new zzjm();
    public static final byte[][] zza;

    @SafeParcelable.Field(m16324id = 2)
    public final String zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final byte[] zzc;

    @SafeParcelable.Field(m16324id = 4)
    public final byte[][] zzd;

    @SafeParcelable.Field(m16324id = 5)
    public final byte[][] zze;

    @SafeParcelable.Field(m16324id = 6)
    public final byte[][] zzf;

    @SafeParcelable.Field(m16324id = 7)
    public final byte[][] zzg;

    @SafeParcelable.Field(m16324id = 8)
    public final int[] zzh;

    @SafeParcelable.Field(m16324id = 9)
    public final byte[][] zzi;

    @SafeParcelable.Field(m16324id = 10)
    public final int[] zzj;

    @SafeParcelable.Field(getter = "getExternalExperimentTokens", m16324id = 11)
    final byte[][] zzk;

    static {
        byte[][] bArr = new byte[0][];
        zza = bArr;
        new zzjl("", null, bArr, bArr, bArr, bArr, null, null, null, null);
    }

    @SafeParcelable.Constructor
    public zzjl(@SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) byte[] bArr, @SafeParcelable.Param(m16325id = 4) byte[][] bArr2, @SafeParcelable.Param(m16325id = 5) byte[][] bArr3, @SafeParcelable.Param(m16325id = 6) byte[][] bArr4, @SafeParcelable.Param(m16325id = 7) byte[][] bArr5, @SafeParcelable.Param(m16325id = 8) int[] iArr, @SafeParcelable.Param(m16325id = 9) byte[][] bArr6, @SafeParcelable.Param(m16325id = 10) int[] iArr2, @SafeParcelable.Param(m16325id = 11) byte[][] bArr7) {
        this.zzb = str;
        this.zzc = bArr;
        this.zzd = bArr2;
        this.zze = bArr3;
        this.zzf = bArr4;
        this.zzg = bArr5;
        this.zzh = iArr;
        this.zzi = bArr6;
        this.zzj = iArr2;
        this.zzk = bArr7;
    }

    private static void zza(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append("(");
        boolean z = true;
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append("'");
            Preconditions.checkNotNull(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append("'");
            i++;
            z = false;
        }
        sb.append(")");
    }

    private final Set zzb() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.zzi;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.zzc;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return zzc((byte[][]) arrayList.toArray(new byte[0][]));
    }

    private static Set zzc(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet m9204u0 = AbstractC10075a61.m9204u0(length);
        for (byte[] bArr2 : bArr) {
            Preconditions.checkNotNull(bArr2);
            m9204u0.add(Base64.encodeToString(bArr2, 3));
        }
        return m9204u0;
    }

    private static Set zzd(int[] iArr) {
        int length;
        if (iArr == null || (length = iArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet m9204u0 = AbstractC10075a61.m9204u0(length);
        for (int i : iArr) {
            m9204u0.add(Integer.valueOf(i));
        }
        return m9204u0;
    }

    private static List zze(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new zzju(iArr[i], iArr[i + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzjl) {
            zzjl zzjlVar = (zzjl) obj;
            if (zzkl.zza(this.zzb, zzjlVar.zzb) && zzkl.zza(zzb(), zzjlVar.zzb()) && zzkl.zza(zzc(this.zzd), zzc(zzjlVar.zzd)) && zzkl.zza(zzc(this.zze), zzc(zzjlVar.zze)) && zzkl.zza(zzc(this.zzf), zzc(zzjlVar.zzf)) && zzkl.zza(zzc(this.zzg), zzc(zzjlVar.zzg)) && zzkl.zza(zzd(this.zzh), zzd(zzjlVar.zzh)) && zzkl.zza(zze(this.zzj), zze(zzjlVar.zzj)) && zzkl.zza(zzc(this.zzk), zzc(zzjlVar.zzk))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.zzb;
        sb.append(str == null ? "null" : GD0.m2530l("'", str, new StringBuilder(str.length() + 2), "'"));
        byte[] bArr = this.zzc;
        sb.append(", direct==");
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        zza(sb, "GAIA=", this.zzd);
        sb.append(", ");
        zza(sb, "PSEUDO=", this.zze);
        sb.append(", ");
        zza(sb, "ALWAYS=", this.zzf);
        sb.append(", ");
        zza(sb, "OTHER=", this.zzg);
        sb.append(", weak=");
        sb.append(Arrays.toString(this.zzh));
        sb.append(", ");
        zza(sb, "directs=", this.zzi);
        sb.append(", genDims=");
        sb.append(Arrays.toString(zze(this.zzj).toArray()));
        sb.append(", ");
        zza(sb, "external=", this.zzk);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zzb;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, str, false);
        SafeParcelWriter.writeByteArray(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 5, this.zze, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeIntArray(parcel, 8, this.zzh, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 9, this.zzi, false);
        SafeParcelWriter.writeIntArray(parcel, 10, this.zzj, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 11, this.zzk, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}

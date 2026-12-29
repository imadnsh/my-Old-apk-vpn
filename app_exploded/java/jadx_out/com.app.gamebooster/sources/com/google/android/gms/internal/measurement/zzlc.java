package com.google.android.gms.internal.measurement;

import android.content.Context;
import p000.AbstractC8323vk;
import p000.InterfaceC11861l32;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzlc extends zzlt {
    private final Context zza;
    private final InterfaceC11861l32 zzb;

    public zzlc(Context context, InterfaceC11861l32 interfaceC11861l32) {
        this.zza = context;
        this.zzb = interfaceC11861l32;
    }

    public final boolean equals(Object obj) {
        InterfaceC11861l32 interfaceC11861l32;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzlt) {
            zzlt zzltVar = (zzlt) obj;
            if (this.zza.equals(zzltVar.zza()) && ((interfaceC11861l32 = this.zzb) != null ? interfaceC11861l32.equals(zzltVar.zzb()) : zzltVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() ^ 1000003;
        InterfaceC11861l32 interfaceC11861l32 = this.zzb;
        return (hashCode * 1000003) ^ (interfaceC11861l32 == null ? 0 : interfaceC11861l32.hashCode());
    }

    public final String toString() {
        String obj = this.zza.toString();
        int length = obj.length();
        String valueOf = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(length + 45 + valueOf.length() + 1);
        AbstractC8323vk.m35210u(sb, "FlagsContext{context=", obj, ", hermeticFileOverrides=", valueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    public final InterfaceC11861l32 zzb() {
        return this.zzb;
    }
}

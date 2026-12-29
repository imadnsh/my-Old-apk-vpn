package com.google.android.gms.internal.ads;

import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhcc extends zzhbx {
    private final File zza;
    private final zzgzl zzb;

    public /* synthetic */ zzhcc(File file, zzhcb[] zzhcbVarArr, byte[] bArr) {
        file.getClass();
        this.zza = file;
        this.zzb = zzgzl.zzq(zzhcbVarArr);
    }

    public final String toString() {
        String obj = this.zza.toString();
        int length = obj.length();
        String valueOf = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(length + 19 + valueOf.length() + 1);
        AbstractC8323vk.m35210u(sb, "Files.asByteSink(", obj, ", ", valueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhbx
    public final /* bridge */ /* synthetic */ OutputStream zza() throws IOException {
        boolean contains = this.zzb.contains(zzhcb.APPEND);
        File file = this.zza;
        return AbstractC7152a.m31040j(file, new FileOutputStream(file, contains), contains);
    }
}

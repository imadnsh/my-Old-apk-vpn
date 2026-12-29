package com.google.android.gms.internal.measurement;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import p000.AbstractC12315ns0;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C11500is0;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzrz {
    private final String zza;
    private String zzb = FileUploadManager.f38898i;
    private String zzc = "common";
    private final Account zzd = zzsa.zza;
    private String zze = "";
    private final C11500is0 zzf = AbstractC12315ns0.m32841n();

    public /* synthetic */ zzrz(Context context, byte[] bArr) {
        zzsq.zza(context != null, "Context cannot be null", new Object[0]);
        this.zza = context.getPackageName();
    }

    public final zzrz zza() {
        zzsa.zzb("directboot-files");
        this.zzb = "directboot-files";
        return this;
    }

    public final zzrz zzb(String str) {
        zzsa.zzc(str);
        this.zzc = str;
        return this;
    }

    public final zzrz zzc(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        int i = zzsa.zzb;
        this.zze = str;
        return this;
    }

    public final Uri zzd() {
        String m2530l;
        String str = this.zzb;
        String str2 = this.zzc;
        Account account = zzrv.zza;
        Account account2 = this.zzd;
        zzsq.zza(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        zzsq.zza(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        zzsq.zza(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (zzrv.zza.equals(account2)) {
            m2530l = "shared";
        } else {
            String str3 = account2.type;
            String str4 = account2.name;
            m2530l = GD0.m2530l(str3, ":", new StringBuilder(MA2.m4657f(1, str3) + String.valueOf(str4).length()), str4);
        }
        String str5 = this.zze;
        StringBuilder sb = new StringBuilder(MA2.m4656e(MA2.m4656e(String.valueOf(str).length() + 2, 1, String.valueOf(str2)), 1, m2530l) + String.valueOf(str5).length());
        AbstractC8323vk.m35210u(sb, "/", str, "/", str2);
        return new Uri.Builder().scheme("android").authority(this.zza).path(AbstractC8432xM.m35722h(sb, "/", m2530l, "/", str5)).encodedFragment(zzsp.zzb(this.zzf.m31341g())).build();
    }
}

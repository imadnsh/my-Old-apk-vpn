package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import p000.AbstractC14237zg1;
import p000.AbstractC1676ZI;
import p000.C8273v;
import p000.C8689Ar1;
import p000.InterfaceC11861l32;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzlj {
    private Context zza;
    private InterfaceC11861l32 zzb;
    private InterfaceC11861l32 zzc;
    private InterfaceC11861l32 zzd;
    private InterfaceC11861l32 zze;
    private InterfaceC11861l32 zzf;

    private zzlj() {
        throw null;
    }

    public final zzlj zza(Context context) {
        this.zza = context;
        return this;
    }

    public final zzlk zzb() {
        InterfaceC11861l32 interfaceC11861l32;
        this.zza.getClass();
        if (this.zzb == null) {
            interfaceC11861l32 = zzlk.zzf;
            this.zzb = interfaceC11861l32;
        }
        if (this.zzc == null) {
            final Context context = this.zza;
            int i = zzlk.zza;
            this.zzc = AbstractC1676ZI.m8910J(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzln
                @Override // p000.InterfaceC11861l32
                public final /* synthetic */ Object get() {
                    int i2 = zzlk.zza;
                    return new zzmn(zzjx.zza(context));
                }
            });
        }
        if (this.zzd == null) {
            this.zzd = new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzli
                @Override // p000.InterfaceC11861l32
                public final /* synthetic */ Object get() {
                    return zzlj.this.zzc();
                }
            };
        }
        if (this.zze == null) {
            Context context2 = this.zza;
            int i2 = zzlk.zza;
            final ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, zzrx.zza(context2).zza(), new zzsd());
            this.zze = AbstractC1676ZI.m8910J(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzlm
                @Override // p000.InterfaceC11861l32
                public final /* synthetic */ Object get() {
                    int i3 = zzlk.zza;
                    return new zzru(arrayList);
                }
            });
        }
        if (this.zzf == null) {
            this.zzf = new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzlh
                @Override // p000.InterfaceC11861l32
                public final /* synthetic */ Object get() {
                    return zzlj.this.zzd();
                }
            };
        }
        return new zzlk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }

    public final AbstractC14237zg1 zzc() {
        return new C8689Ar1(new zzqi(this.zzb, 10));
    }

    public final AbstractC14237zg1 zzd() {
        Context context = this.zza;
        int i = zzlk.zza;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
            applicationInfo.getClass();
            return new C8689Ar1(applicationInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            return C8273v.f58774a;
        }
    }

    public /* synthetic */ zzlj(byte[] bArr) {
    }
}

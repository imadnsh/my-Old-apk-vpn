package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdf extends zzbee {
    private static final zzbef zzh = new zzbef();
    private final zzayc zzi;
    private final Context zzj;
    private final zzbal zzk;

    public zzbdf(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2, Context context, zzaxv zzaxvVar, zzayc zzaycVar, zzbal zzbalVar) {
        super(zzbcrVar, "5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", zzayjVar, i, 27);
        this.zzj = context;
        this.zzi = zzaycVar;
        this.zzk = zzbalVar;
    }

    private final zzbai zzc() throws IllegalAccessException, InvocationTargetException {
        String str;
        zzbji zzbjiVar = zzbjr.zzdN;
        int zzb = (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue() <= 0 || ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue() >= this.zzi.zzb()) ? this.zzi.zzb() : ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue();
        zzbai zzbaiVar = new zzbai((String) this.zze.invoke(null, this.zzj, Boolean.FALSE, ""));
        zzbal zzbalVar = this.zzk;
        if (zzbalVar != null && zzbalVar.zza() != null) {
            try {
                str = (String) zzbalVar.zza().get(zzb, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            }
            zzbaiVar.zza = str;
            return zzbaiVar;
        }
        str = "E";
        zzbaiVar.zza = str;
        return zzbaiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzbai zzbaiVar;
        zzbai zzbaiVar2;
        Context context = this.zzj;
        AtomicReference zza = zzh.zza(context.getPackageName());
        synchronized (zza) {
            try {
                zzbai zzbaiVar3 = (zzbai) zza.get();
                if (zzbaiVar3 != null) {
                    if (!zzbcu.zzc(zzbaiVar3.zza)) {
                        if (!zzbaiVar3.zza.equals("E")) {
                            if (zzbaiVar3.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                            }
                            zzbaiVar2 = (zzbai) zza.get();
                        }
                    }
                }
                int i = zzbcu.zza;
                if (this.zzk != null) {
                    zzbaiVar = zzc();
                } else {
                    Boolean valueOf = Boolean.valueOf(!this.zzi.zza());
                    Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdy);
                    String zzb = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdx)).booleanValue() ? zzb() : null;
                    if (bool.booleanValue()) {
                        zzbcr zzbcrVar = this.zza;
                        if (zzbcrVar.zzi() && zzbcu.zzc(zzb)) {
                            try {
                                if (zzbcrVar.zzm() != null) {
                                    zzbcrVar.zzm().get();
                                }
                                zzazk zzl = zzbcrVar.zzl();
                                if (zzl != null && zzl.zzc()) {
                                    zzb = zzl.zzd();
                                }
                            } catch (InterruptedException | ExecutionException unused) {
                            }
                            zzb = null;
                        }
                    }
                    zzbai zzbaiVar4 = new zzbai((String) this.zze.invoke(null, context, valueOf, zzb));
                    String str = zzbaiVar4.zza;
                    if (!zzbcu.zzc(str)) {
                        str.equals("E");
                    }
                    zzbaiVar = zzbaiVar4;
                }
                zza.set(zzbaiVar);
                zzbaiVar2 = (zzbai) zza.get();
            } finally {
            }
        }
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            if (zzbaiVar2 != null) {
                try {
                    zzayjVar.zzo(zzbaiVar2.zza);
                    zzayjVar.zzu(zzbaiVar2.zzb);
                    zzayjVar.zzt(zzbaiVar2.zzc);
                    zzayjVar.zzD(zzbaiVar2.zzd);
                    zzayjVar.zzE(zzbaiVar2.zze);
                } finally {
                }
            }
        }
    }

    public final String zzb() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            byte[] zzb = zzbcu.zzb((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdz));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zzb)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zzbcu.zzb((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdA)))));
            }
            Context context = this.zzj;
            return zzbeh.zza(context, context.getPackageName(), arrayList, this.zza.zzd());
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}

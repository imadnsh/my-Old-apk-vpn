package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.p001pm.PackageManager$OnChecksumsReadyListener;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.os.Build;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p000.AbstractC9277Lo1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbeh {
    public static String zza(Context context, String str, List list, Executor executor) throws CertificateEncodingException, PackageManager.NameNotFoundException, InterruptedException, ExecutionException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        final zzhfd zze = zzhfd.zze();
        context.getPackageManager().requestChecksums(str, false, 8, list, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.zzbeg
            public final /* synthetic */ void onChecksumsReady(List list2) {
                int type;
                byte[] value;
                zzhfd zzhfdVar = zzhfd.this;
                if (list2 == null) {
                    zzhfdVar.zza((Object) null);
                    return;
                }
                try {
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        ApkChecksum m4524e = AbstractC9277Lo1.m4524e(list2.get(i));
                        type = m4524e.getType();
                        if (type == 8) {
                            value = m4524e.getValue();
                            zzhfdVar.zza(zzbcu.zza(value));
                            return;
                        }
                    }
                    zzhfdVar.zza((Object) null);
                } catch (Throwable unused) {
                    zzhfdVar.zza((Object) null);
                }
            }
        });
        return (String) zze.get();
    }
}

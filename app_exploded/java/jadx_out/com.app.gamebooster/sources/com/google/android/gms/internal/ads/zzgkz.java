package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgkz extends zzglw {
    private final Map zza;
    private final Context zzb;
    private final zzggx zzc;
    private final zzgsw zzd;
    private final long zze;
    private final long zzf;

    public zzgkz(zzayj zzayjVar, zzgko zzgkoVar, Map map, Context context, zzggx zzggxVar, zzgfx zzgfxVar, zzgsw zzgswVar) {
        super("kXv0ENGOypCSvw/QoVNHw70O+PaytBAWRDd5U4noknAjfuV1QTZ/52HgaGUZXFee", "O9fx1nhHvikvIrQ//tjUB0SSdZu8nQq/4KiqLm3acrQ=", zzayjVar, zzgkoVar, zzgswVar.zza(113));
        this.zzb = context;
        this.zza = map;
        this.zzc = zzggxVar;
        this.zzd = zzgswVar;
        this.zze = zzgfxVar.zzl();
        this.zzf = zzgfxVar.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        String str;
        zzazk zzazkVar;
        Object[] objArr = (Object[]) method.invoke("", this.zzb, Integer.valueOf(this.zzc.ordinal()));
        objArr.getClass();
        String str2 = "E";
        try {
            ListenableFuture listenableFuture = (ListenableFuture) this.zza.get("gs");
            if (listenableFuture != null && ((Build.VERSION.SDK_INT < 31 || listenableFuture.isDone()) && (zzazkVar = (zzazk) listenableFuture.get(this.zze, TimeUnit.MILLISECONDS)) != null && zzazkVar.zzd().length() > 1)) {
                str2 = zzazkVar.zzd();
            }
        } catch (ClassCastException | ExecutionException unused) {
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (TimeoutException unused3) {
            this.zzd.zzb(128);
        }
        if (str2.equals("E")) {
            try {
                ListenableFuture listenableFuture2 = (ListenableFuture) this.zza.get("ai");
                if (listenableFuture2 != null) {
                    String str3 = (String) listenableFuture2.get(this.zzf, TimeUnit.MILLISECONDS);
                    if (!zzgwq.zzc(str3)) {
                        str2 = str3;
                    }
                }
            } catch (ClassCastException | ExecutionException unused4) {
            } catch (InterruptedException unused5) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused6) {
                this.zzd.zzb(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
            }
        }
        Boolean bool = (Boolean) objArr[5];
        Long l = (Long) objArr[6];
        synchronized (zzayjVar) {
            try {
                Object obj = objArr[4];
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    str = Base64.encodeToString(zzhbw.zzn().zzi().zzj(bArr, 0, bArr.length).getBytes(StandardCharsets.UTF_8), 11);
                } else {
                    str = (String) obj;
                }
                zzayjVar.zzu(((Long) objArr[0]).longValue());
                zzayjVar.zzt((String) objArr[1]);
                zzayjVar.zzD((String) objArr[2]);
                zzayjVar.zzE((String) objArr[3]);
                zzayjVar.zzp(str);
                zzayjVar.zzo(str2);
                if (bool != null) {
                    zzayjVar.zzZ(bool.booleanValue() ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
                }
                if (l != null) {
                    zzazv zzb = zzazv.zzb(l.intValue());
                    if (zzb == null) {
                        throw null;
                    }
                    zzayjVar.zzal(zzb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

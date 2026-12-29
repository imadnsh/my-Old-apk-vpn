package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import androidx.media3.common.C1848C;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzgad implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    protected final zzgba zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;

    public zzgad(Context context, String str, String str2) {
        this.zzb = str;
        this.zzc = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.zze = handlerThread;
        handlerThread.start();
        zzgba zzgbaVar = new zzgba(context, handlerThread.getLooper(), this, this, 9200000);
        this.zza = zzgbaVar;
        this.zzd = new LinkedBlockingQueue();
        zzgbaVar.checkAvailabilityAndConnect();
    }

    public static zzazk zzc() {
        zzayj zzl = zzazk.zzl();
        zzl.zzl(32768L);
        return (zzazk) zzl.zzbu();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzgbf zzd = zzd();
        if (zzd != null) {
            try {
                try {
                    this.zzd.put(zzd.zze(new zzgbb(this.zzb, this.zzc)).zza());
                } catch (Throwable unused) {
                    this.zzd.put(zzc());
                }
            } catch (InterruptedException unused2) {
            } catch (Throwable th) {
                zzb();
                this.zze.quit();
                throw th;
            }
            zzb();
            this.zze.quit();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        try {
            this.zzd.put(zzc());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        try {
            this.zzd.put(zzc());
        } catch (InterruptedException unused) {
        }
    }

    public final zzazk zza(int i) {
        zzazk zzazkVar;
        try {
            zzazkVar = (zzazk) this.zzd.poll(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            zzazkVar = null;
        }
        return zzazkVar == null ? zzc() : zzazkVar;
    }

    public final void zzb() {
        zzgba zzgbaVar = this.zza;
        if (zzgbaVar != null) {
            if (zzgbaVar.isConnected() || zzgbaVar.isConnecting()) {
                zzgbaVar.disconnect();
            }
        }
    }

    public final zzgbf zzd() {
        try {
            return this.zza.zzu();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}

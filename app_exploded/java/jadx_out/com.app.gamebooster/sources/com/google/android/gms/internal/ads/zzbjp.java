package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import androidx.media3.common.C1848C;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbjp implements SharedPreferences.OnSharedPreferenceChangeListener {
    private Context zzg;
    private final Object zzb = new Object();
    private final ConditionVariable zzc = new ConditionVariable();
    private volatile boolean zzd = false;
    volatile boolean zza = false;
    private SharedPreferences zze = null;
    private Bundle zzf = new Bundle();
    private JSONObject zzh = new JSONObject();
    private boolean zzi = false;
    private boolean zzj = false;

    private final void zzg(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.zzh = new JSONObject((String) zzbjt.zza(new zzgwr() { // from class: com.google.android.gms.internal.ads.zzbjm
                    @Override // com.google.android.gms.internal.ads.zzgwr
                    public final /* synthetic */ Object zza() {
                        return sharedPreferences.getString("flag_configuration", JsonUtils.EMPTY_JSON);
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zzg(sharedPreferences);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0120, code lost:
    
        if (new org.json.JSONObject((java.lang.String) com.google.android.gms.internal.ads.zzbjt.zza(new com.google.android.gms.internal.ads.zzbjn(r3))).optBoolean("local_flags_enabled") != false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0126 A[Catch: all -> 0x000f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x000f, blocks: (B:6:0x0009, B:8:0x000d, B:11:0x0012, B:13:0x0017, B:14:0x0019, B:16:0x002b, B:17:0x002f, B:19:0x0031, B:37:0x00a4, B:38:0x00ab, B:47:0x00db, B:53:0x0126, B:65:0x016f, B:66:0x0176, B:88:0x0178, B:89:0x017f, B:22:0x0046, B:27:0x0064, B:29:0x006d, B:30:0x0075, B:32:0x007b, B:34:0x008b, B:36:0x00a0, B:40:0x00ae, B:42:0x00b2, B:44:0x00c2, B:46:0x00d7, B:48:0x00e3, B:51:0x0122, B:54:0x012f, B:56:0x013c, B:58:0x014a, B:59:0x0153, B:61:0x0161, B:63:0x0165, B:64:0x0168, B:68:0x00f4, B:70:0x0102, B:72:0x010a, B:74:0x0115, B:79:0x004d, B:81:0x005a), top: B:5:0x0009, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012f A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:27:0x0064, B:29:0x006d, B:30:0x0075, B:32:0x007b, B:34:0x008b, B:36:0x00a0, B:40:0x00ae, B:42:0x00b2, B:44:0x00c2, B:46:0x00d7, B:48:0x00e3, B:51:0x0122, B:54:0x012f, B:56:0x013c, B:58:0x014a, B:59:0x0153, B:61:0x0161, B:63:0x0165, B:64:0x0168, B:68:0x00f4, B:70:0x0102, B:72:0x010a, B:74:0x0115, B:79:0x004d, B:81:0x005a), top: B:21:0x0046, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbjp.zza(android.content.Context):void");
    }

    public final boolean zzb() {
        return this.zzi;
    }

    public final boolean zzc() {
        return this.zzj;
    }

    public final Object zzd(final zzbji zzbjiVar) {
        if (!this.zzc.block(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS)) {
            synchronized (this.zzb) {
                try {
                    if (!this.zza) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } finally {
                }
            }
        }
        if (!this.zzd || this.zze == null || this.zzj) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null && !this.zzj) {
                }
                return zzbjiVar.zzf();
            }
        }
        if (zzbjiVar.zzm() != 2) {
            return (zzbjiVar.zzm() == 1 && this.zzh.has(zzbjiVar.zze())) ? zzbjiVar.zzc(this.zzh) : zzbjt.zza(new zzgwr() { // from class: com.google.android.gms.internal.ads.zzbjo
                @Override // com.google.android.gms.internal.ads.zzgwr
                public final /* synthetic */ Object zza() {
                    return zzbjp.this.zzf(zzbjiVar);
                }
            });
        }
        Bundle bundle = this.zzf;
        return bundle == null ? zzbjiVar.zzf() : zzbjiVar.zza(bundle);
    }

    public final Object zze(zzbji zzbjiVar) {
        return (this.zzd || this.zza) ? zzd(zzbjiVar) : zzbjiVar.zzf();
    }

    public final /* synthetic */ Object zzf(zzbji zzbjiVar) {
        return zzbjiVar.zzd(this.zze);
    }
}

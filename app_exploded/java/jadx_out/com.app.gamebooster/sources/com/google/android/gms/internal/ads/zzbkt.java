package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8560zI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbkt extends AbstractC8560zI {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private final List zzb = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlG)).split(","));
    private final zzbkw zzc;
    private final AbstractC8560zI zzd;
    private final zzebb zze;

    public zzbkt(zzbkw zzbkwVar, AbstractC8560zI abstractC8560zI, zzebb zzebbVar) {
        this.zzd = abstractC8560zI;
        this.zzc = zzbkwVar;
        this.zze = zzebbVar;
    }

    private final void zzb(String str) {
        com.google.android.gms.ads.nonagon.signalgeneration.zzv.zze(this.zze, null, "pact_action", new Pair("pe", str));
    }

    @Override // p000.AbstractC8560zI
    public final void extraCallback(String str, Bundle bundle) {
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            abstractC8560zI.extraCallback(str, bundle);
        }
    }

    @Override // p000.AbstractC8560zI
    public final Bundle extraCallbackWithResult(String str, Bundle bundle) {
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            return abstractC8560zI.extraCallbackWithResult(str, bundle);
        }
        return null;
    }

    @Override // p000.AbstractC8560zI
    public final void onActivityResized(int i, int i2, Bundle bundle) {
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            abstractC8560zI.onActivityResized(i, i2, bundle);
        }
    }

    @Override // p000.AbstractC8560zI
    public final void onMessageChannelReady(Bundle bundle) {
        this.zza.set(false);
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            abstractC8560zI.onMessageChannelReady(bundle);
        }
    }

    @Override // p000.AbstractC8560zI
    public final void onNavigationEvent(int i, Bundle bundle) {
        this.zza.set(false);
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            abstractC8560zI.onNavigationEvent(i, bundle);
        }
        zzbkw zzbkwVar = this.zzc;
        zzbkwVar.zzg(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        List list = this.zzb;
        if (list == null || !list.contains(String.valueOf(i))) {
            return;
        }
        zzbkwVar.zzc();
        zzb("pact_reqpmc");
    }

    @Override // p000.AbstractC8560zI
    public final void onPostMessage(String str, Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.zza.set(true);
                zzb("pact_con");
                this.zzc.zzd(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Message is not in JSON format: ", e);
        }
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            abstractC8560zI.onPostMessage(str, bundle);
        }
    }

    @Override // p000.AbstractC8560zI
    public final void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
        AbstractC8560zI abstractC8560zI = this.zzd;
        if (abstractC8560zI != null) {
            abstractC8560zI.onRelationshipValidationResult(i, uri, z, bundle);
        }
    }

    public final Boolean zza() {
        return Boolean.valueOf(this.zza.get());
    }
}

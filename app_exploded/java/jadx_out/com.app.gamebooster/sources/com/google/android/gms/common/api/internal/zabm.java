package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import io.sentry.android.core.AbstractC6925S;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zabm implements Runnable {
    final /* synthetic */ ConnectionResult zaa;
    final /* synthetic */ zabn zab;

    public zabm(zabn zabnVar, ConnectionResult connectionResult) {
        this.zaa = connectionResult;
        Objects.requireNonNull(zabnVar);
        this.zab = zabnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabn zabnVar = this.zab;
        zabk zabkVar = (zabk) zabnVar.zaa.zaC().get(zabnVar.zaf());
        if (zabkVar == null) {
            return;
        }
        if (!this.zaa.isSuccess()) {
            zabkVar.zac(this.zaa, null);
            return;
        }
        zabnVar.zag(true);
        if (zabnVar.zae().requiresSignIn()) {
            zabnVar.zad();
            return;
        }
        try {
            zabnVar.zae().getRemoteService(null, zabnVar.zae().getScopesForConnectionlessNonSignIn());
        } catch (SecurityException e) {
            AbstractC6925S.m30752i("GoogleApiManager", "Failed to get service from broker. ", e);
            this.zab.zae().disconnect("Failed to get service from broker.");
            zabkVar.zac(new ConnectionResult(10), null);
        }
    }
}

package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import p000.C1505Wh;
import p000.C1569Xh;
import p000.C1969bi;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AvailabilityException extends Exception {
    private final C1969bi zaa;

    public AvailabilityException(C1969bi c1969bi) {
        this.zaa = c1969bi;
    }

    public ConnectionResult getConnectionResult(GoogleApi<? extends Api.ApiOptions> googleApi) {
        C1969bi c1969bi = this.zaa;
        ApiKey<? extends Api.ApiOptions> apiKey = googleApi.getApiKey();
        Object obj = c1969bi.get(apiKey);
        String zaa = apiKey.zaa();
        Preconditions.checkArgument(obj != null, GD0.m2530l("The given API (", zaa, new StringBuilder(String.valueOf(zaa).length() + 58), ") was not part of the availability request."));
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) c1969bi.get(apiKey));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        C1969bi c1969bi = this.zaa;
        Iterator it = ((C1569Xh) c1969bi.keySet()).iterator();
        boolean z = true;
        while (true) {
            C1505Wh c1505Wh = (C1505Wh) it;
            if (!c1505Wh.hasNext()) {
                break;
            }
            ApiKey apiKey = (ApiKey) c1505Wh.next();
            ConnectionResult connectionResult = (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) c1969bi.get(apiKey));
            z &= !connectionResult.isSuccess();
            String zaa = apiKey.zaa();
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(MA2.m4657f(2, zaa) + valueOf.length());
            sb.append(zaa);
            sb.append(": ");
            sb.append(valueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }

    public ConnectionResult getConnectionResult(HasApiKey<? extends Api.ApiOptions> hasApiKey) {
        C1969bi c1969bi = this.zaa;
        ApiKey<? extends Api.ApiOptions> apiKey = hasApiKey.getApiKey();
        Object obj = c1969bi.get(apiKey);
        String zaa = apiKey.zaa();
        Preconditions.checkArgument(obj != null, GD0.m2530l("The given API (", zaa, new StringBuilder(String.valueOf(zaa).length() + 58), ") was not part of the availability request."));
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) c1969bi.get(apiKey));
    }
}

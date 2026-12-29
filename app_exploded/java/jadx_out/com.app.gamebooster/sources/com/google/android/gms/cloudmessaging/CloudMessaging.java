package com.google.android.gms.cloudmessaging;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CloudMessaging {
    private CloudMessaging() {
    }

    public static CloudMessagingClient getClient(Context context) {
        return new com.google.android.gms.internal.cloudmessaging.zzm(context);
    }
}

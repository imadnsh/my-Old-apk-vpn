package com.google.android.gms.internal.auth;

import com.adjust.sdk.Constants;
import com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse;
import io.sentry.android.core.AbstractC6925S;
import java.io.UnsupportedEncodingException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class zzbz extends FastSafeParcelableJsonResponse {
    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final byte[] toByteArray() {
        try {
            return toString().getBytes(Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            AbstractC6925S.m30752i("AUTH", "Error serializing object.", e);
            return null;
        }
    }
}

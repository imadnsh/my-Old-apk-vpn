package com.applovin.impl;

import com.ironsource.InterfaceC5284s1;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.internal.C5651d;
import com.vungle.ads.internal.protos.Sdk;

/* renamed from: com.applovin.impl.z7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC2873z7 {
    UNSPECIFIED(-1),
    RESOURCE_REJECTED(1),
    API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED(2),
    FAILED_TO_LOAD_RESOURCE(3),
    XML_PARSING(100),
    GENERAL_WRAPPER_ERROR(C5651d.f40912a),
    TIMED_OUT(Sdk.SDKError.Reason.MRAID_ERROR_VALUE),
    WRAPPER_LIMIT_REACHED(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE),
    NO_WRAPPER_RESPONSE(303),
    GENERAL_LINEAR_ERROR(400),
    NO_MEDIA_FILE_PROVIDED(InterfaceC5284s1.a.b.f37197b),
    MEDIA_FILE_TIMEOUT(402),
    MEDIA_FILE_ERROR(InterfaceC5284s1.a.b.f37200e),
    GENERAL_COMPANION_AD_ERROR(600),
    UNABLE_TO_FETCH_COMPANION_AD_RESOURCE(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION),
    CAN_NOT_FIND_COMPANION_AD_RESOURCE(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED);


    /* renamed from: a */
    private final int f26439a;

    EnumC2873z7(int i) {
        this.f26439a = i;
    }

    /* renamed from: b */
    public int m15878b() {
        return this.f26439a;
    }
}

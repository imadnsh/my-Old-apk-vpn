package com.iab.omid.library.vungle.adsession;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum ErrorType {
    GENERIC("generic"),
    VIDEO("video"),
    MEDIA(C5126m4.i.f35935L0);

    private final String errorType;

    ErrorType(String str) {
        this.errorType = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.errorType;
    }
}

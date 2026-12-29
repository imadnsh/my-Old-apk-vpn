package com.onesignal.common;

import com.onesignal.common.AndroidUtils;

/* renamed from: com.onesignal.common.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC5473a {

    /* renamed from: a */
    public static final /* synthetic */ int[] f38452a;

    static {
        int[] iArr = new int[AndroidUtils.EnumC5472a.values().length];
        try {
            iArr[AndroidUtils.EnumC5472a.DATA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AndroidUtils.EnumC5472a.HTTPS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AndroidUtils.EnumC5472a.HTTP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f38452a = iArr;
    }
}

package com.vungle.ads;

import com.safedk.android.internal.C5651d;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC7607lR;

@InterfaceC7607lR
@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m32050d2 = {"Lcom/vungle/ads/BannerAdSize;", "", "", "a", "Ljava/lang/String;", "getSizeName", "()Ljava/lang/String;", "sizeName", "", FutureC5932b.f41786b, "I", "getWidth", "()I", "width", "c", "getHeight", "height", "VUNGLE_MREC", "BANNER", "BANNER_SHORT", "BANNER_LEADERBOARD", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum BannerAdSize {
    VUNGLE_MREC("mrec", C5651d.f40912a, 250),
    BANNER("banner", Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50),
    BANNER_SHORT("banner_short", C5651d.f40912a, 50),
    BANNER_LEADERBOARD("banner_leaderboard", 728, 90);


    /* renamed from: a, reason: from kotlin metadata */
    public final String sizeName;

    /* renamed from: b, reason: from kotlin metadata */
    public final int width;

    /* renamed from: c, reason: from kotlin metadata */
    public final int height;

    BannerAdSize(String str, int i, int i2) {
        this.sizeName = str;
        this.width = i;
        this.height = i2;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getSizeName() {
        return this.sizeName;
    }

    public final int getWidth() {
        return this.width;
    }
}

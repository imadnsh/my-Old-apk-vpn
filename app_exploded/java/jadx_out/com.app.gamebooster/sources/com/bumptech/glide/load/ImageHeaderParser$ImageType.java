package com.bumptech.glide.load;

import p000.AbstractC11171gr0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);


    /* renamed from: a */
    public final boolean f26592a;

    ImageHeaderParser$ImageType(boolean z) {
        this.f26592a = z;
    }

    public boolean hasAlpha() {
        return this.f26592a;
    }

    public boolean isWebp() {
        int i = AbstractC11171gr0.f45872a[ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}

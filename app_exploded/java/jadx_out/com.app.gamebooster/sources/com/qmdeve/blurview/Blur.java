package com.qmdeve.blurview;

import android.graphics.Bitmap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface Blur {
    void blur(Bitmap bitmap, Bitmap bitmap2);

    boolean prepare(Bitmap bitmap, float f);

    void release();
}

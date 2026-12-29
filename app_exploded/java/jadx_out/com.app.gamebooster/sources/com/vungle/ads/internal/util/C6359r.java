package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.C5973j1;
import com.vungle.ads.internal.C6142n1;
import com.vungle.ads.internal.executor.C5940j;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.E12;
import p000.RunnableC11393iA2;

/* renamed from: com.vungle.ads.internal.util.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6359r {

    /* renamed from: b */
    public static final C6359r f42775b = new C6359r();

    /* renamed from: a */
    public Executor f42776a;

    /* renamed from: a */
    public final void m28554a(C5940j c5940j) {
        AbstractC10379bz0.m10865q(c5940j, "ioExecutor");
        this.f42776a = c5940j;
    }

    /* renamed from: a */
    public final void m28555a(String str, C6362u c6362u, C5973j1 c5973j1) {
        AbstractC10379bz0.m10865q(c5973j1, "onImageLoaded");
        if (this.f42776a == null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "ImageLoader not initialized.");
        } else if (str.length() == 0) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "the uri is required.");
        } else {
            Executor executor = this.f42776a;
            if (executor != null) {
                executor.execute(new RunnableC11393iA2(str, c6362u, c5973j1));
            }
        }
    }

    /* renamed from: a */
    public static final void m28553a(String str, C6362u c6362u, Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "$onImageLoaded");
        if (E12.m1735v0(str, "file://", false)) {
            String substring = str.substring(7);
            AbstractC10379bz0.m10864p(substring, "this as java.lang.String).substring(startIndex)");
            Bitmap m28533a = AbstractC6352k.m28533a(substring, c6362u);
            if (m28533a != null) {
                function1.invoke(m28533a);
            } else {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28589c(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "decode bitmap failed.");
            }
        }
    }

    /* renamed from: a */
    public static void m28552a(String str, C6142n1 c6142n1) {
        AbstractC10379bz0.m10865q(c6142n1, "onImageSizeLoaded");
        if (str.length() == 0 || !E12.m1735v0(str, "file://", false)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "the valid uri is required.");
            return;
        }
        String substring = str.substring(7);
        AbstractC10379bz0.m10864p(substring, "this as java.lang.String).substring(startIndex)");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(substring, options);
        c6142n1.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }
}

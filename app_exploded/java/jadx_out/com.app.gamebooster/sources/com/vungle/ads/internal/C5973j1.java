package com.vungle.ads.internal;

import android.graphics.Bitmap;
import android.os.Handler;
import android.widget.ImageView;
import com.vungle.ads.internal.util.AbstractC6340a0;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.j1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5973j1 extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ ImageView f41872a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5973j1(ImageView imageView) {
        super(1);
        this.f41872a = imageView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        AbstractC10379bz0.m10865q(bitmap, "it");
        ImageView imageView = this.f41872a;
        if (imageView != null) {
            Handler handler = AbstractC6340a0.f42746a;
            AbstractC6340a0.m28500a(new C5955i1(imageView, bitmap));
        }
        return Ti2.f14964a;
    }
}

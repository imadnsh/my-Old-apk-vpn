package com.vungle.ads.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.i1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5955i1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ ImageView f41831a;

    /* renamed from: b */
    public final /* synthetic */ Bitmap f41832b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5955i1(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.f41831a = imageView;
        this.f41832b = bitmap;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f41831a.setImageBitmap(this.f41832b);
        return Ti2.f14964a;
    }
}

package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import p000.InterfaceC0549IJ;

/* renamed from: com.bumptech.glide.load.data.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2921a implements InterfaceC0549IJ {

    /* renamed from: a */
    public final ParcelFileDescriptorRewinder$InternalRewinder f26594a;

    public C2921a(ParcelFileDescriptor parcelFileDescriptor) {
        this.f26594a = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: a */
    public final ParcelFileDescriptor m16011a() {
        return this.f26594a.rewind();
    }

    @Override // p000.InterfaceC0549IJ
    /* renamed from: b */
    public final void mo3443b() {
    }

    @Override // p000.InterfaceC0549IJ
    /* renamed from: d */
    public final Object mo3444d() {
        return this.f26594a.rewind();
    }
}

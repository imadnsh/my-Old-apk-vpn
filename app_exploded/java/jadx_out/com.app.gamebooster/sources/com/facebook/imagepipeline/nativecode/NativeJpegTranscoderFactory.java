package com.facebook.imagepipeline.nativecode;

import p000.AbstractC0225DO;
import p000.C10845er0;
import p000.InterfaceC7679mV;
import p000.InterfaceC9444Or0;
import p000.InterfaceC9498Pr0;
import p000.Y51;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NativeJpegTranscoderFactory implements InterfaceC9498Pr0 {

    /* renamed from: a */
    public final int f26742a;

    /* renamed from: b */
    public final boolean f26743b;

    /* renamed from: c */
    public final boolean f26744c;

    @InterfaceC7679mV
    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.f26742a = i;
        this.f26743b = z;
        this.f26744c = z2;
    }

    @Override // p000.InterfaceC9498Pr0
    @InterfaceC7679mV
    public InterfaceC9444Or0 createImageTranscoder(C10845er0 c10845er0, boolean z) {
        if (c10845er0 != AbstractC0225DO.f2634a) {
            return null;
        }
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.f26739a = z;
        nativeJpegTranscoder.f26740b = this.f26742a;
        nativeJpegTranscoder.f26741c = this.f26743b;
        if (this.f26744c) {
            Y51.m8437v();
        }
        return nativeJpegTranscoder;
    }
}

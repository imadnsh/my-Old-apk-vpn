package com.facebook.animated.gif;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p000.AbstractC10075a61;
import p000.C10192ar0;
import p000.C8314vc;
import p000.InterfaceC7679mV;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class GifImage {

    /* renamed from: b */
    public static volatile boolean f26663b;

    /* renamed from: a */
    public Bitmap.Config f26664a = null;

    @InterfaceC7679mV
    private long mNativeContext;

    @InterfaceC7679mV
    public GifImage() {
    }

    /* renamed from: a */
    public static GifImage m16097a(ByteBuffer byteBuffer, C10192ar0 c10192ar0) {
        m16099c();
        byteBuffer.rewind();
        c10192ar0.getClass();
        GifImage nativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer, Integer.MAX_VALUE, false);
        nativeCreateFromDirectByteBuffer.f26664a = c10192ar0.f21547b;
        return nativeCreateFromDirectByteBuffer;
    }

    /* renamed from: b */
    public static GifImage m16098b(long j, int i, C10192ar0 c10192ar0) {
        m16099c();
        if (!(j != 0)) {
            throw new IllegalArgumentException();
        }
        c10192ar0.getClass();
        GifImage nativeCreateFromNativeMemory = nativeCreateFromNativeMemory(j, i, Integer.MAX_VALUE, false);
        nativeCreateFromNativeMemory.f26664a = c10192ar0.f21547b;
        return nativeCreateFromNativeMemory;
    }

    /* renamed from: c */
    public static synchronized void m16099c() {
        synchronized (GifImage.class) {
            if (!f26663b) {
                f26663b = true;
                AbstractC10075a61.m9192o0("gifimage");
            }
        }
    }

    @InterfaceC7679mV
    private static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer, int i, boolean z);

    @InterfaceC7679mV
    private static native GifImage nativeCreateFromFileDescriptor(int i, int i2, boolean z);

    @InterfaceC7679mV
    private static native GifImage nativeCreateFromNativeMemory(long j, int i, int i2, boolean z);

    @InterfaceC7679mV
    private native void nativeDispose();

    @InterfaceC7679mV
    private native void nativeFinalize();

    @InterfaceC7679mV
    private native int nativeGetDuration();

    @InterfaceC7679mV
    private native GifFrame nativeGetFrame(int i);

    @InterfaceC7679mV
    private native int nativeGetFrameCount();

    @InterfaceC7679mV
    private native int[] nativeGetFrameDurations();

    @InterfaceC7679mV
    private native int nativeGetHeight();

    @InterfaceC7679mV
    private native int nativeGetLoopCount();

    @InterfaceC7679mV
    private native int nativeGetSizeInBytes();

    @InterfaceC7679mV
    private native int nativeGetWidth();

    @InterfaceC7679mV
    private native boolean nativeIsAnimated();

    /* renamed from: d */
    public final GifFrame m16100d(int i) {
        return nativeGetFrame(i);
    }

    /* renamed from: e */
    public final int m16101e() {
        return nativeGetFrameCount();
    }

    /* renamed from: f */
    public final int[] m16102f() {
        return nativeGetFrameDurations();
    }

    public final void finalize() {
        nativeFinalize();
    }

    /* renamed from: g */
    public final C8314vc m16103g(int i) {
        GifFrame nativeGetFrame = nativeGetFrame(i);
        try {
            int m16094e = nativeGetFrame.m16094e();
            int m16095f = nativeGetFrame.m16095f();
            int m16093d = nativeGetFrame.m16093d();
            int m16092c = nativeGetFrame.m16092c();
            int m16091b = nativeGetFrame.m16091b();
            int i2 = 1;
            if (m16091b != 0 && m16091b != 1) {
                int i3 = 2;
                if (m16091b != 2) {
                    i3 = 3;
                    if (m16091b == 3) {
                    }
                }
                i2 = i3;
            }
            C8314vc c8314vc = new C8314vc();
            c8314vc.f59194a = m16094e;
            c8314vc.f59195b = m16095f;
            c8314vc.f59196c = m16093d;
            c8314vc.f59197d = m16092c;
            c8314vc.f59198e = i2;
            return c8314vc;
        } finally {
            nativeGetFrame.m16090a();
        }
    }

    /* renamed from: h */
    public final int m16104h() {
        return nativeGetHeight();
    }

    /* renamed from: i */
    public final int m16105i() {
        int nativeGetLoopCount = nativeGetLoopCount();
        if (nativeGetLoopCount == -1) {
            return 1;
        }
        if (nativeGetLoopCount != 0) {
            return nativeGetLoopCount + 1;
        }
        return 0;
    }

    /* renamed from: j */
    public final int m16106j() {
        return nativeGetSizeInBytes();
    }

    /* renamed from: k */
    public final int m16107k() {
        return nativeGetWidth();
    }

    @InterfaceC7679mV
    public GifImage(long j) {
        this.mNativeContext = j;
    }
}

package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.safedk.android.internal.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5654g extends OutputStream implements InterfaceC5650c {

    /* renamed from: a */
    private static final String f41045a = "SafeDKOutputStream";

    /* renamed from: b */
    private String f41046b;

    /* renamed from: c */
    private OutputStream f41047c;

    /* renamed from: d */
    private String f41048d;

    /* renamed from: e */
    private ByteArrayOutputStream f41049e = new ByteArrayOutputStream();

    /* renamed from: f */
    private InterfaceC5650c f41050f = this;

    public C5654g(String str, String str2, OutputStream outputStream) {
        this.f41046b = str;
        this.f41048d = str2;
        this.f41047c = outputStream;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.f41047c.write(i);
        if (i >= 0) {
            try {
                this.f41049e.write(i);
            } catch (Throwable th) {
                try {
                    Logger.m26790e(f41045a, th.getMessage());
                } catch (Throwable th2) {
                }
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] b) throws IOException {
        this.f41047c.write(b);
        m26747a(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] b, int off, int len) throws IOException {
        this.f41047c.write(b, off, len);
        m26747a(b, off, len);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        byte[] bArr;
        this.f41047c.close();
        if (CreativeInfoManager.m25904a(this.f41046b, AdNetworkConfiguration.SHOULD_ADD_BYTE_ARRAY_AS_PARAM_ON_AD_FETCHED, false)) {
            bArr = this.f41049e.toByteArray();
        } else {
            bArr = null;
        }
        String byteArrayOutputStream = this.f41049e.toString();
        Logger.m26788d(f41045a, "closing output stream");
        this.f41050f.mo26679a(this.f41046b, this.f41048d, byteArrayOutputStream, bArr);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f41047c.flush();
    }

    /* renamed from: a */
    private void m26747a(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            try {
                this.f41049e.write(bArr, i, i2);
            } catch (Throwable th) {
                try {
                    Logger.m26790e(f41045a, th.getMessage());
                } catch (Throwable th2) {
                }
            }
        }
    }

    /* renamed from: a */
    public void m26748a(InterfaceC5650c interfaceC5650c) {
        this.f41050f = interfaceC5650c;
    }

    @Override // com.safedk.android.internal.InterfaceC5650c
    /* renamed from: a */
    public void mo26679a(String str, String str2, String str3, byte[] bArr) {
        Logger.m26788d(f41045a, "onStreamClose ", this, " sdkPackageName: ", str);
        CreativeInfoManager.m25896a(str, str2, str3, bArr);
    }
}

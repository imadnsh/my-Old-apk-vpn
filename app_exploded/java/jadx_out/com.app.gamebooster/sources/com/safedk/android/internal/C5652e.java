package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.safedk.android.internal.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5652e extends FileOutputStream implements InterfaceC5650c {

    /* renamed from: a */
    private static String f41031a = "SafeDKFileOutputStream";

    /* renamed from: b */
    private C5654g f41032b;

    public C5652e(String str, String str2, FileOutputStream fileOutputStream) throws FileNotFoundException {
        super(str2);
        this.f41032b = new C5654g(str, str2, fileOutputStream);
        this.f41032b.m26748a(this);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        this.f41032b.write(i);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(@NonNull byte[] b) throws IOException {
        this.f41032b.write(b);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(@NonNull byte[] b, int off, int len) throws IOException {
        this.f41032b.write(b, off, len);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f41032b.close();
    }

    @Override // com.safedk.android.internal.InterfaceC5650c
    /* renamed from: a */
    public void mo26679a(String str, String str2, String str3, byte[] bArr) {
        Logger.m26788d(f41031a, "onStreamClose ", this, " sdkPackageName: ", str, ", url: ", str2);
        CreativeInfoManager.m25914b(str, str2, str3);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f41032b.flush();
    }
}

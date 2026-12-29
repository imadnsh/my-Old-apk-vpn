package io.sentry.instrumentation.file;

import io.sentry.AbstractC6855S1;
import io.sentry.InterfaceC7262p0;
import io.sentry.android.core.C6954g;
import io.sentry.util.AbstractC7395k;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.util.concurrent.atomic.AtomicInteger;
import p000.IN0;
import p000.ZU0;

/* renamed from: io.sentry.instrumentation.file.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7206d extends FileInputStream {

    /* renamed from: a */
    public final FileInputStream f48795a;

    /* renamed from: b */
    public final ZU0 f48796b;

    public C7206d(File file) {
        this(m31135c(null, file));
    }

    /* renamed from: c */
    public static C7204b m31135c(FileInputStream fileInputStream, File file) {
        InterfaceC7262p0 mo30562l = AbstractC7395k.f49425a ? AbstractC6855S1.m30601d().mo30562l() : AbstractC6855S1.m30601d().mo30553c();
        InterfaceC7262p0 mo31079i = mo30562l != null ? mo30562l.mo31079i("file.read") : null;
        if (fileInputStream == null) {
            fileInputStream = new FileInputStream(file);
        }
        return new C7204b(file, mo31079i, fileInputStream, AbstractC6855S1.m30601d().mo30560j());
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48796b.m8976d(this.f48795a);
        super.close();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int read() {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f48796b.m8983l(new C6954g(6, this, atomicInteger));
        return atomicInteger.get();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final long skip(long j) {
        return ((Long) this.f48796b.m8983l(new IN0(this, j))).longValue();
    }

    public C7206d(C7204b c7204b, FileDescriptor fileDescriptor) {
        super(fileDescriptor);
        this.f48796b = new ZU0(c7204b.f48787b, c7204b.f48786a, c7204b.f48788c);
        this.f48795a = (FileInputStream) c7204b.f48789d;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return ((Integer) this.f48796b.m8983l(new C6954g(5, this, bArr))).intValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7206d(io.sentry.instrumentation.file.C7204b r5) {
        /*
            r4 = this;
            java.io.Closeable r0 = r5.f48789d
            java.io.FileInputStream r0 = (java.io.FileInputStream) r0
            java.io.FileDescriptor r1 = r0.getFD()     // Catch: java.io.IOException -> L1b
            r4.<init>(r1)
            ZU0 r1 = new ZU0
            io.sentry.p0 r2 = r5.f48787b
            java.io.File r3 = r5.f48786a
            io.sentry.U2 r5 = r5.f48788c
            r1.<init>(r2, r3, r5)
            r4.f48796b = r1
            r4.f48795a = r0
            return
        L1b:
            java.io.FileNotFoundException r5 = new java.io.FileNotFoundException
            java.lang.String r0 = "No file descriptor"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.instrumentation.file.C7206d.<init>(io.sentry.instrumentation.file.b):void");
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        return ((Integer) this.f48796b.m8983l(new C7205c(this, bArr, i, i2, 0))).intValue();
    }
}

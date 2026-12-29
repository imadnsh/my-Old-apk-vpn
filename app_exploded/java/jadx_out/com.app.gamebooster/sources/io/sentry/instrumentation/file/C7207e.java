package io.sentry.instrumentation.file;

import io.sentry.AbstractC6855S1;
import io.sentry.InterfaceC7262p0;
import io.sentry.android.core.C6954g;
import io.sentry.util.AbstractC7395k;
import java.io.File;
import java.io.FileOutputStream;
import p000.C10338bl1;
import p000.ZU0;

/* renamed from: io.sentry.instrumentation.file.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7207e extends FileOutputStream {

    /* renamed from: a */
    public final FileOutputStream f48797a;

    /* renamed from: b */
    public final ZU0 f48798b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7207e(io.sentry.instrumentation.file.C7204b r5) {
        /*
            r4 = this;
            java.io.Closeable r0 = r5.f48789d
            java.io.FileOutputStream r0 = (java.io.FileOutputStream) r0
            java.io.FileDescriptor r1 = r0.getFD()     // Catch: java.io.IOException -> L1b
            r4.<init>(r1)
            ZU0 r1 = new ZU0
            io.sentry.p0 r2 = r5.f48787b
            java.io.File r3 = r5.f48786a
            io.sentry.U2 r5 = r5.f48788c
            r1.<init>(r2, r3, r5)
            r4.f48798b = r1
            r4.f48797a = r0
            return
        L1b:
            java.io.FileNotFoundException r5 = new java.io.FileNotFoundException
            java.lang.String r0 = "No file descriptor"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.instrumentation.file.C7207e.<init>(io.sentry.instrumentation.file.b):void");
    }

    /* renamed from: c */
    public static C7204b m31136c(File file, FileOutputStream fileOutputStream, boolean z) {
        InterfaceC7262p0 mo30562l = AbstractC7395k.f49425a ? AbstractC6855S1.m30601d().mo30562l() : AbstractC6855S1.m30601d().mo30553c();
        InterfaceC7262p0 mo31079i = mo30562l != null ? mo30562l.mo31079i("file.write") : null;
        if (fileOutputStream == null) {
            fileOutputStream = new FileOutputStream(file, z);
        }
        return new C7204b(file, mo31079i, fileOutputStream, AbstractC6855S1.m30601d().mo30560j());
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48798b.m8976d(this.f48797a);
        super.close();
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public final void write(int i) {
        this.f48798b.m8983l(new C10338bl1(this, i, 4));
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f48798b.m8983l(new C6954g(7, this, bArr));
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.f48798b.m8983l(new C7205c(this, bArr, i, i2, 1));
    }
}

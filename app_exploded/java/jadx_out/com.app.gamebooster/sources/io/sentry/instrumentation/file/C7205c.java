package io.sentry.instrumentation.file;

import java.io.Closeable;
import java.io.FileOutputStream;

/* renamed from: io.sentry.instrumentation.file.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C7205c implements InterfaceC7203a {

    /* renamed from: a */
    public final /* synthetic */ int f48790a;

    /* renamed from: b */
    public final /* synthetic */ byte[] f48791b;

    /* renamed from: c */
    public final /* synthetic */ int f48792c;

    /* renamed from: d */
    public final /* synthetic */ int f48793d;

    /* renamed from: e */
    public final /* synthetic */ Closeable f48794e;

    public /* synthetic */ C7205c(Closeable closeable, byte[] bArr, int i, int i2, int i3) {
        this.f48790a = i3;
        this.f48794e = closeable;
        this.f48791b = bArr;
        this.f48792c = i;
        this.f48793d = i2;
    }

    @Override // io.sentry.instrumentation.file.InterfaceC7203a
    public final Object call() {
        switch (this.f48790a) {
            case 0:
                C7206d c7206d = (C7206d) this.f48794e;
                return Integer.valueOf(c7206d.f48795a.read(this.f48791b, this.f48792c, this.f48793d));
            default:
                FileOutputStream fileOutputStream = ((C7207e) this.f48794e).f48797a;
                byte[] bArr = this.f48791b;
                int i = this.f48792c;
                int i2 = this.f48793d;
                fileOutputStream.write(bArr, i, i2);
                return Integer.valueOf(i2);
        }
    }
}

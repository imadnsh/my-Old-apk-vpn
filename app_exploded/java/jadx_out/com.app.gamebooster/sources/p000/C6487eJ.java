package p000;

import java.io.Closeable;
import javax.inject.Provider;

/* renamed from: eJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6487eJ implements Closeable {

    /* renamed from: a */
    public Provider f44007a;

    /* renamed from: b */
    public C0332F4 f44008b;

    /* renamed from: c */
    public Provider f44009c;

    /* renamed from: d */
    public C13132sr2 f44010d;

    /* renamed from: e */
    public Provider f44011e;

    /* renamed from: f */
    public Provider f44012f;

    /* renamed from: g */
    public Provider f44013g;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((H20) this.f44012f.get()).close();
    }
}

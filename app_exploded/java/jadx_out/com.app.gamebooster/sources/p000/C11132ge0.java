package p000;

import android.content.Context;

/* renamed from: ge0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11132ge0 implements InterfaceC13820x32 {

    /* renamed from: a */
    public final Context f45718a;

    /* renamed from: b */
    public final String f45719b;

    /* renamed from: c */
    public final CK0 f45720c;

    /* renamed from: d */
    public final boolean f45721d;

    /* renamed from: e */
    public final boolean f45722e;

    /* renamed from: f */
    public final C13497v42 f45723f;

    /* renamed from: g */
    public boolean f45724g;

    public C11132ge0(Context context, String str, CK0 ck0, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(ck0, "callback");
        this.f45718a = context;
        this.f45719b = str;
        this.f45720c = ck0;
        this.f45721d = z;
        this.f45722e = z2;
        this.f45723f = AbstractC13019s81.m34078U(new C7684ma(this, 10));
    }

    @Override // p000.InterfaceC13820x32
    /* renamed from: U */
    public final InterfaceC13494v32 mo29804U() {
        return ((C10969fe0) this.f45723f.getValue()).m29494c(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C13497v42 c13497v42 = this.f45723f;
        if (c13497v42.isInitialized()) {
            ((C10969fe0) c13497v42.getValue()).close();
        }
    }

    @Override // p000.InterfaceC13820x32
    public final void setWriteAheadLoggingEnabled(boolean z) {
        C13497v42 c13497v42 = this.f45723f;
        if (c13497v42.isInitialized()) {
            C10969fe0 c10969fe0 = (C10969fe0) c13497v42.getValue();
            AbstractC10379bz0.m10865q(c10969fe0, "sQLiteOpenHelper");
            c10969fe0.setWriteAheadLoggingEnabled(z);
        }
        this.f45724g = z;
    }
}

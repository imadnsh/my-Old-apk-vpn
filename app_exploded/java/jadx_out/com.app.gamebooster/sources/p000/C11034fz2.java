package p000;

import android.content.Context;
import android.content.res.Resources;
import java.io.InputStream;

/* renamed from: fz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11034fz2 implements W01, InterfaceC1687ZT {

    /* renamed from: b */
    public static final C11034fz2 f45324b = new C11034fz2();

    /* renamed from: a */
    public Context f45325a;

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8587zi(this.f45325a, this);
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: a */
    public Class mo454a() {
        return InputStream.class;
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: b */
    public void mo455b(Object obj) {
        ((InputStream) obj).close();
    }

    @Override // p000.InterfaceC1687ZT
    /* renamed from: c */
    public Object mo456c(int i, Resources.Theme theme, Resources resources) {
        return resources.openRawResource(i);
    }
}

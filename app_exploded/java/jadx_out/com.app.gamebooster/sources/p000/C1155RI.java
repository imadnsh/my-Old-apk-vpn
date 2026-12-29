package p000;

import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;

/* renamed from: RI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1155RI {

    /* renamed from: a */
    public final Object f13021a = new Object();

    /* renamed from: b */
    public final InterfaceC11482im0 f13022b;

    /* renamed from: c */
    public final BinderC0347FI f13023c;

    /* renamed from: d */
    public final ComponentName f13024d;

    public C1155RI(InterfaceC11482im0 interfaceC11482im0, BinderC0347FI binderC0347FI, ComponentName componentName) {
        this.f13022b = interfaceC11482im0;
        this.f13023c = binderC0347FI;
        this.f13024d = componentName;
    }

    /* renamed from: a */
    public final boolean m6323a(Uri uri, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        try {
            return ((C11156gm0) this.f13022b).m29831f(this.f13023c, uri, bundle, arrayList);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public final void m6324b(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.f13021a) {
            try {
                try {
                    ((C11156gm0) this.f13022b).m29833h(this.f13023c, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

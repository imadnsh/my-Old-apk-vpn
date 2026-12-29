package p000;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class GQ0 implements InterfaceC8493yJ {

    /* renamed from: a */
    public final boolean f4969a;

    /* renamed from: b */
    public final Uri f4970b;

    /* renamed from: c */
    public final ContentResolver f4971c;

    /* renamed from: d */
    public Object f4972d;

    public GQ0(ContentResolver contentResolver, Uri uri, boolean z) {
        this.f4971c = contentResolver;
        this.f4970b = uri;
        this.f4969a = z;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        Object obj = this.f4972d;
        if (obj != null) {
            try {
                mo2597c(obj);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public abstract void mo2597c(Object obj);

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        try {
            Object mo2598f = mo2598f(this.f4971c, this.f4970b);
            this.f4972d = mo2598f;
            interfaceC8429xJ.mo4095f(mo2598f);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            interfaceC8429xJ.mo4094c(e);
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        return 1;
    }

    /* renamed from: f */
    public abstract Object mo2598f(ContentResolver contentResolver, Uri uri);
}

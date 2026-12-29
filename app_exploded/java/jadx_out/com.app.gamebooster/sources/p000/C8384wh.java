package p000;

import android.content.Context;
import android.os.StrictMode;
import com.ironsource.C5126m4;
import java.io.File;

/* renamed from: wh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8384wh extends AbstractC13237tX1 implements InterfaceC10751eE1 {

    /* renamed from: a */
    public final int f59876a;

    /* renamed from: b */
    public C2019cU f59877b;

    public C8384wh(Context context, int i) {
        this.f59876a = i;
        this.f59877b = new C2019cU(new File(context.getApplicationInfo().nativeLibraryDir), i);
    }

    @Override // p000.InterfaceC10751eE1
    /* renamed from: a */
    public final AbstractC13237tX1 mo4173a(Context context) {
        this.f59877b = new C2019cU(new File(context.getApplicationInfo().nativeLibraryDir), this.f59876a | 1);
        return this;
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: b */
    public final String mo4174b() {
        return "ApplicationSoSource";
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: c */
    public final int mo4175c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return this.f59877b.mo4175c(str, i, threadPolicy);
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: d */
    public final void mo3307d(int i) {
        this.f59877b.getClass();
    }

    @Override // p000.AbstractC13237tX1
    public final String toString() {
        return "ApplicationSoSource[" + this.f59877b.toString() + C5126m4.j.f36039e;
    }
}

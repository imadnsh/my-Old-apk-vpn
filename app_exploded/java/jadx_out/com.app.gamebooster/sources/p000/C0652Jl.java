package p000;

import com.facebook.soloader.AbstractC2950e;
import com.facebook.soloader.C2948c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: Jl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0652Jl extends AbstractC2950e {

    /* renamed from: a */
    public final /* synthetic */ C0723Kl f7384a;

    public C0652Jl(C0723Kl c0723Kl) {
        this.f7384a = c0723Kl;
    }

    @Override // com.facebook.soloader.AbstractC2950e
    /* renamed from: e */
    public final Gj2[] mo3885e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f7384a.f8180e.iterator();
        while (it.hasNext()) {
            C12028m50 c12028m50 = (C12028m50) it.next();
            c12028m50.getClass();
            C2948c c2948c = new C2948c(c12028m50, c12028m50);
            try {
                C11865l50[] c11865l50Arr = c2948c.f26881a;
                if (c11865l50Arr == null) {
                    c11865l50Arr = c2948c.m16287h();
                    c2948c.f26881a = c11865l50Arr;
                }
                arrayList.addAll(Arrays.asList(c11865l50Arr));
                c2948c.close();
            } catch (Throwable th) {
                try {
                    c2948c.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return (Gj2[]) arrayList.toArray(new Gj2[arrayList.size()]);
    }

    @Override // com.facebook.soloader.AbstractC2950e
    /* renamed from: g */
    public final void mo3886g(File file) {
        Iterator it = this.f7384a.f8180e.iterator();
        while (it.hasNext()) {
            C12028m50 c12028m50 = (C12028m50) it.next();
            c12028m50.getClass();
            C2948c c2948c = new C2948c(c12028m50, c12028m50);
            try {
                c2948c.mo3886g(file);
                c2948c.close();
            } catch (Throwable th) {
                try {
                    c2948c.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }
}

package p000;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: tZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13240tZ0 {

    /* renamed from: a */
    public final Runnable f57805a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f57806b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final HashMap f57807c = new HashMap();

    public C13240tZ0(Runnable runnable) {
        this.f57805a = runnable;
    }

    /* renamed from: a */
    public final boolean m34652a(MenuItem menuItem) {
        Iterator it = this.f57806b.iterator();
        while (it.hasNext()) {
            if (((C10966fd0) ((JZ0) it.next())).f45081a.m9888p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m34653b(JZ0 jz0) {
        this.f57806b.remove(jz0);
        C13077sZ0 c13077sZ0 = (C13077sZ0) this.f57807c.remove(jz0);
        if (c13077sZ0 != null) {
            c13077sZ0.f57056a.mo3079b(c13077sZ0.f57057b);
            c13077sZ0.f57057b = null;
        }
        this.f57805a.run();
    }
}

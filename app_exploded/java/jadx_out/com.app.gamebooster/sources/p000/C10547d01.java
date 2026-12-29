package p000;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* renamed from: d01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10547d01 {

    /* renamed from: a */
    public final C9568Qz0 f42971a;

    /* renamed from: b */
    public final C7948qH f42972b;

    /* renamed from: c */
    public final HashMap f42973c;

    public C10547d01(Context context, C7948qH c7948qH) {
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        c9568Qz0.f12838b = null;
        c9568Qz0.f12837a = context;
        this.f42973c = new HashMap();
        this.f42971a = c9568Qz0;
        this.f42972b = c7948qH;
    }

    /* renamed from: a */
    public final synchronized InterfaceC13419ue2 m28631a(String str) {
        if (this.f42973c.containsKey(str)) {
            return (InterfaceC13419ue2) this.f42973c.get(str);
        }
        CctBackendFactory m6142l = this.f42971a.m6142l(str);
        if (m6142l == null) {
            return null;
        }
        C7948qH c7948qH = this.f42972b;
        InterfaceC13419ue2 create = m6142l.create(new C0722Kk(c7948qH.f55421a, c7948qH.f55422b, c7948qH.f55423c, str));
        this.f42973c.put(str, create);
        return create;
    }
}

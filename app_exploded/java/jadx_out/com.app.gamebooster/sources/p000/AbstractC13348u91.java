package p000;

import expo.modules.kotlin.exception.NullArgumentException;

/* renamed from: u91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC13348u91 implements InterfaceC11955lg2 {
    @Override // p000.InterfaceC11955lg2
    /* renamed from: a */
    public final Object mo1262a(Object obj, C6709hg c6709hg, boolean z) {
        if (obj != null) {
            return mo179d(obj, c6709hg, z);
        }
        throw new NullArgumentException();
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: b */
    public boolean mo57b() {
        return true;
    }

    /* renamed from: d */
    public abstract Object mo179d(Object obj, C6709hg c6709hg, boolean z);
}

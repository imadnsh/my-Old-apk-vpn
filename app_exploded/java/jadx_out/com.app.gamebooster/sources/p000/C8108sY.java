package p000;

import com.facebook.common.file.FileUtils$CreateDirectoryException;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* renamed from: sY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8108sY implements InterfaceC8573zU {

    /* renamed from: a */
    public final int f57047a;

    /* renamed from: b */
    public final InterfaceC12024m32 f57048b;

    /* renamed from: c */
    public final String f57049c;

    /* renamed from: d */
    public final U81 f57050d;

    /* renamed from: e */
    public volatile C9568Qz0 f57051e;

    public C8108sY(int i, C6762iU c6762iU, String str, U81 u81) {
        this.f57047a = i;
        this.f57050d = u81;
        this.f57048b = c6762iU;
        this.f57049c = str;
        Object obj = null;
        this.f57051e = new C9568Qz0(false, obj, obj);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: a */
    public final void mo6355a() {
        try {
            m34265i().mo6355a();
        } catch (IOException e) {
            AbstractC13498v50.m35060f(C8108sY.class, "purgeUnexpectedResources", e);
        }
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: b */
    public final C0495HS mo6356b(Object obj, String str) {
        return m34265i().mo6356b(obj, str);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: c */
    public final P60 mo6357c(String str, C13231tU1 c13231tU1) {
        return m34265i().mo6357c(str, c13231tU1);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: d */
    public final boolean mo6358d(String str, C13231tU1 c13231tU1) {
        return m34265i().mo6358d(str, c13231tU1);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: e */
    public final long mo6359e(C1025PN c1025pn) {
        return m34265i().mo6359e(c1025pn);
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: f */
    public final Collection mo6360f() {
        return m34265i().mo6360f();
    }

    @Override // p000.InterfaceC8573zU
    /* renamed from: g */
    public final void mo6361g() {
        m34265i().mo6361g();
    }

    /* renamed from: h */
    public final void m34264h() {
        File file = new File((File) this.f57048b.get(), this.f57049c);
        try {
            H02.m2907F(file);
            String absolutePath = file.getAbsolutePath();
            if (AbstractC13498v50.f58836a.m7861m(3)) {
                W81.m7858n(3, C8108sY.class.getSimpleName(), "Created cache directory " + absolutePath);
            }
            this.f57051e = new C9568Qz0(false, file, new C1160RN(file, this.f57047a, this.f57050d));
        } catch (FileUtils$CreateDirectoryException e) {
            this.f57050d.getClass();
            throw e;
        }
    }

    /* renamed from: i */
    public final synchronized InterfaceC8573zU m34265i() {
        InterfaceC8573zU interfaceC8573zU;
        File file;
        C9568Qz0 c9568Qz0 = this.f57051e;
        if (((InterfaceC8573zU) c9568Qz0.f12837a) == null || (file = (File) c9568Qz0.f12838b) == null || !file.exists()) {
            if (((InterfaceC8573zU) this.f57051e.f12837a) != null && ((File) this.f57051e.f12838b) != null) {
                IK1.m3473V((File) this.f57051e.f12838b);
            }
            m34264h();
        }
        interfaceC8573zU = (InterfaceC8573zU) this.f57051e.f12837a;
        interfaceC8573zU.getClass();
        return interfaceC8573zU;
    }

    @Override // p000.InterfaceC8573zU
    public final boolean isExternal() {
        try {
            return m34265i().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC8573zU
    public final long remove(String str) {
        return m34265i().remove(str);
    }
}

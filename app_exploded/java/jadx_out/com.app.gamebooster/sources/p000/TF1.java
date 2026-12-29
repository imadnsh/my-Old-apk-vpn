package p000;

import com.google.gson.JsonIOException;
import java.lang.reflect.Field;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TF1 extends SF1 {

    /* renamed from: b */
    public final InterfaceC9469Pc1 f14600b;

    public TF1(InterfaceC9469Pc1 interfaceC9469Pc1, UF1 uf1) {
        super(uf1);
        this.f14600b = interfaceC9469Pc1;
    }

    @Override // p000.SF1
    /* renamed from: a */
    public final Object mo6672a() {
        return this.f14600b.mo5470w();
    }

    @Override // p000.SF1
    /* renamed from: b */
    public final Object mo6673b(Object obj) {
        return obj;
    }

    @Override // p000.SF1
    /* renamed from: c */
    public final void mo6674c(Object obj, C12541pC0 c12541pC0, RF1 rf1) {
        Field field = rf1.f12971b;
        Object read = rf1.f12975f.read(c12541pC0);
        if (read == null && rf1.f12976g) {
            return;
        }
        if (rf1.f12977h) {
            throw new JsonIOException(AbstractC8323vk.m35202m("Cannot set value of 'static final' ", NF1.m4911d(field, false)));
        }
        field.set(obj, read);
    }
}

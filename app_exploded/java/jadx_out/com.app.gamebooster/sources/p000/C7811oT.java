package p000;

import java.util.Collections;
import java.util.List;

/* renamed from: oT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7811oT extends AbstractC9042Hf0 implements InterfaceC10220b01 {
    /* renamed from: b */
    public final void m32999b(Iterable iterable) {
        copyOnWrite();
        C7891pT.m33227e((C7891pT) this.instance, iterable);
    }

    /* renamed from: c */
    public final void m33000c() {
        copyOnWrite();
        C7891pT.m33228f((C7891pT) this.instance);
    }

    /* renamed from: d */
    public final List m33001d() {
        return Collections.unmodifiableList(((C7891pT) this.instance).m33231g());
    }
}

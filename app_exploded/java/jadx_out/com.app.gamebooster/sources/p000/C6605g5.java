package p000;

import java.util.Collections;
import java.util.Map;

/* renamed from: g5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6605g5 extends AbstractC9042Hf0 implements InterfaceC10220b01 {
    /* renamed from: b */
    public final Map m29687b() {
        return Collections.unmodifiableMap(((C6736i5) this.instance).m30188l());
    }

    /* renamed from: c */
    public final String m29688c() {
        return ((C6736i5) this.instance).m30189m();
    }

    /* renamed from: d */
    public final void m29689d(Map map) {
        copyOnWrite();
        C6736i5.m30183h((C6736i5) this.instance).putAll(map);
    }

    /* renamed from: e */
    public final void m29690e(EnumC6473e5 enumC6473e5) {
        copyOnWrite();
        C6736i5.m30181f((C6736i5) this.instance, enumC6473e5);
    }

    /* renamed from: f */
    public final void m29691f(AbstractC8264us abstractC8264us) {
        copyOnWrite();
        C6736i5.m30180e((C6736i5) this.instance, abstractC8264us);
    }

    /* renamed from: g */
    public final void m29692g(AbstractC8264us abstractC8264us) {
        copyOnWrite();
        C6736i5.m30186k((C6736i5) this.instance, abstractC8264us);
    }

    /* renamed from: h */
    public final void m29693h(String str) {
        copyOnWrite();
        C6736i5.m30182g((C6736i5) this.instance, str);
    }

    /* renamed from: i */
    public final void m29694i(MY0 my0) {
        copyOnWrite();
        C6736i5.m30184i((C6736i5) this.instance, my0);
    }

    /* renamed from: j */
    public final void m29695j(String str) {
        copyOnWrite();
        C6736i5.m30185j((C6736i5) this.instance, str);
    }
}

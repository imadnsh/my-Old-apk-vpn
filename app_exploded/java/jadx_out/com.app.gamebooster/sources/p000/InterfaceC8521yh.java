package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: yh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC8521yh {
    /* renamed from: c */
    void mo239c(int i, int i2, int i3);

    /* renamed from: d */
    void mo240d(int i, int i2);

    /* renamed from: e */
    default void mo241e(Object obj, Function2 function2) {
        function2.invoke(mo243h(), obj);
    }

    /* renamed from: f */
    void mo242f(int i, Object obj);

    /* renamed from: g */
    default void mo35496g() {
    }

    /* renamed from: h */
    Object mo243h();

    /* renamed from: m */
    void mo247m(int i, Object obj);

    /* renamed from: n */
    void mo248n(Object obj);

    /* renamed from: o */
    default void mo249o() {
        Object mo243h = mo243h();
        InterfaceC0476HB interfaceC0476HB = mo243h instanceof InterfaceC0476HB ? (InterfaceC0476HB) mo243h : null;
        if (interfaceC0476HB != null) {
            interfaceC0476HB.mo3009e();
        }
    }

    /* renamed from: r */
    void mo252r();
}

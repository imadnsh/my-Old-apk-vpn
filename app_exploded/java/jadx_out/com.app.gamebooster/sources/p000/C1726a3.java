package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: a3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1726a3 implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ int f19782a;

    /* renamed from: b */
    public final /* synthetic */ Object f19783b;

    public /* synthetic */ C1726a3(Object obj, int i) {
        this.f19782a = i;
        this.f19783b = obj;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        switch (this.f19782a) {
            case 0:
                ((Function1) this.f19783b).invoke(en0);
                break;
            default:
                GL1 gl1 = (GL1) this.f19783b;
                if (en0 != EN0.ON_START) {
                    if (en0 == EN0.ON_STOP) {
                        gl1.f4904c = false;
                        break;
                    }
                } else {
                    gl1.f4904c = true;
                    break;
                }
                break;
        }
    }
}

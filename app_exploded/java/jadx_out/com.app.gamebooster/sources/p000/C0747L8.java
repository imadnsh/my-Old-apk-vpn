package p000;

import android.view.ActionMode;
import kotlin.jvm.functions.Function1;

/* renamed from: L8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0747L8 implements InterfaceC0966OU {

    /* renamed from: a */
    public final /* synthetic */ int f8446a;

    /* renamed from: b */
    public final /* synthetic */ Object f8447b;

    public /* synthetic */ C0747L8(Object obj, int i) {
        this.f8446a = i;
        this.f8447b = obj;
    }

    @Override // p000.InterfaceC0966OU
    public final void dispose() {
        switch (this.f8446a) {
            case 0:
                ((C1232SU) this.f8447b).f13909b.invoke();
                break;
            case 1:
                DialogC0293ET dialogC0293ET = (DialogC0293ET) this.f8447b;
                dialogC0293ET.dismiss();
                dialogC0293ET.f3410g.disposeComposition();
                break;
            case 2:
                C13943xq1 c13943xq1 = (C13943xq1) this.f8447b;
                c13943xq1.disposeComposition();
                c13943xq1.getClass();
                Yo2.m8700g(c13943xq1, null);
                c13943xq1.f60673g.removeViewImmediate(c13943xq1);
                break;
            case 3:
                C1627Ya c1627Ya = (C1627Ya) this.f8447b;
                C12256nX1 c12256nX1 = c1627Ya.f18673e;
                WX0 wx0 = c12256nX1.f53291h;
                if (wx0 != null) {
                    wx0.m7959g();
                }
                c12256nX1.m32749a();
                ActionMode actionMode = c1627Ya.f18676h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                c1627Ya.f18676h = null;
                break;
            case 4:
                C1707Zm c1707Zm = (C1707Zm) ((C1974bn) this.f8447b).f22034c.getValue();
                if (c1707Zm != null) {
                    c1707Zm.close();
                    break;
                }
                break;
            case 5:
                ((C12694q82) this.f8447b).m33492o();
                break;
            case 6:
                ((CL0) this.f8447b).f1810d = null;
                break;
            case 7:
                SL0 sl0 = (SL0) this.f8447b;
                C12273ne0 c12273ne0 = sl0.f13823c;
                if (c12273ne0 != null) {
                    c12273ne0.f53350a = false;
                }
                sl0.f13823c = null;
                break;
            case 8:
                ((OL0) this.f8447b).f10856f = true;
                break;
            case 9:
                ((Function1) this.f8447b).invoke(null);
                break;
            default:
                ((C10645de2) this.f8447b).m28853i();
                break;
        }
    }
}

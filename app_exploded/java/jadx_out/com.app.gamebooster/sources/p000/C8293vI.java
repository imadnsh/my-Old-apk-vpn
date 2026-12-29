package p000;

import com.facebook.react.ReactActivity;
import kotlin.jvm.functions.Function1;

/* renamed from: vI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8293vI extends AbstractC9309Md1 {

    /* renamed from: a */
    public final /* synthetic */ int f58954a;

    /* renamed from: b */
    public final /* synthetic */ Object f58955b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8293vI(Object obj, int i) {
        super(true);
        this.f58954a = i;
        this.f58955b = obj;
    }

    @Override // p000.AbstractC9309Md1
    public final void handleOnBackPressed() {
        switch (this.f58954a) {
            case 0:
                ((C8359wI) this.f58955b).setIconified(true);
                break;
            case 1:
                ((Function1) this.f58955b).invoke(this);
                break;
            case 2:
                setEnabled(false);
                ((ReactActivity) this.f58955b).onBackPressed();
                setEnabled(true);
                break;
            default:
                ((C1401V9) this.f58955b).invoke();
                break;
        }
    }
}

package p000;

import android.os.Parcelable;
import android.util.SparseArray;

/* renamed from: xb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8447xb extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f60453i;

    /* renamed from: j */
    public final /* synthetic */ En2 f60454j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8447xb(En2 en2, int i) {
        super(0);
        this.f60453i = i;
        this.f60454j = en2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C9321Mj1 snapshotObserver;
        switch (this.f60453i) {
            case 0:
                this.f60454j.getLayoutNode().m9464E();
                break;
            case 1:
                En2 en2 = this.f60454j;
                if (en2.f61263e && en2.isAttachedToWindow() && en2.getView().getParent() == en2) {
                    snapshotObserver = en2.getSnapshotObserver();
                    snapshotObserver.f9584a.m32751c(en2, C6734i3.f46810t, en2.getUpdate());
                }
                break;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.f60454j.f3710A.saveHierarchyState(sparseArray);
                break;
            case 3:
                En2 en22 = this.f60454j;
                en22.getReleaseBlock().invoke(en22.f3710A);
                En2.m2002o(en22);
                break;
            case 4:
                En2 en23 = this.f60454j;
                en23.getResetBlock().invoke(en23.f3710A);
                break;
            default:
                En2 en24 = this.f60454j;
                en24.getUpdateBlock().invoke(en24.f3710A);
                break;
        }
        return Ti2.f14964a;
    }
}

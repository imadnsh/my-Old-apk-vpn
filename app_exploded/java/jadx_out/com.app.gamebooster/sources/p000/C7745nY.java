package p000;

import android.view.View;

/* renamed from: nY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7745nY extends AbstractC0677K8 {

    /* renamed from: w */
    public final /* synthetic */ int f53294w;

    public /* synthetic */ C7745nY(int i) {
        this.f53294w = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0677K8
    /* renamed from: P */
    public final float mo4054P(InterfaceC10781eT1 interfaceC10781eT1) {
        switch (this.f53294w) {
            case 0:
                return ((View) interfaceC10781eT1).getAlpha();
            case 1:
                return ((View) interfaceC10781eT1).getScaleX();
            case 2:
                return ((View) interfaceC10781eT1).getScaleY();
            case 3:
                return ((View) interfaceC10781eT1).getRotation();
            case 4:
                return ((View) interfaceC10781eT1).getRotationX();
            default:
                return ((View) interfaceC10781eT1).getRotationY();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0677K8
    /* renamed from: u0 */
    public final void mo4070u0(InterfaceC10781eT1 interfaceC10781eT1, float f) {
        switch (this.f53294w) {
            case 0:
                ((View) interfaceC10781eT1).setAlpha(f);
                break;
            case 1:
                ((View) interfaceC10781eT1).setScaleX(f);
                break;
            case 2:
                ((View) interfaceC10781eT1).setScaleY(f);
                break;
            case 3:
                ((View) interfaceC10781eT1).setRotation(f);
                break;
            case 4:
                ((View) interfaceC10781eT1).setRotationX(f);
                break;
            default:
                ((View) interfaceC10781eT1).setRotationY(f);
                break;
        }
    }
}

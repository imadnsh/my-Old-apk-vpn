package p000;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CA1 extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ int f1686a;

    /* renamed from: b */
    public final /* synthetic */ float f1687b;

    public /* synthetic */ CA1(float f, int i) {
        this.f1686a = i;
        this.f1687b = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f1686a) {
            case 0:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                if (outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f1687b);
                    break;
                }
                break;
            case 1:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                if (outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f1687b);
                    break;
                }
                break;
            default:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                if (outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f1687b);
                    break;
                }
                break;
        }
    }
}

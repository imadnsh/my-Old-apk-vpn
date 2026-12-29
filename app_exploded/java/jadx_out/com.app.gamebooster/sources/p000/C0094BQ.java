package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.horcrux.svg.VirtualView;

/* renamed from: BQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0094BQ extends AbstractC0028AQ {
    @Override // p000.AbstractC0028AQ, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
    }

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof VirtualView) {
                ((VirtualView) childAt).saveDefinition();
            }
        }
    }
}

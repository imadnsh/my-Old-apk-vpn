package p000;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* renamed from: iv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7435iv extends Property {

    /* renamed from: a */
    public final /* synthetic */ int f49633a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7435iv(String str, int i, Class cls) {
        super(cls, str);
        this.f49633a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f49633a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((AbstractC12027m42) obj).f52120z);
            case 6:
                return Float.valueOf(AbstractC11167gp2.f45858a.mo32060a((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f49633a) {
            case 0:
                C7642lv c7642lv = (C7642lv) obj;
                PointF pointF = (PointF) obj2;
                c7642lv.getClass();
                c7642lv.f51939a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                c7642lv.f51940b = round;
                int i = c7642lv.f51944f + 1;
                c7642lv.f51944f = i;
                if (i == c7642lv.f51945g) {
                    AbstractC11167gp2.m29844a(c7642lv.f51943e, c7642lv.f51939a, round, c7642lv.f51941c, c7642lv.f51942d);
                    c7642lv.f51944f = 0;
                    c7642lv.f51945g = 0;
                    break;
                }
                break;
            case 1:
                C7642lv c7642lv2 = (C7642lv) obj;
                PointF pointF2 = (PointF) obj2;
                c7642lv2.getClass();
                c7642lv2.f51941c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                c7642lv2.f51942d = round2;
                int i2 = c7642lv2.f51945g + 1;
                c7642lv2.f51945g = i2;
                if (c7642lv2.f51944f == i2) {
                    AbstractC11167gp2.m29844a(c7642lv2.f51943e, c7642lv2.f51939a, c7642lv2.f51940b, c7642lv2.f51941c, round2);
                    c7642lv2.f51944f = 0;
                    c7642lv2.f51945g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                AbstractC11167gp2.m29844a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                AbstractC11167gp2.m29844a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                AbstractC11167gp2.m29844a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                break;
            case 5:
                ((AbstractC12027m42) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 6:
                float floatValue = ((Float) obj2).floatValue();
                AbstractC11167gp2.f45858a.mo32061b((View) obj, floatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}

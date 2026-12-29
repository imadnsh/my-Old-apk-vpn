package p000;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import androidx.compose.p003ui.node.LayoutNode;
import com.app.gamebooster.FinalServerData;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W70 implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f16732a;

    /* renamed from: b */
    public final /* synthetic */ Object f16733b;

    public /* synthetic */ W70(Object obj, int i) {
        this.f16732a = i;
        this.f16733b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f16732a) {
            case 0:
                return ((C8579za) this.f16733b).compare(((FinalServerData) obj).name, ((FinalServerData) obj2).name);
            case 1:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
                Function1 function1 = (Function1) this.f16733b;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                String obj3 = function1.invoke(abstractC13206tI0).toString();
                AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) obj2;
                AbstractC10379bz0.m10862n(abstractC13206tI02);
                return AbstractC0492HP.m3133q(obj3, function1.invoke(abstractC13206tI02).toString());
            case 2:
                Spanned spanned = (Spanned) this.f16733b;
                return AbstractC0492HP.m3133q(Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj)), Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj2)));
            case 3:
                int compare = ((Comparator) this.f16733b).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                return LayoutNode.f20644U.compare(((QP1) obj).f12458c, ((QP1) obj2).f12458c);
            default:
                int compare2 = ((W70) this.f16733b).compare(obj, obj2);
                return compare2 != 0 ? compare2 : AbstractC0492HP.m3133q(Integer.valueOf(((QP1) obj).f12462g), Integer.valueOf(((QP1) obj2).f12462g));
        }
    }

    public W70(Comparator comparator) {
        this.f16732a = 3;
        this.f16733b = comparator;
    }
}

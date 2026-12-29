package p000;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: NA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0880NA implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f9950a;

    /* renamed from: b */
    public final /* synthetic */ Object f9951b;

    public /* synthetic */ C0880NA(Object obj, int i) {
        this.f9950a = i;
        this.f9951b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9950a) {
            case 0:
                for (Function1 function1 : (Function1[]) this.f9951b) {
                    int m3133q = AbstractC0492HP.m3133q((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (m3133q != 0) {
                        return m3133q;
                    }
                }
                return 0;
            case 1:
                return ((Number) ((C0546IG) this.f9951b).invoke(obj, obj2)).intValue();
            case 2:
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f9951b;
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int compareTo = Boolean.valueOf(materialButton.f27065u).compareTo(Boolean.valueOf(materialButton2.f27065u));
                if (compareTo != 0) {
                    return compareTo;
                }
                int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return compareTo2 != 0 ? compareTo2 : Integer.compare(materialButtonToggleGroup.indexOfChild(materialButton), materialButtonToggleGroup.indexOfChild(materialButton2));
            case 3:
                ZX0 zx0 = (ZX0) this.f9951b;
                return zx0.mo7958f(obj2) - zx0.mo7958f(obj);
            case 4:
                return ((Number) ((Function2) this.f9951b).invoke(obj, obj2)).intValue();
            default:
                return ((Number) ((NQ1) this.f9951b).invoke(obj, obj2)).intValue();
        }
    }
}

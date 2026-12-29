package p000;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.HashSet;

/* renamed from: Js1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9177Js1 extends YJ0 implements InterfaceC10209aw2 {

    /* renamed from: C */
    public String f7479C;

    /* renamed from: z */
    public final SparseIntArray f7480z = new SparseIntArray();

    /* renamed from: A */
    public final SparseIntArray f7477A = new SparseIntArray();

    /* renamed from: B */
    public final HashSet f7478B = new HashSet();

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public C9177Js1() {
        m29381D(this);
        this.f7479C = ReactProgressBarViewManager.DEFAULT_STYLE;
    }

    @Override // p000.InterfaceC10209aw2
    /* renamed from: g */
    public final long mo118g(YogaNodeJNIBase yogaNodeJNIBase, float f, EnumC10372bw2 enumC10372bw2, float f2, EnumC10372bw2 enumC10372bw22) {
        C13517vB1 c13517vB1 = ReactProgressBarViewManager.Companion;
        String str = this.f7479C;
        c13517vB1.getClass();
        int m35095b = C13517vB1.m35095b(str);
        Integer valueOf = Integer.valueOf(m35095b);
        HashSet hashSet = this.f7478B;
        boolean contains = hashSet.contains(valueOf);
        SparseIntArray sparseIntArray = this.f7477A;
        SparseIntArray sparseIntArray2 = this.f7480z;
        if (!contains) {
            S92 s92 = this.f44796d;
            R81.m6236m(s92);
            ProgressBar m35094a = C13517vB1.m35094a(m35095b, s92);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(-2, 0);
            m35094a.measure(makeMeasureSpec, makeMeasureSpec);
            sparseIntArray2.put(m35095b, m35094a.getMeasuredHeight());
            sparseIntArray.put(m35095b, m35094a.getMeasuredWidth());
            hashSet.add(Integer.valueOf(m35095b));
        }
        return AbstractC11330hp2.m30129b(sparseIntArray.get(m35095b), sparseIntArray2.get(m35095b));
    }

    @InterfaceC13680wB1(name = ReactProgressBarViewManager.PROP_STYLE)
    public final void setStyle(String str) {
        if (str == null) {
            str = ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        this.f7479C = str;
    }
}

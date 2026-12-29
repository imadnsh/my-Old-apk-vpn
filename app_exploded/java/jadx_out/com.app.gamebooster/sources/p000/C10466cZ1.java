package p000;

import android.util.Log;
import android.view.ViewGroup;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Pair;

/* renamed from: cZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10466cZ1 extends ViewGroup implements UIManagerListener, ZY1, InterfaceC10140aZ1 {

    /* renamed from: a */
    public final ArrayList f22604a;

    /* renamed from: b */
    public final YY1 f22605b;

    /* renamed from: c */
    public final FH0 f22606c;

    public C10466cZ1(S92 s92) {
        super(s92);
        this.f22604a = new ArrayList();
        YY1 yy1 = new YY1(s92, new WeakReference(this));
        this.f22605b = yy1;
        this.f22606c = new FH0(1);
        addView(yy1);
        UIManager m4352H = LV1.m4352H(s92, 2, true);
        if (m4352H == null) {
            throw new IllegalStateException("[RNScreens] UIManager must not be null.");
        }
        m4352H.addUIManagerEventListener(this);
    }

    /* renamed from: a */
    public final void m11062a(C11119gZ1 c11119gZ1) {
        if (c11119gZ1.getActivityMode() == EnumC10793eZ1.f44235b && !c11119gZ1.f45654c) {
            FH0 fh0 = this.f22606c;
            fh0.getClass();
            fh0.f4130b.add(new C13617vq1(c11119gZ1));
        } else {
            Log.d("StackHost", "Ignoring pop operation of " + c11119gZ1.getScreenKey() + ", already not attached or natively dismissed");
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
        FH0 fh0 = this.f22606c;
        ArrayList arrayList = fh0.f4130b;
        YY1 yy1 = this.f22605b;
        AbstractC10379bz0.m10865q(yy1, "container");
        ArrayList arrayList2 = this.f22604a;
        AbstractC10379bz0.m10865q(arrayList2, "renderedScreens");
        ArrayList arrayList3 = fh0.f4129a;
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C13617vq1 c13617vq1 = (C13617vq1) it.next();
            arrayList4.add(new Pair(Integer.valueOf(arrayList2.indexOf(c13617vq1.f59369k)), c13617vq1));
        }
        Iterator it2 = AbstractC8207tz.m34785G0(AbstractC8207tz.m34819o1(new C12101mb0(21), arrayList4)).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((GI1) it2).f4875b;
            if (!listIterator.hasPrevious()) {
                break;
            }
            C11119gZ1 c11119gZ1 = ((C13617vq1) ((Pair) listIterator.previous()).f51158b).f59369k;
            AbstractC10379bz0.m10865q(c11119gZ1, "stackScreen");
            yy1.f18659A.add(new C13617vq1(c11119gZ1));
        }
        ArrayList arrayList5 = new ArrayList(AbstractC8272uz.m35021t0(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C12162mv1 c12162mv1 = (C12162mv1) it3.next();
            arrayList5.add(new Pair(Integer.valueOf(arrayList2.indexOf(c12162mv1.f52824k)), c12162mv1));
        }
        Iterator it4 = AbstractC8207tz.m34819o1(new C12101mb0(22), arrayList5).iterator();
        while (it4.hasNext()) {
            C11119gZ1 c11119gZ12 = ((C12162mv1) ((Pair) it4.next()).f51158b).f52824k;
            AbstractC10379bz0.m10865q(c11119gZ12, "stackScreen");
            yy1.f18660B.add(new C12162mv1(c11119gZ12));
        }
        yy1.m8637A();
        arrayList.clear();
        arrayList3.clear();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
    }

    public final ArrayList<C11119gZ1> getRenderedScreens$react_native_screens_release() {
        return this.f22604a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC10379bz0.m10865q("StackHost [" + getId() + "] attached to window", "message");
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f22605b.layout(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f22605b.measure(i, i2);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
    }
}

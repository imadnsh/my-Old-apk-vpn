package p000;

import android.util.Log;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class YY1 extends CoordinatorLayout implements InterfaceC11781kd0 {

    /* renamed from: A */
    public final ArrayList f18659A;

    /* renamed from: B */
    public final ArrayList f18660B;

    /* renamed from: C */
    public final Y81 f18661C;

    /* renamed from: D */
    public final ArrayList f18662D;

    /* renamed from: x */
    public final WeakReference f18663x;

    /* renamed from: y */
    public AbstractC1831x f18664y;

    /* renamed from: z */
    public final ArrayList f18665z;

    public YY1(S92 s92, WeakReference weakReference) {
        super(s92, null);
        this.f18663x = weakReference;
        this.f18665z = new ArrayList();
        this.f18659A = new ArrayList();
        this.f18660B = new ArrayList();
        this.f18661C = new Y81(24);
        this.f18662D = new ArrayList();
        C13996y80 c13996y80 = Jn2.f7425a;
        C13996y80 c13996y802 = Jn2.f7425a;
        int i = c13996y802.f60941b;
        int i2 = i + 2;
        c13996y802.f60941b = i2;
        if (i2 % 10 == 1) {
            c13996y802.f60941b = i + 4;
        }
        setId(i);
    }

    private final boolean getHasPendingOperations() {
        return (this.f18660B.isEmpty() && this.f18659A.isEmpty()) ? false : true;
    }

    /* renamed from: A */
    public final void m8637A() {
        ArrayList arrayList;
        Object obj;
        C11934lZ1 c11934lZ1;
        if (getHasPendingOperations() && isAttachedToWindow()) {
            AbstractC1831x abstractC1831x = this.f18664y;
            if (abstractC1831x == null) {
                throw new IllegalStateException("[RNScreens] Attempt to use nullish FragmentManager");
            }
            ArrayList arrayList2 = this.f18662D;
            arrayList2.clear();
            if (getHasPendingOperations()) {
                arrayList2.add(new C9849Wd1(new RunnableC10740eA1(this, 15), 0));
            }
            ArrayList arrayList3 = this.f18659A;
            Iterator it = arrayList3.iterator();
            do {
                boolean hasNext = it.hasNext();
                arrayList = this.f18665z;
                if (!hasNext) {
                    ArrayList arrayList4 = this.f18660B;
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        C11119gZ1 c11119gZ1 = ((C12162mv1) it2.next()).f52824k;
                        C11934lZ1 c11934lZ12 = new C11934lZ1(c11119gZ1);
                        Log.d("StackContainer", "Created Fragment " + c11934lZ12 + " for screen " + c11119gZ1.getScreenKey());
                        arrayList2.add(new C6474e6(c11934lZ12, getId(), arrayList.isEmpty() ^ true));
                        arrayList.add(c11934lZ12);
                    }
                    if (arrayList.isEmpty()) {
                        throw new IllegalStateException("[RNScreens] Stack should never be empty after updates");
                    }
                    arrayList3.clear();
                    arrayList4.clear();
                    Y81 y81 = this.f18661C;
                    y81.getClass();
                    AbstractC10379bz0.m10865q(arrayList2, "ops");
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((AbstractC12925rd0) it3.next()).mo7973a(abstractC1831x, y81);
                    }
                    Log.d("StackContainer", "StackContainer [" + getId() + "] MODEL BEGIN");
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        Log.d("StackContainer", String.valueOf(((C11934lZ1) it4.next()).f51645a.getScreenKey()));
                    }
                    return;
                }
                C13617vq1 c13617vq1 = (C13617vq1) it.next();
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it5.next();
                        if (((C11934lZ1) obj).f51645a == c13617vq1.f59369k) {
                            break;
                        }
                    }
                }
                if (obj == null) {
                    throw new IllegalStateException("[RNScreens] Unable to find a fragment to pop");
                }
                c11934lZ1 = (C11934lZ1) obj;
                if (arrayList.size() <= 1) {
                    throw new IllegalStateException("[RNScreens] Attempt to pop last screen from the stack");
                }
                arrayList2.add(new C9849Wd1(c11934lZ1, 1));
            } while (arrayList.remove(Uv2.m7475H(arrayList)) == c11934lZ1);
            throw new IllegalStateException("[RNScreens] Attempt to pop non-top screen");
        }
    }

    /* renamed from: B */
    public final void m8638B() {
        AbstractC1831x abstractC1831x = this.f18664y;
        if (abstractC1831x == null) {
            throw new IllegalStateException("[RNScreens] Attempt to use nullish FragmentManager");
        }
        List m9787f = abstractC1831x.f21046c.m9787f();
        AbstractC10379bz0.m10864p(m9787f, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : m9787f) {
            if (obj instanceof C11934lZ1) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("[RNScreens] Empty fragment manager while attempting to update top fragment");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C11934lZ1 c11934lZ1 = (C11934lZ1) it.next();
            if (c11934lZ1.f51647c) {
                c11934lZ1.f51647c = false;
                C9229Kr1 c9229Kr1 = c11934lZ1.f51646b;
                if (c9229Kr1 == null) {
                    throw new IllegalStateException("[RNScreens] Attempt to require nullish OnBackPressedCallback");
                }
                c9229Kr1.f8237b = false;
                c9229Kr1.m4201a();
            }
        }
        C11934lZ1 c11934lZ12 = (C11934lZ1) AbstractC8207tz.m34804Z0(arrayList);
        if (!c11934lZ12.f51647c) {
            c11934lZ12.f51647c = true;
            C9229Kr1 c9229Kr12 = c11934lZ12.f51646b;
            if (c9229Kr12 == null) {
                throw new IllegalStateException("[RNScreens] Attempt to require nullish OnBackPressedCallback");
            }
            c9229Kr12.f8237b = true;
            c9229Kr12.m4201a();
        }
        if (abstractC1831x.f21069z != AbstractC8207tz.m34804Z0(arrayList)) {
            throw new IllegalStateException("[RNScreens] Top fragment different from primary navigation fragment");
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC10140aZ1 interfaceC10140aZ1;
        AbstractC10379bz0.m10865q("StackContainer [" + getId() + "] attached to window", "message");
        super.onAttachedToWindow();
        AbstractC1831x m2154a0 = FB1.m2154a0(this);
        if (m2154a0 == null) {
            throw new IllegalStateException("[RNScreens] Nullish fragment manager - can't run container operations");
        }
        m2154a0.f21057n.add(this);
        this.f18664y = m2154a0;
        if (isAttachedToWindow() && ((getMeasuredWidth() != 0 || getMeasuredHeight() != 0 || isLaidOut()) && !isLaidOut() && !isInLayout() && (interfaceC10140aZ1 = (InterfaceC10140aZ1) getParent()) != null)) {
            C10466cZ1 c10466cZ1 = (C10466cZ1) interfaceC10140aZ1;
            int measuredWidth = c10466cZ1.getMeasuredWidth();
            YY1 yy1 = c10466cZ1.f22605b;
            if (measuredWidth != yy1.getMeasuredWidth() || c10466cZ1.getMeasuredHeight() != yy1.getMeasuredHeight()) {
                yy1.measure(View.MeasureSpec.makeMeasureSpec(c10466cZ1.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c10466cZ1.getMeasuredHeight(), 1073741824));
            }
            yy1.layout(c10466cZ1.getLeft(), c10466cZ1.getTop(), c10466cZ1.getRight(), c10466cZ1.getBottom());
        }
        m8637A();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC1831x abstractC1831x = this.f18664y;
        if (abstractC1831x == null) {
            throw new IllegalStateException("[RNScreens] Attempt to use nullish FragmentManager");
        }
        abstractC1831x.f21057n.remove(this);
        this.f18664y = null;
    }

    /* renamed from: z */
    public final void m8639z(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, "fragment");
        if (!(abstractComponentCallbacksC1822o instanceof C11934lZ1)) {
            AbstractC6925S.m30769z("StackContainer", "[RNScreens] Unexpected type of fragment: ".concat(abstractComponentCallbacksC1822o.getClass().getSimpleName()));
            return;
        }
        C11934lZ1 c11934lZ1 = (C11934lZ1) abstractComponentCallbacksC1822o;
        if (c11934lZ1.isRemoving()) {
            if (((ZY1) this.f18663x.get()) != null) {
                C11119gZ1 c11119gZ1 = c11934lZ1.f51645a;
                AbstractC10379bz0.m10865q(c11119gZ1, "stackScreen");
                if (c11119gZ1.getActivityMode() == EnumC10793eZ1.f44235b) {
                    c11119gZ1.setNativelyDismissed$react_native_screens_release(true);
                }
            }
            ArrayList arrayList = this.f18665z;
            if (arrayList.contains(abstractComponentCallbacksC1822o)) {
                if (!arrayList.remove(c11934lZ1)) {
                    throw new IllegalArgumentException("[RNScreens] onNativeFragmentPop must be called with the fragment present in stack model");
                }
                if (arrayList.isEmpty()) {
                    throw new IllegalStateException("[RNScreens] Stack model should not be empty after a native pop");
                }
                AbstractC1831x abstractC1831x = this.f18664y;
                if (abstractC1831x == null) {
                    throw new IllegalStateException("[RNScreens] Attempt to use nullish FragmentManager");
                }
                if (abstractC1831x.f21069z == c11934lZ1) {
                    throw new IllegalStateException("[RNScreens] Primary navigation fragment not updated by native pop");
                }
                m8638B();
            }
        }
    }
}

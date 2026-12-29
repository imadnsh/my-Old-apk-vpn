package com.reactnativepagerview;

import android.view.Choreographer;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.AbstractC1898j;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0677K8;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.C10175al1;
import p000.C10338bl1;
import p000.C13925xk1;
import p000.C71;
import p000.C7681mX;
import p000.C7720n9;
import p000.ChoreographerFrameCallbackC10501cl1;
import p000.Go2;
import p000.InterfaceC11676jw1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.Io2;
import p000.LV1;
import p000.RunnableC0400G7;
import p000.RunnableC12416oV0;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = "RNCViewPager")
@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0007\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001HB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020*H\u0017¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u001aH\u0017¢\u0006\u0004\b2\u0010)J#\u00103\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b3\u00101J!\u00104\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u001aH\u0017¢\u0006\u0004\b4\u0010)J!\u00105\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u001aH\u0017¢\u0006\u0004\b5\u0010)J#\u00106\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b6\u00101J!\u00107\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020*H\u0017¢\u0006\u0004\b7\u0010/J#\u00108\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b8\u00101J'\u0010;\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020*¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020\u001aH\u0016¢\u0006\u0004\b=\u0010)J!\u0010>\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010)J!\u0010@\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010?\u001a\u00020*H\u0016¢\u0006\u0004\b@\u0010/J'\u0010C\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0B0AH\u0016¢\u0006\u0004\bC\u0010DR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006I"}, m32050d2 = {"Lcom/reactnativepagerview/PagerViewViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LC71;", "Ljw1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "root", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "LTi2;", "receiveCommand", "(LC71;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "LS92;", "reactContext", "createViewInstance", "(LS92;)LC71;", "host", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "addView", "(LC71;Landroid/view/View;I)V", "parent", "getChildCount", "(LC71;)I", "getChildAt", "(LC71;I)Landroid/view/View;", AdaptyUiEventListener.VIEW, "removeView", "(LC71;Landroid/view/View;)V", "removeAllViews", "(LC71;)V", "removeViewAt", "(LC71;I)V", "", "needsCustomLayoutForChildren", "()Z", "value", "setScrollEnabled", "(LC71;Z)V", "setLayoutDirection", "(LC71;Ljava/lang/String;)V", "setInitialPage", "setOrientation", "setOffscreenPageLimit", "setPageMargin", "setOverScrollMode", "setOverdrag", "setKeyboardDismissMode", "selectedPage", "scrollWithAnimation", "goTo", "(LC71;IZ)V", "setPage", "setPageWithoutAnimation", "scrollEnabled", "setScrollEnabledImperatively", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "mDelegate", "LUn2;", "Companion", "al1", "react-native-pager-view_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PagerViewViewManager extends ViewGroupManager<C71> implements InterfaceC11676jw1 {
    public static final C10175al1 Companion = new C10175al1();
    private final Un2 mDelegate;

    public PagerViewViewManager() {
        super(null, 1, null);
        this.mDelegate = new C7720n9(this, 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(Go2 go2, S92 s92, C71 c71) {
        ((ArrayList) go2.f5261c.f61429b).add(new C13925xk1(s92, c71));
        EventDispatcher m4412z = LV1.m4412z(s92, c71.getId());
        if (m4412z != null) {
            m4412z.mo85g(new C7681mX(c71.getId(), go2.getCurrentItem()));
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(C71 host, View child, int index) {
        Integer initialIndex;
        AbstractC10379bz0.m10865q(host, "host");
        AbstractC10379bz0.m10865q(child, "child");
        if (!(host.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = host.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Go2 go2 = (Go2) childAt;
        Io2 io2 = (Io2) go2.getAdapter();
        if (io2 != null) {
            io2.f6615i.add(index, child);
            io2.notifyItemInserted(index);
        }
        if (go2.getCurrentItem() == index) {
            go2.post(new RunnableC12416oV0(go2, 14));
        }
        if (host.getDidSetInitialIndex() || (initialIndex = host.getInitialIndex()) == null || initialIndex.intValue() != index) {
            return;
        }
        host.setDidSetInitialIndex(true);
        go2.post(new RunnableC12416oV0(go2, 14));
        go2.m2793b(index, false);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(C71 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        if (!(parent.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = parent.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Io2 io2 = (Io2) ((Go2) childAt).getAdapter();
        AbstractC10379bz0.m10862n(io2);
        Object obj = io2.f6615i.get(index);
        AbstractC10379bz0.m10864p(obj, "get(...)");
        return (View) obj;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(C71 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        if (!(parent.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = parent.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        AbstractC1898j adapter = ((Go2) childAt).getAdapter();
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10369bv2.m10766C("topPageScroll", AbstractC10369bv2.m10765B("registrationName", "onPageScroll"), "topPageScrollStateChanged", AbstractC10369bv2.m10765B("registrationName", "onPageScrollStateChanged"), "topPageSelected", AbstractC10369bv2.m10765B("registrationName", "onPageSelected"));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCViewPager";
    }

    public final void goTo(C71 root, int selectedPage, boolean scrollWithAnimation) {
        if (root == null) {
            return;
        }
        if (!(root.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = root.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Go2 go2 = (Go2) childAt;
        AbstractC1898j adapter = go2.getAdapter();
        Integer valueOf = adapter != null ? Integer.valueOf(adapter.getItemCount()) : null;
        if (valueOf == null || valueOf.intValue() <= 0 || selectedPage < 0 || selectedPage >= valueOf.intValue()) {
            return;
        }
        go2.post(new RunnableC12416oV0(go2, 14));
        go2.m2793b(selectedPage, scrollWithAnimation);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void removeAllViews(C71 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        if (!(parent.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = parent.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Go2 go2 = (Go2) childAt;
        go2.setUserInputEnabled(false);
        Io2 io2 = (Io2) go2.getAdapter();
        if (io2 != null) {
            ArrayList arrayList = io2.f6615i;
            int size = arrayList.size();
            int i = 1;
            if (1 <= size) {
                while (true) {
                    Object obj = arrayList.get(i - 1);
                    AbstractC10379bz0.m10864p(obj, "get(...)");
                    View view = (View) obj;
                    ViewParent parent2 = view.getParent();
                    if ((parent2 != null ? parent2.getParent() : null) != null) {
                        ViewParent parent3 = view.getParent().getParent();
                        AbstractC10379bz0.m10863o(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                        Object parent4 = view.getParent();
                        AbstractC10379bz0.m10863o(parent4, "null cannot be cast to non-null type android.view.View");
                        ((ViewGroup) parent3).removeView((View) parent4);
                    }
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            int size2 = arrayList.size();
            arrayList.clear();
            io2.notifyItemRangeRemoved(0, size2);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(C71 parent, View view) {
        ArrayList arrayList;
        int indexOf;
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (!(parent.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = parent.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Go2 go2 = (Go2) childAt;
        Io2 io2 = (Io2) go2.getAdapter();
        if (io2 != null && (indexOf = (arrayList = io2.f6615i).indexOf(view)) > -1 && indexOf >= 0 && indexOf < arrayList.size()) {
            arrayList.remove(indexOf);
            io2.notifyItemRemoved(indexOf);
        }
        go2.post(new RunnableC12416oV0(go2, 14));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(C71 parent, int index) {
        View view;
        AbstractC10379bz0.m10865q(parent, "parent");
        if (!(parent.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = parent.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Go2 go2 = (Go2) childAt;
        Io2 io2 = (Io2) go2.getAdapter();
        if (io2 != null) {
            Object obj = io2.f6615i.get(index);
            AbstractC10379bz0.m10864p(obj, "get(...)");
            view = (View) obj;
        } else {
            view = null;
        }
        if (view != null && view.getParent() != null) {
            ViewParent parent2 = view.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        if (io2 != null) {
            ArrayList arrayList = io2.f6615i;
            if (index >= 0 && index < arrayList.size()) {
                arrayList.remove(index);
                io2.notifyItemRemoved(index);
            }
        }
        ChoreographerFrameCallbackC10501cl1 choreographerFrameCallbackC10501cl1 = AbstractC0677K8.f7690s;
        if (choreographerFrameCallbackC10501cl1 != null) {
            Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC10501cl1);
        }
        AbstractC1898j adapter = go2.getAdapter();
        Io2 io22 = adapter instanceof Io2 ? (Io2) adapter : null;
        if (io22 == null || io22.f6615i.size() == 0) {
            return;
        }
        AbstractC0677K8.f7690s = new ChoreographerFrameCallbackC10501cl1(go2, 0);
        Choreographer.getInstance().postFrameCallback(AbstractC0677K8.f7690s);
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(defaultInt = 0, name = "initialPage")
    public void setInitialPage(C71 view, int value) {
        if (view != null) {
            if (!(view.getChildAt(0) instanceof Go2)) {
                throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
            }
            View childAt = view.getChildAt(0);
            AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
            Go2 go2 = (Go2) childAt;
            if (view.getInitialIndex() == null) {
                view.setInitialIndex(Integer.valueOf(value));
                go2.post(new RunnableC12416oV0(view, 15));
            }
        }
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(name = "layoutDirection")
    public void setLayoutDirection(C71 view, String value) {
        if (view == null || value == null) {
            return;
        }
        if (!(view.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = view.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        Go2 go2 = (Go2) childAt;
        if (value.equals("rtl")) {
            go2.setLayoutDirection(1);
        } else {
            go2.setLayoutDirection(0);
        }
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(defaultInt = -1, name = "offscreenPageLimit")
    public void setOffscreenPageLimit(C71 view, int value) {
        if (view != null) {
            if (!(view.getChildAt(0) instanceof Go2)) {
                throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
            }
            View childAt = view.getChildAt(0);
            AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
            ((Go2) childAt).setOffscreenPageLimit(value);
        }
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(name = C5126m4.i.f35979n)
    public void setOrientation(C71 view, String value) {
        if (view == null || value == null) {
            return;
        }
        if (!(view.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = view.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        ((Go2) childAt).setOrientation(value.equals("vertical") ? 1 : 0);
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(name = "overScrollMode")
    public void setOverScrollMode(C71 view, String value) {
        if (view == null || value == null) {
            return;
        }
        if (!(view.getChildAt(0) instanceof Go2)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = view.getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        View childAt2 = ((Go2) childAt).getChildAt(0);
        if (value.equals("never")) {
            childAt2.setOverScrollMode(2);
        } else if (value.equals("always")) {
            childAt2.setOverScrollMode(0);
        } else {
            childAt2.setOverScrollMode(1);
        }
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(defaultInt = 0, name = "pageMargin")
    public void setPageMargin(C71 view, int value) {
        if (view != null) {
            if (!(view.getChildAt(0) instanceof Go2)) {
                throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
            }
            View childAt = view.getChildAt(0);
            AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
            Go2 go2 = (Go2) childAt;
            go2.setPageTransformer(new C10338bl1((int) AbstractC13263th0.m34703X(value), go2));
        }
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(defaultBoolean = true, name = "scrollEnabled")
    public void setScrollEnabled(C71 view, boolean value) {
        if (view != null) {
            if (!(view.getChildAt(0) instanceof Go2)) {
                throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
            }
            View childAt = view.getChildAt(0);
            AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
            ((Go2) childAt).setUserInputEnabled(value);
        }
    }

    @Override // p000.InterfaceC11676jw1
    public void setScrollEnabledImperatively(C71 view, boolean scrollEnabled) {
        if (view != null) {
            if (!(view.getChildAt(0) instanceof Go2)) {
                throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
            }
            View childAt = view.getChildAt(0);
            AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
            ((Go2) childAt).setUserInputEnabled(scrollEnabled);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C71 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        C71 c71 = new C71(reactContext);
        c71.f1609c = ViewConfiguration.get(c71.getContext()).getScaledTouchSlop();
        c71.setId(View.generateViewId());
        c71.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        c71.setSaveEnabled(false);
        Go2 go2 = new Go2(reactContext);
        go2.setAdapter(new Io2());
        go2.setSaveEnabled(false);
        go2.post(new RunnableC0400G7(go2, reactContext, c71, 27));
        c71.addView(go2);
        return c71;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C71 root, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(root, "root");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        Un2 un2 = this.mDelegate;
        un2.getClass();
        if (args == null) {
            throw new IllegalStateException("Required value was null.");
        }
        un2.mo6D(root, commandId, args);
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(C71 view, String value) {
    }

    @Override // p000.InterfaceC11676jw1
    @InterfaceC13680wB1(name = "overdrag")
    public void setOverdrag(C71 view, boolean value) {
    }

    @Override // p000.InterfaceC11676jw1
    public void setPage(C71 view, int selectedPage) {
        goTo(view, selectedPage, true);
    }

    @Override // p000.InterfaceC11676jw1
    public void setPageWithoutAnimation(C71 view, int selectedPage) {
        goTo(view, selectedPage, false);
    }
}

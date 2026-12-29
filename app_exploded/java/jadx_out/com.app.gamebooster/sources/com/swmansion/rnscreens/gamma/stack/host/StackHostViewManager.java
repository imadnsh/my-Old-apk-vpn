package com.swmansion.rnscreens.gamma.stack.host;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C10466cZ1;
import p000.C10630dZ1;
import p000.C11119gZ1;
import p000.C12162mv1;
import p000.C7720n9;
import p000.EnumC10793eZ1;
import p000.FH0;
import p000.GI1;
import p000.InterfaceC10675do2;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = StackHostViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m32050d2 = {"Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LcZ1;", "", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LUn2;", "getDelegate", "()LUn2;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LcZ1;", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "LTi2;", "addView", "(LcZ1;Landroid/view/View;I)V", AdaptyUiEventListener.VIEW, "removeView", "(LcZ1;Landroid/view/View;)V", "removeViewAt", "(LcZ1;I)V", "removeAllViews", "(LcZ1;)V", "getChildAt", "(LcZ1;I)Landroid/view/View;", "getChildCount", "(LcZ1;)I", "delegate", "LUn2;", "Companion", "dZ1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class StackHostViewManager extends ViewGroupManager<C10466cZ1> implements InterfaceC10675do2 {
    public static final C10630dZ1 Companion = new C10630dZ1();
    public static final String REACT_CLASS = "RNSStackHost";
    private final Un2 delegate;

    public StackHostViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 23);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C10466cZ1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new C10466cZ1(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void removeAllViews(C10466cZ1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        ArrayList arrayList = parent.f22604a;
        Iterator it = AbstractC8207tz.m34786H0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((GI1) it).f4875b;
            if (!listIterator.hasPrevious()) {
                arrayList.clear();
                return;
            }
            parent.m11062a((C11119gZ1) listIterator.previous());
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(C10466cZ1 parent, View view) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (!(view instanceof C11119gZ1)) {
            throw new IllegalArgumentException("[RNScreens] Attempt to attach child that is not of type javaClass");
        }
        C11119gZ1 c11119gZ1 = (C11119gZ1) view;
        parent.f22604a.remove(c11119gZ1);
        parent.m11062a(c11119gZ1);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(C10466cZ1 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (child instanceof C11119gZ1) {
            C11119gZ1 c11119gZ1 = (C11119gZ1) child;
            parent.f22604a.add(index, c11119gZ1);
            c11119gZ1.setStackHost$react_native_screens_release(new WeakReference<>(parent));
            if (c11119gZ1.getActivityMode() == EnumC10793eZ1.f44235b) {
                FH0 fh0 = parent.f22606c;
                fh0.getClass();
                fh0.f4129a.add(new C12162mv1(c11119gZ1));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("[RNScreens] Attempt to attach child that is not of type javaClass");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(C10466cZ1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return (View) AbstractC8207tz.m34798T0(index, parent.getRenderedScreens$react_native_screens_release());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(C10466cZ1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return parent.getRenderedScreens$react_native_screens_release().size();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(C10466cZ1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        Object remove = parent.f22604a.remove(index);
        AbstractC10379bz0.m10864p(remove, "removeAt(...)");
        parent.m11062a((C11119gZ1) remove);
    }
}

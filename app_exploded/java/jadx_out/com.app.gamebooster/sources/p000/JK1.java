package p000;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerModule;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JK1 extends TC1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public SK1 f7050a;

    /* renamed from: b */
    public C1363UY f7051b;

    /* renamed from: c */
    public MK1 f7052c;

    /* renamed from: d */
    public View f7053d;

    /* renamed from: e */
    public InterfaceC13159t02 f7054e;

    public final InterfaceC13159t02 getStateWrapper() {
        return this.f7054e;
    }

    /* renamed from: i */
    public final void m3786i() {
        C1363UY c1363uy = this.f7051b;
        if (c1363uy != null) {
            MK1 mk1 = this.f7052c;
            if (mk1 == null) {
                LK1 lk1 = LK1.f8629b;
                mk1 = new MK1(lk1, lk1, lk1, lk1);
            }
            InterfaceC13159t02 stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putMap("insets", C10987fk0.m29534G(c1363uy));
                stateWrapper.updateState(createMap);
                return;
            }
            OK1 ok1 = new OK1(c1363uy, this.f7050a, mk1);
            UIManagerModule uIManagerModule = (UIManagerModule) LV1.m4347C(this).getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), ok1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        C1363UY m2903B;
        super.onAttachedToWindow();
        ViewParent viewParent = getParent();
        while (true) {
            if (viewParent == 0) {
                view = this;
                break;
            } else {
                if (viewParent instanceof EK1) {
                    view = (View) viewParent;
                    break;
                }
                viewParent = viewParent.getParent();
            }
        }
        this.f7053d = view;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        View view2 = this.f7053d;
        if (view2 == null || (m2903B = H02.m2903B(view2)) == null || AbstractC10379bz0.m10859k(this.f7051b, m2903B)) {
            return;
        }
        this.f7051b = m2903B;
        m3786i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.f7053d;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f7053d = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C1363UY m2903B;
        View view = this.f7053d;
        boolean z = false;
        if (view != null && (m2903B = H02.m2903B(view)) != null && !AbstractC10379bz0.m10859k(this.f7051b, m2903B)) {
            this.f7051b = m2903B;
            m3786i();
            z = true;
        }
        if (z) {
            requestLayout();
        }
        return !z;
    }

    public final void setEdges(MK1 mk1) {
        AbstractC10379bz0.m10865q(mk1, "edges");
        this.f7052c = mk1;
        m3786i();
    }

    public final void setMode(SK1 sk1) {
        AbstractC10379bz0.m10865q(sk1, C5126m4.a.f35779t);
        this.f7050a = sk1;
        m3786i();
    }

    public final void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f7054e = interfaceC13159t02;
    }
}

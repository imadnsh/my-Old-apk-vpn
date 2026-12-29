package com.facebook.react.views.text;

import android.content.Context;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.BaseViewManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.AbstractC8978Ga2;
import p000.C11257hN0;
import p000.C11398iC1;
import p000.C12994s00;
import p000.C14270zr1;
import p000.EnumC0252Dp;
import p000.EnumC0452Gp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.EnumC9749Uh1;
import p000.IC1;
import p000.IK1;
import p000.InterfaceC10100aF1;
import p000.InterfaceC12798qp0;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13843xB1;
import p000.JC1;
import p000.LC1;
import p000.R81;
import p000.S92;
import p000.W42;
import p000.W81;
import p000.YJ0;

@InterfaceC13840xA1(name = "RCTText")
@Metadata(m32049d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 Y2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u00042\u00020\u0005:\u0001ZB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010*J!\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b7\u0010&J'\u00109\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00108\u001a\u000202H\u0007¢\u0006\u0004\b9\u00105J)\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010<\u001a\u00020'H\u0007¢\u0006\u0004\b=\u0010*J7\u0010B\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020-H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030DH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u0010I\u001a\u00020H2\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020-2\u0006\u0010G\u001a\u00020\u0002H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020'H\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00112\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010X¨\u0006["}, m32050d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/text/PreparedLayoutTextView;", "LYJ0;", "Lqp0;", "LLC1;", "reactTextViewManagerCallback", "<init>", "(LLC1;)V", "LS92;", "reactContext", AdaptyUiEventListener.VIEW, "prepareToRecycleView", "(LS92;Lcom/facebook/react/views/text/PreparedLayoutTextView;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "getName", "()Ljava/lang/String;", "LTi2;", "updateViewAccessibility", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)V", "context", "createViewInstance", "(LS92;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Object;)V", "LiC1;", "props", "Lt02;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;LiC1;Lt02;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/String;)V", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Z)V", "isSelectable", "setSelectable", "", C5126m4.i.f35949V, "setSelectionColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Integer;)V", FirebaseAnalytics.Param.INDEX, "", Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;ILjava/lang/Integer;)V", C5266r2.f37147e, "setDisabled", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IIII)V", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "parent", "Landroid/view/View;", "child", "addView", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Landroid/view/View;I)V", "getChildAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)Landroid/view/View;", "removeViewAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)V", "getChildCount", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)I", "needsCustomLayoutForChildren", "()Z", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "LLC1;", "Companion", "zr1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class PreparedLayoutTextViewManager extends BaseViewManager<PreparedLayoutTextView, YJ0> implements InterfaceC12798qp0, LC1 {
    public static final C14270zr1 Companion = new C14270zr1();
    public static final String REACT_CLASS = "RCTText";
    private final LC1 reactTextViewManagerCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public PreparedLayoutTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topTextLayout", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onTextLayout")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTText";
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends YJ0> getShadowNodeClass() {
        return YJ0.class;
    }

    @Override // p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return false;
    }

    @Override // p000.LC1
    public void onPostProcessSpannable(Spannable text) {
        AbstractC10379bz0.m10865q(text, "text");
        LC1 lc1 = this.reactTextViewManagerCallback;
        if (lc1 != null) {
            lc1.onPostProcessSpannable(text);
        }
    }

    @Override // p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @InterfaceC13680wB1(name = "accessible")
    public final void setAccessible(PreparedLayoutTextView view, boolean accessible) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFocusable(accessible);
    }

    @InterfaceC13843xB1(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public final void setBorderColor(PreparedLayoutTextView view, int index, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2701j0(view, EnumC10453cT0.values()[index], color);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(PreparedLayoutTextView view, int index, float borderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2703k0(view, EnumC0252Dp.values()[index], Float.isNaN(borderRadius) ? null : new C11257hN0(borderRadius, EnumC11420iN0.f47086a));
    }

    @InterfaceC13680wB1(name = "borderStyle")
    public final void setBorderStyle(PreparedLayoutTextView view, String borderStyle) {
        EnumC0452Gp m7857l;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (borderStyle == null) {
            m7857l = null;
        } else {
            EnumC0452Gp.f5279a.getClass();
            m7857l = W81.m7857l(borderStyle);
        }
        AbstractC8978Ga2.m2705l0(view, m7857l);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth(PreparedLayoutTextView view, int index, float width) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2707m0(view, EnumC10453cT0.values()[index], Float.valueOf(width));
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = C5266r2.f37147e)
    public final void setDisabled(PreparedLayoutTextView view, boolean disabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r3 == null) goto L6;
     */
    @p000.InterfaceC13680wB1(name = "overflow")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setOverflow(com.facebook.react.views.text.PreparedLayoutTextView r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L12
            Th1 r0 = p000.EnumC9749Uh1.f15648a
            r0.getClass()
            Uh1 r3 = p000.C9695Th1.m7067d(r3)
            if (r3 != 0) goto L14
        L12:
            Uh1 r3 = p000.EnumC9749Uh1.f15650c
        L14:
            r2.setOverflow(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.PreparedLayoutTextViewManager.setOverflow(com.facebook.react.views.text.PreparedLayoutTextView, java.lang.String):void");
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "selectable")
    public final void setSelectable(PreparedLayoutTextView view, boolean isSelectable) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @InterfaceC13680wB1(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(PreparedLayoutTextView view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (color != null) {
            view.setSelectionColor(color);
            return;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        view.setSelectionColor(Integer.valueOf(AbstractC13019s81.m34061D(context)));
    }

    public /* synthetic */ PreparedLayoutTextViewManager(LC1 lc1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : lc1);
    }

    @Override // p000.InterfaceC12798qp0
    public void addView(PreparedLayoutTextView parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        parent.addView(child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public PreparedLayoutTextView createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        PreparedLayoutTextView preparedLayoutTextView = new PreparedLayoutTextView(context);
        C12994s00 c12994s00 = C12994s00.f56619a;
        preparedLayoutTextView.f26856a = c12994s00;
        preparedLayoutTextView.overflow = EnumC9749Uh1.f15650c;
        preparedLayoutTextView.f26856a = c12994s00;
        preparedLayoutTextView.f26857b = null;
        preparedLayoutTextView.setPreparedLayout(null);
        preparedLayoutTextView.setWillNotDraw(false);
        return preparedLayoutTextView;
    }

    @Override // p000.InterfaceC12798qp0
    public View getChildAt(PreparedLayoutTextView parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return parent.getChildAt(index);
    }

    @Override // p000.InterfaceC12798qp0
    public int getChildCount(PreparedLayoutTextView parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return parent.getChildCount();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public PreparedLayoutTextView prepareToRecycleView(S92 reactContext, PreparedLayoutTextView view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        PreparedLayoutTextView preparedLayoutTextView = (PreparedLayoutTextView) super.prepareToRecycleView(reactContext, (S92) view);
        if (preparedLayoutTextView != null) {
            preparedLayoutTextView.f26856a = C12994s00.f56619a;
            preparedLayoutTextView.f26857b = null;
            preparedLayoutTextView.setPreparedLayout(null);
            AbstractC8978Ga2.m2689c0(preparedLayoutTextView);
            preparedLayoutTextView.setOverflow(EnumC9749Uh1.f15650c);
        }
        return preparedLayoutTextView;
    }

    @Override // p000.InterfaceC12798qp0
    public void removeViewAt(PreparedLayoutTextView parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        parent.removeViewAt(index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(PreparedLayoutTextView view, int left, int top, int right, int bottom) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(PreparedLayoutTextView view, Object extraData) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(extraData, "extraData");
        W42 w42 = new W42();
        AbstractC13263th0.m34717h("PreparedLayoutTextViewManager.updateExtraData");
        try {
            PreparedLayout preparedLayout = (PreparedLayout) extraData;
            Layout layout = preparedLayout.f26852a;
            view.setPreparedLayout(preparedLayout);
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                AbstractC10379bz0.m10863o(text, "null cannot be cast to non-null type android.text.Spanned");
                IC1 ic1 = new IC1((Spanned) text);
                if (ic1.f6236a.size() <= 0) {
                    ic1 = null;
                }
                view.setTag(2131361846, ic1);
                int i = JC1.f6956y;
                AbstractC13935xn2.m35857q(view, new JC1(view, view.getImportantForAccessibility(), view.isFocusable()));
            }
            IK1.m3472U(w42, null);
        } finally {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(PreparedLayoutTextView view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        InterfaceC10100aF1 interfaceC10100aF1 = stateWrapper instanceof InterfaceC10100aF1 ? (InterfaceC10100aF1) stateWrapper : null;
        if (interfaceC10100aF1 != null) {
            return interfaceC10100aF1.getStateDataReference();
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(PreparedLayoutTextView view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        int i = JC1.f6956y;
        R81.m6220R(view, view.getImportantForAccessibility(), view.isFocusable());
    }

    public PreparedLayoutTextViewManager(LC1 lc1) {
        this.reactTextViewManagerCallback = lc1;
        setupViewRecycling();
    }
}

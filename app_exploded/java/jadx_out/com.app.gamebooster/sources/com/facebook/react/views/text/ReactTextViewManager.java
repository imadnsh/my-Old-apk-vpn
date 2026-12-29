package com.facebook.react.views.text;

import android.text.Spannable;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.AbstractC1676ZI;
import p000.C11398iC1;
import p000.EC1;
import p000.EnumC9749Uh1;
import p000.FC1;
import p000.GC1;
import p000.H02;
import p000.H82;
import p000.IC1;
import p000.IK1;
import p000.InterfaceC12961rp0;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.JA1;
import p000.JC1;
import p000.KC1;
import p000.LC1;
import p000.R81;
import p000.S92;
import p000.W42;

@InterfaceC13840xA1(name = "RCTText")
@Metadata(m32049d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0017\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001EB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010!\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b!\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b'\u0010\u001aJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J)\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J7\u0010;\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u00109\u001a\u0002062\u0006\u0010:\u001a\u000206H\u0016¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0007¨\u0006F"}, m32050d2 = {"Lcom/facebook/react/views/text/ReactTextViewManager;", "Lcom/facebook/react/views/text/ReactTextAnchorViewManager;", "LEC1;", "Lrp0;", "LLC1;", "reactTextViewManagerCallback", "<init>", "(LLC1;)V", "LGC1;", AdaptyUiEventListener.VIEW, "LiC1;", "props", "LCV0;", "state", "", "getReactTextUpdate", "(LGC1;LiC1;LCV0;)Ljava/lang/Object;", "LS92;", "reactContext", "prepareToRecycleView", "(LS92;LGC1;)LGC1;", "", "getName", "()Ljava/lang/String;", "LTi2;", "updateViewAccessibility", "(LGC1;)V", "context", "createViewInstance", "(LS92;)LGC1;", "extraData", "updateExtraData", "(LGC1;Ljava/lang/Object;)V", "createShadowNodeInstance", "()LEC1;", "(LLC1;)LEC1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "onAfterUpdateTransaction", "", "needsCustomLayoutForChildren", "()Z", "Lt02;", "stateWrapper", "updateState", "(LGC1;LiC1;Lt02;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "", "left", "top", "right", "bottom", "setPadding", "(LGC1;IIII)V", "overflow", "setOverflow", "(LGC1;Ljava/lang/String;)V", "LLC1;", "getReactTextViewManagerCallback", "()LLC1;", "setReactTextViewManagerCallback", "Companion", "KC1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ReactTextViewManager extends ReactTextAnchorViewManager<EC1> implements InterfaceC12961rp0, LC1 {
    public static final KC1 Companion = new KC1();
    public static final String REACT_CLASS = "RCTText";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private LC1 reactTextViewManagerCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        if (r1 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        r8 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        r8 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r1 != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object getReactTextUpdate(p000.GC1 r12, p000.C11398iC1 r13, p000.CV0 r14) {
        /*
            r11 = this;
            r0 = 0
            CV0 r1 = r14.mo1214A(r0)
            r2 = 1
            CV0 r14 = r14.mo1214A(r2)
            ib r3 = p000.AbstractC10575d92.f43181a
            android.content.Context r3 = r12.getContext()
            java.lang.String r4 = "getContext(...)"
            p000.AbstractC10379bz0.m10864p(r3, r4)
            LC1 r4 = r11.reactTextViewManagerCallback
            android.text.Spannable r6 = p000.AbstractC10575d92.m28778g(r3, r1, r4)
            r12.setSpanned(r6)
            r3 = 6
            double r3 = r14.getDouble(r3)
            float r3 = (float) r3
            r12.setMinimumFontSize(r3)
            r3 = 2
            java.lang.String r14 = r14.getString(r3)
            if (r14 == 0) goto L3e
            java.lang.String r4 = "balanced"
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L42
            java.lang.String r4 = "simple"
            boolean r14 = r14.equals(r4)
            if (r14 != 0) goto L40
        L3e:
            r9 = r2
            goto L43
        L40:
            r9 = r0
            goto L43
        L42:
            r9 = r3
        L43:
            int r12 = r12.getJustificationMode()
            FC1 r5 = new FC1
            java.lang.String r14 = p000.AbstractC10575d92.m28780i(r1)
            android.text.Layout$Alignment r14 = p000.AbstractC10575d92.m28779h(r1, r6, r14)
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            int r4 = r6.length()
            boolean r1 = r1.isRtl(r6, r0, r4)
            int[] r4 = p000.AbstractC10411c92.f22298a
            int r14 = r14.ordinal()
            r14 = r4[r14]
            r4 = 5
            r7 = 3
            if (r14 == r2) goto L79
            if (r14 == r3) goto L73
            if (r14 != r7) goto L6d
            r8 = r2
            goto L7c
        L6d:
            kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
            r12.<init>()
            throw r12
        L73:
            if (r1 == 0) goto L77
        L75:
            r8 = r7
            goto L7c
        L77:
            r8 = r4
            goto L7c
        L79:
            if (r1 == 0) goto L75
            goto L77
        L7c:
            java.lang.String r14 = "textAlign"
            boolean r14 = r13.m30255c(r14)
            if (r14 != 0) goto L86
            r10 = r12
            goto L95
        L86:
            java.lang.String r12 = r13.m30254b()
            java.lang.String r13 = "justify"
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L94
            r10 = r2
            goto L95
        L94:
            r10 = r0
        L95:
            r7 = -1
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.getReactTextUpdate(GC1, iC1, CV0):java.lang.Object");
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(AbstractC11112gW0.m29787f0(new Pair("topTextLayout", AbstractC0804Lz.m4599p("registrationName", "onTextLayout"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTText";
    }

    public final LC1 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<EC1> getShadowNodeClass() {
        return EC1.class;
    }

    @Override // p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // p000.LC1
    public void onPostProcessSpannable(Spannable text) {
        AbstractC10379bz0.m10865q(text, "text");
        LC1 lc1 = this.reactTextViewManagerCallback;
        if (lc1 != null) {
            lc1.onPostProcessSpannable(text);
        }
    }

    @InterfaceC13680wB1(name = "overflow")
    public final void setOverflow(GC1 view, String overflow) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverflow(overflow);
    }

    public final void setReactTextViewManagerCallback(LC1 lc1) {
        this.reactTextViewManagerCallback = lc1;
    }

    public /* synthetic */ ReactTextViewManager(LC1 lc1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : lc1);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public EC1 createShadowNodeInstance() {
        return new EC1(this.reactTextViewManagerCallback);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public GC1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        GC1 gc1 = new GC1(context, null);
        gc1.f4848r = EnumC9749Uh1.f15649b;
        gc1.m2513h();
        return gc1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(GC1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((ReactTextViewManager) view);
        view.setEllipsize((view.f4839i == Integer.MAX_VALUE || view.f4841k) ? null : view.f4840j);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public GC1 prepareToRecycleView(S92 reactContext, GC1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        GC1 gc1 = (GC1) super.prepareToRecycleView(reactContext, (S92) view);
        if (gc1 != null) {
            gc1.m2514i();
            setSelectionColor$ReactAndroid_release(gc1, null);
        }
        return gc1;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(GC1 view, int left, int top, int right, int bottom) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(GC1 view, Object extraData) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(extraData, "extraData");
        W42 w42 = new W42();
        AbstractC13263th0.m34717h("ReactTextViewManager.updateExtraData");
        try {
            FC1 fc1 = (FC1) extraData;
            Spannable spannable = fc1.f4089a;
            if (fc1.f4091c) {
                int i = H82.f5501a;
                H02.m2915N(spannable, view);
            }
            view.setText(fc1);
            IC1 ic1 = new IC1(spannable);
            if (ic1.f6236a.size() <= 0) {
                ic1 = null;
            }
            view.setTag(2131361846, ic1);
            int i2 = JC1.f6956y;
            AbstractC13935xn2.m35857q(view, new JC1(view, view.getImportantForAccessibility(), view.isFocusable()));
            IK1.m3472U(w42, null);
        } finally {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(GC1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        W42 w42 = new W42();
        AbstractC13263th0.m34717h("ReactTextViewManager.updateState");
        try {
            ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
            Object reactTextUpdate = stateDataMapBuffer != null ? getReactTextUpdate(view, props, stateDataMapBuffer) : null;
            IK1.m3472U(w42, null);
            return reactTextUpdate;
        } finally {
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(GC1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        int i = JC1.f6956y;
        R81.m6220R(view, view.getImportantForAccessibility(), view.isFocusable());
    }

    public ReactTextViewManager(LC1 lc1) {
        this.reactTextViewManagerCallback = lc1;
        if (((JA1) AbstractC1676ZI.f19141f).enableViewRecyclingForText()) {
            setupViewRecycling();
        }
    }

    public EC1 createShadowNodeInstance(LC1 reactTextViewManagerCallback) {
        return new EC1(reactTextViewManagerCallback);
    }
}

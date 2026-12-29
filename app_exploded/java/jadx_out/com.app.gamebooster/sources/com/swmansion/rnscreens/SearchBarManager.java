package com.swmansion.rnscreens;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C12403oO1;
import p000.C13545vO1;
import p000.C7720n9;
import p000.InterfaceC10701dx1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = SearchBarManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001DB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0017H\u0017¢\u0006\u0004\b \u0010\u001aJ!\u0010\"\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\"\u0010\u0016J!\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b$\u0010\u0016J!\u0010%\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b%\u0010\u001eJ!\u0010&\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b&\u0010\u001eJ!\u0010'\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b'\u0010\u001eJ\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0017H\u0017¢\u0006\u0004\b)\u0010\u001aJ\u001b\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020+0*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b.\u0010\u0013J\u0019\u0010/\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b/\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b0\u0010\u0013J!\u00102\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u00101\u001a\u00020\u0017H\u0016¢\u0006\u0004\b2\u0010\u001aJ#\u00104\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u00103\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b4\u0010\u0016J\u0019\u00105\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b5\u0010\u0013J!\u00106\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b6\u0010\u0016J\u001f\u00108\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b8\u0010\u001aJ!\u00109\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u0010\u001aJ#\u0010:\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u00107\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b:\u0010\u0016J#\u0010;\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u00107\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b;\u0010\u0016J#\u0010<\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u00107\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b<\u0010\u0016J#\u0010=\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u00107\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b=\u0010\u001eJ\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\tH\u0002¢\u0006\u0004\b?\u0010@R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, m32050d2 = {"Lcom/swmansion/rnscreens/SearchBarManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LvO1;", "Ldx1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LvO1;", AdaptyUiEventListener.VIEW, "LTi2;", "onAfterUpdateTransaction", "(LvO1;)V", "autoCapitalize", "setAutoCapitalize", "(LvO1;Ljava/lang/String;)V", "", "autoFocus", "setAutoFocus", "(LvO1;Z)V", "", C5126m4.i.f35949V, "setBarTintColor", "(LvO1;Ljava/lang/Integer;)V", "disableBackButtonOverride", "setDisableBackButtonOverride", "inputType", "setInputType", "placeholder", "setPlaceholder", "setTextColor", "setHeaderIconColor", "setHintTextColor", "shouldShowHintSearchIcon", "setShouldShowHintSearchIcon", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "blur", "focus", "clearText", "flag", "toggleCancelButton", "text", "setText", "cancelSearch", "setPlacement", "value", "setAllowToolbarIntegration", "setHideWhenScrolling", "setObscureBackground", "setHideNavigationBar", "setCancelButtonText", "setTintColor", "propName", "logNotAvailable", "(Ljava/lang/String;)V", "delegate", "LUn2;", "Companion", "oO1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SearchBarManager extends ViewGroupManager<C13545vO1> implements InterfaceC10701dx1 {
    public static final C12403oO1 Companion = new C12403oO1();
    public static final String REACT_CLASS = "RNSSearchBar";
    private final Un2 delegate;

    public SearchBarManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 22);
    }

    private final void logNotAvailable(String propName) {
        AbstractC6925S.m30769z("[RNScreens]", propName + " prop is not available on Android");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10949fW0.m29436i0(new Pair("topSearchBlur", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onSearchBlur"))), new Pair("topChangeText", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onChangeText"))), new Pair("topClose", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onClose"))), new Pair("topSearchFocus", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onSearchFocus"))), new Pair("topOpen", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onOpen"))), new Pair("topSearchButtonPress", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onSearchButtonPress"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p000.InterfaceC10701dx1
    public void blur(C13545vO1 view) {
        if (view != null) {
            view.m35128m();
        }
    }

    @Override // p000.InterfaceC10701dx1
    public void cancelSearch(C13545vO1 view) {
        if (view != null) {
            view.m35129n();
        }
    }

    @Override // p000.InterfaceC10701dx1
    public void clearText(C13545vO1 view) {
        if (view != null) {
            view.m35130o();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C13545vO1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C13545vO1(context);
    }

    @Override // p000.InterfaceC10701dx1
    public void focus(C13545vO1 view) {
        if (view != null) {
            view.m35131p();
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C13545vO1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((SearchBarManager) view);
        view.m35134s();
    }

    @Override // p000.InterfaceC10701dx1
    public void setAllowToolbarIntegration(C13545vO1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        logNotAvailable("allowToolbarIntegration");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r3.equals("none") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if (r3.equals("systemDefault") != false) goto L24;
     */
    @Override // p000.InterfaceC10701dx1
    @p000.InterfaceC13680wB1(name = "autoCapitalize")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAutoCapitalize(p000.C13545vO1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L4a
            int r0 = r3.hashCode()
            switch(r0) {
                case -721225454: goto L39;
                case 3387192: goto L30;
                case 113318569: goto L25;
                case 490141296: goto L1a;
                case 1245424234: goto Lf;
                default: goto Le;
            }
        Le:
            goto L42
        Lf:
            java.lang.String r0 = "characters"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L42
            pO1 r3 = p000.EnumC12567pO1.f54794d
            goto L4c
        L1a:
            java.lang.String r0 = "sentences"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L42
            pO1 r3 = p000.EnumC12567pO1.f54793c
            goto L4c
        L25:
            java.lang.String r0 = "words"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L42
            pO1 r3 = p000.EnumC12567pO1.f54792b
            goto L4c
        L30:
            java.lang.String r0 = "none"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L42
            goto L4a
        L39:
            java.lang.String r0 = "systemDefault"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L42
            goto L4a
        L42:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r3 = "Forbidden auto capitalize value passed"
            r2.<init>(r3)
            throw r2
        L4a:
            pO1 r3 = p000.EnumC12567pO1.f54791a
        L4c:
            r2.setAutoCapitalize(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setAutoCapitalize(vO1, java.lang.String):void");
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(name = "autoFocus")
    public void setAutoFocus(C13545vO1 view, boolean autoFocus) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setAutoFocus(autoFocus);
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(customType = "Color", name = "barTintColor")
    public void setBarTintColor(C13545vO1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTintColor(color);
    }

    @Override // p000.InterfaceC10701dx1
    public void setCancelButtonText(C13545vO1 view, String value) {
        logNotAvailable("cancelButtonText");
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(name = "disableBackButtonOverride")
    public void setDisableBackButtonOverride(C13545vO1 view, boolean disableBackButtonOverride) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setShouldOverrideBackButton(!disableBackButtonOverride);
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(customType = "Color", name = "headerIconColor")
    public void setHeaderIconColor(C13545vO1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setHeaderIconColor(color);
    }

    @Override // p000.InterfaceC10701dx1
    public void setHideNavigationBar(C13545vO1 view, String value) {
        logNotAvailable("hideNavigationBar");
    }

    @Override // p000.InterfaceC10701dx1
    public void setHideWhenScrolling(C13545vO1 view, boolean value) {
        logNotAvailable("hideWhenScrolling");
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(customType = "Color", name = "hintTextColor")
    public void setHintTextColor(C13545vO1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setHintTextColor(color);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (r3.equals("text") != false) goto L21;
     */
    @Override // p000.InterfaceC10701dx1
    @p000.InterfaceC13680wB1(name = "inputType")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setInputType(p000.C13545vO1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L41
            int r0 = r3.hashCode()
            switch(r0) {
                case -1034364087: goto L2e;
                case 3556653: goto L25;
                case 96619420: goto L1a;
                case 106642798: goto Lf;
                default: goto Le;
            }
        Le:
            goto L39
        Lf:
            java.lang.String r0 = "phone"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            sO1 r3 = p000.EnumC13382uO1.f58408b
            goto L43
        L1a:
            java.lang.String r0 = "email"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            qO1 r3 = p000.EnumC13382uO1.f58410d
            goto L43
        L25:
            java.lang.String r0 = "text"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            goto L41
        L2e:
            java.lang.String r0 = "number"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L39
            rO1 r3 = p000.EnumC13382uO1.f58409c
            goto L43
        L39:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r3 = "Forbidden input type value"
            r2.<init>(r3)
            throw r2
        L41:
            tO1 r3 = p000.EnumC13382uO1.f58407a
        L43:
            r2.setInputType(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setInputType(vO1, java.lang.String):void");
    }

    @Override // p000.InterfaceC10701dx1
    public void setObscureBackground(C13545vO1 view, String value) {
        logNotAvailable("obscureBackground");
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(name = "placeholder")
    public void setPlaceholder(C13545vO1 view, String placeholder) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (placeholder != null) {
            view.setPlaceholder(placeholder);
        }
    }

    @Override // p000.InterfaceC10701dx1
    public void setPlacement(C13545vO1 view, String placeholder) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        logNotAvailable("setPlacement");
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(name = "shouldShowHintSearchIcon")
    public void setShouldShowHintSearchIcon(C13545vO1 view, boolean shouldShowHintSearchIcon) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setShouldShowHintSearchIcon(shouldShowHintSearchIcon);
    }

    @Override // p000.InterfaceC10701dx1
    public void setText(C13545vO1 view, String text) {
        if (view != null) {
            view.m35132q(text);
        }
    }

    @Override // p000.InterfaceC10701dx1
    @InterfaceC13680wB1(customType = "Color", name = "textColor")
    public void setTextColor(C13545vO1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTextColor(color);
    }

    @Override // p000.InterfaceC10701dx1
    public void setTintColor(C13545vO1 view, Integer value) {
        logNotAvailable("tintColor");
    }

    @Override // p000.InterfaceC10701dx1
    public void toggleCancelButton(C13545vO1 view, boolean flag) {
    }
}

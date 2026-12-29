package p000;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: n9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7720n9 extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ int f52962c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7720n9(BaseViewManager baseViewManager, int i) {
        super(baseViewManager);
        this.f52962c = i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F0 */
    private final void m32589F0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2035671681:
                if (str.equals("synchronousShadowStateUpdatesEnabled")) {
                    c = 0;
                    break;
                }
                break;
            case -1829317469:
                if (str.equals("userInterfaceStyle")) {
                    c = 1;
                    break;
                }
                break;
            case -1822687399:
                if (str.equals("translucent")) {
                    c = 2;
                    break;
                }
                break;
            case -1799367701:
                if (str.equals("titleColor")) {
                    c = 3;
                    break;
                }
                break;
            case -1795707688:
                if (str.equals("blurEffect")) {
                    c = 4;
                    break;
                }
                break;
            case -1774658170:
                if (str.equals("largeTitleColor")) {
                    c = 5;
                    break;
                }
                break;
            case -1715368693:
                if (str.equals("titleFontFamily")) {
                    c = 6;
                    break;
                }
                break;
            case -1503810304:
                if (str.equals("disableBackButtonMenu")) {
                    c = 7;
                    break;
                }
                break;
            case -1225100257:
                if (str.equals("titleFontWeight")) {
                    c = '\b';
                    break;
                }
                break;
            case -1217487446:
                if (str.equals("hidden")) {
                    c = '\t';
                    break;
                }
                break;
            case -1094575123:
                if (str.equals("largeTitleFontSize")) {
                    c = '\n';
                    break;
                }
                break;
            case -1093089076:
                if (str.equals("backButtonDisplayMode")) {
                    c = 11;
                    break;
                }
                break;
            case -1063138943:
                if (str.equals("backTitleVisible")) {
                    c = '\f';
                    break;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    c = '\r';
                    break;
                }
                break;
            case -389245640:
                if (str.equals("largeTitleBackgroundColor")) {
                    c = 14;
                    break;
                }
                break;
            case -140063148:
                if (str.equals("backButtonInCustomView")) {
                    c = 15;
                    break;
                }
                break;
            case 347216:
                if (str.equals("largeTitleFontFamily")) {
                    c = 16;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 17;
                    break;
                }
                break;
            case 110371416:
                if (str.equals(C5126m4.i.f35925G0)) {
                    c = 18;
                    break;
                }
                break;
            case 183888321:
                if (str.equals("backTitleFontSize")) {
                    c = 19;
                    break;
                }
                break;
            case 243070244:
                if (str.equals("backTitleFontFamily")) {
                    c = 20;
                    break;
                }
                break;
            case 339462402:
                if (str.equals("hideShadow")) {
                    c = 21;
                    break;
                }
                break;
            case 490615652:
                if (str.equals("largeTitleFontWeight")) {
                    c = 22;
                    break;
                }
                break;
            case 946001674:
                if (str.equals("headerRightBarButtonItems")) {
                    c = 23;
                    break;
                }
                break;
            case 1038753243:
                if (str.equals("hideBackButton")) {
                    c = 24;
                    break;
                }
                break;
            case 1249557231:
                if (str.equals("headerLeftBarButtonItems")) {
                    c = 25;
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    c = 26;
                    break;
                }
                break;
            case 1324688817:
                if (str.equals("backTitle")) {
                    c = 27;
                    break;
                }
                break;
            case 1518161768:
                if (str.equals("titleFontSize")) {
                    c = 28;
                    break;
                }
                break;
            case 1564506303:
                if (str.equals("largeTitleHideShadow")) {
                    c = 29;
                    break;
                }
                break;
            case 2029798365:
                if (str.equals("largeTitle")) {
                    c = 30;
                    break;
                }
                break;
            case 2099541337:
                if (str.equals("topInsetEnabled")) {
                    c = 31;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((InterfaceC10211ax1) baseViewManager).setSynchronousShadowStateUpdatesEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((InterfaceC10211ax1) baseViewManager).setUserInterfaceStyle(view, (String) obj);
                break;
            case 2:
                ((InterfaceC10211ax1) baseViewManager).setTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((InterfaceC10211ax1) baseViewManager).setTitleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 4:
                ((InterfaceC10211ax1) baseViewManager).setBlurEffect(view, (String) obj);
                break;
            case 5:
                ((InterfaceC10211ax1) baseViewManager).setLargeTitleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((InterfaceC10211ax1) baseViewManager).setTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC10211ax1) baseViewManager).setDisableBackButtonMenu(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\b':
                ((InterfaceC10211ax1) baseViewManager).setTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case '\t':
                ((InterfaceC10211ax1) baseViewManager).setHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\n':
                ((InterfaceC10211ax1) baseViewManager).setLargeTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 11:
                ((InterfaceC10211ax1) baseViewManager).setBackButtonDisplayMode(view, (String) obj);
                break;
            case '\f':
                ((InterfaceC10211ax1) baseViewManager).setBackTitleVisible(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '\r':
                ((InterfaceC10211ax1) baseViewManager).setDirection(view, (String) obj);
                break;
            case 14:
                ((InterfaceC10211ax1) baseViewManager).setLargeTitleBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 15:
                ((InterfaceC10211ax1) baseViewManager).setBackButtonInCustomView(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 16:
                ((InterfaceC10211ax1) baseViewManager).setLargeTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((InterfaceC10211ax1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((InterfaceC10211ax1) baseViewManager).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((InterfaceC10211ax1) baseViewManager).setBackTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 20:
                ((InterfaceC10211ax1) baseViewManager).setBackTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 21:
                ((InterfaceC10211ax1) baseViewManager).setHideShadow(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 22:
                ((InterfaceC10211ax1) baseViewManager).setLargeTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case 23:
                ((InterfaceC10211ax1) baseViewManager).setHeaderRightBarButtonItems(view, (ReadableArray) obj);
                break;
            case 24:
                ((InterfaceC10211ax1) baseViewManager).setHideBackButton(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 25:
                ((InterfaceC10211ax1) baseViewManager).setHeaderLeftBarButtonItems(view, (ReadableArray) obj);
                break;
            case 26:
                ((InterfaceC10211ax1) baseViewManager).setBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 27:
                ((InterfaceC10211ax1) baseViewManager).setBackTitle(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((InterfaceC10211ax1) baseViewManager).setTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((InterfaceC10211ax1) baseViewManager).setLargeTitleHideShadow(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 30:
                ((InterfaceC10211ax1) baseViewManager).setLargeTitle(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((InterfaceC10211ax1) baseViewManager).setTopInsetEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: G0 */
    private final void m32590G0(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1619312835:
                if (str.equals("hideNavigationBar")) {
                    c = 0;
                    break;
                }
                break;
            case -1465798051:
                if (str.equals("headerIconColor")) {
                    c = 1;
                    break;
                }
                break;
            case -1339545093:
                if (str.equals("autoCapitalize")) {
                    c = 2;
                    break;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    c = 3;
                    break;
                }
                break;
            case -336520619:
                if (str.equals("barTintColor")) {
                    c = 4;
                    break;
                }
                break;
            case -256845969:
                if (str.equals("hintTextColor")) {
                    c = 5;
                    break;
                }
                break;
            case -186579527:
                if (str.equals("hideWhenScrolling")) {
                    c = 6;
                    break;
                }
                break;
            case -146361959:
                if (str.equals("cancelButtonText")) {
                    c = 7;
                    break;
                }
                break;
            case -109380883:
                if (str.equals("disableBackButtonOverride")) {
                    c = '\b';
                    break;
                }
                break;
            case -39414888:
                if (str.equals("shouldShowHintSearchIcon")) {
                    c = '\t';
                    break;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    c = '\n';
                    break;
                }
                break;
            case 1327599912:
                if (str.equals("tintColor")) {
                    c = 11;
                    break;
                }
                break;
            case 1399891586:
                if (str.equals("allowToolbarIntegration")) {
                    c = '\f';
                    break;
                }
                break;
            case 1584806451:
                if (str.equals("obscureBackground")) {
                    c = '\r';
                    break;
                }
                break;
            case 1638055017:
                if (str.equals("autoFocus")) {
                    c = 14;
                    break;
                }
                break;
            case 1706976804:
                if (str.equals("inputType")) {
                    c = 15;
                    break;
                }
                break;
            case 1792938725:
                if (str.equals("placement")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((InterfaceC10701dx1) onLayoutChangeListener).setHideNavigationBar(view, (String) obj);
                break;
            case 1:
                ((InterfaceC10701dx1) onLayoutChangeListener).setHeaderIconColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 2:
                ((InterfaceC10701dx1) onLayoutChangeListener).setAutoCapitalize(view, (String) obj);
                break;
            case 3:
                ((InterfaceC10701dx1) onLayoutChangeListener).setTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 4:
                ((InterfaceC10701dx1) onLayoutChangeListener).setBarTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((InterfaceC10701dx1) onLayoutChangeListener).setHintTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((InterfaceC10701dx1) onLayoutChangeListener).setHideWhenScrolling(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 7:
                ((InterfaceC10701dx1) onLayoutChangeListener).setCancelButtonText(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((InterfaceC10701dx1) onLayoutChangeListener).setDisableBackButtonOverride(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\t':
                ((InterfaceC10701dx1) onLayoutChangeListener).setShouldShowHintSearchIcon(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '\n':
                ((InterfaceC10701dx1) onLayoutChangeListener).setPlaceholder(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((InterfaceC10701dx1) onLayoutChangeListener).setTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case '\f':
                ((InterfaceC10701dx1) onLayoutChangeListener).setAllowToolbarIntegration(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '\r':
                ((InterfaceC10701dx1) onLayoutChangeListener).setObscureBackground(view, (String) obj);
                break;
            case 14:
                ((InterfaceC10701dx1) onLayoutChangeListener).setAutoFocus(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 15:
                ((InterfaceC10701dx1) onLayoutChangeListener).setInputType(view, obj != null ? (String) obj : null);
                break;
            case 16:
                ((InterfaceC10701dx1) onLayoutChangeListener).setPlacement(view, (String) obj);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: H0 */
    private final void m32591H0(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1873119606:
                if (str.equals("tabBarTintColor")) {
                    c = 0;
                    break;
                }
                break;
            case -1716883528:
                if (str.equals("tabBarItemLabelVisibilityMode")) {
                    c = 1;
                    break;
                }
                break;
            case -1583805635:
                if (str.equals("tabBarControllerMode")) {
                    c = 2;
                    break;
                }
                break;
            case -1167805191:
                if (str.equals("tabBarItemIconColor")) {
                    c = 3;
                    break;
                }
                break;
            case -1140765365:
                if (str.equals("tabBarItemActiveIndicatorColor")) {
                    c = 4;
                    break;
                }
                break;
            case -727132909:
                if (str.equals("tabBarItemTitleFontColorActive")) {
                    c = 5;
                    break;
                }
                break;
            case -149697865:
                if (str.equals("tabBarBackgroundColor")) {
                    c = 6;
                    break;
                }
                break;
            case -141083017:
                if (str.equals("tabBarItemTitleFontSize")) {
                    c = 7;
                    break;
                }
                break;
            case -93216851:
                if (str.equals("tabBarItemTitleFontColor")) {
                    c = '\b';
                    break;
                }
                break;
            case -78279173:
                if (str.equals("tabBarItemTitleFontStyle")) {
                    c = '\t';
                    break;
                }
                break;
            case 144476014:
                if (str.equals("tabBarMinimizeBehavior")) {
                    c = '\n';
                    break;
                }
                break;
            case 278168456:
                if (str.equals("tabBarHidden")) {
                    c = 11;
                    break;
                }
                break;
            case 595595083:
                if (str.equals("nativeContainerBackgroundColor")) {
                    c = '\f';
                    break;
                }
                break;
            case 676974377:
                if (str.equals("tabBarItemActiveIndicatorEnabled")) {
                    c = '\r';
                    break;
                }
                break;
            case 697418079:
                if (str.equals("tabBarItemIconColorActive")) {
                    c = 14;
                    break;
                }
                break;
            case 1458977038:
                if (str.equals("controlNavigationStateInJS")) {
                    c = 15;
                    break;
                }
                break;
            case 1478227034:
                if (str.equals("tabBarItemTitleFontFamily")) {
                    c = 16;
                    break;
                }
                break;
            case 1935822306:
                if (str.equals("tabBarItemRippleColor")) {
                    c = 17;
                    break;
                }
                break;
            case 1968495470:
                if (str.equals("tabBarItemTitleFontWeight")) {
                    c = 18;
                    break;
                }
                break;
            case 2018161757:
                if (str.equals("tabBarItemTitleFontSizeActive")) {
                    c = 19;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 1:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemLabelVisibilityMode(view, (String) obj);
                break;
            case 2:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarControllerMode(view, (String) obj);
                break;
            case 3:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemIconColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 4:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemActiveIndicatorColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemTitleFontColorActive(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 7:
                InterfaceC11027fx1 interfaceC11027fx1 = (InterfaceC11027fx1) onLayoutChangeListener;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC11027fx1.setTabBarItemTitleFontSize(view, f);
                break;
            case '\b':
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemTitleFontColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case '\t':
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemTitleFontStyle(view, obj != null ? (String) obj : null);
                break;
            case '\n':
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarMinimizeBehavior(view, (String) obj);
                break;
            case 11:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\f':
                ((InterfaceC11027fx1) onLayoutChangeListener).setNativeContainerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case '\r':
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemActiveIndicatorEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 14:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemIconColorActive(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 15:
                ((InterfaceC11027fx1) onLayoutChangeListener).setControlNavigationStateInJS(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 16:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemRippleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((InterfaceC11027fx1) onLayoutChangeListener).setTabBarItemTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case 19:
                InterfaceC11027fx1 interfaceC11027fx12 = (InterfaceC11027fx1) onLayoutChangeListener;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC11027fx12.setTabBarItemTitleFontSizeActive(view, f);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: I0 */
    private final void m32592I0(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1991728986:
                if (str.equals("bottomScrollEdgeEffect")) {
                    c = 0;
                    break;
                }
                break;
            case -1871891504:
                if (str.equals("topScrollEdgeEffect")) {
                    c = 1;
                    break;
                }
                break;
            case -1829317469:
                if (str.equals("userInterfaceStyle")) {
                    c = 2;
                    break;
                }
                break;
            case -1791070590:
                if (str.equals("leftScrollEdgeEffect")) {
                    c = 3;
                    break;
                }
                break;
            case -1770963447:
                if (str.equals("specialEffects")) {
                    c = 4;
                    break;
                }
                break;
            case -1628518761:
                if (str.equals("rightScrollEdgeEffect")) {
                    c = 5;
                    break;
                }
                break;
            case -1559978286:
                if (str.equals("iconResourceName")) {
                    c = 6;
                    break;
                }
                break;
            case -1439500848:
                if (str.equals(C5126m4.i.f35979n)) {
                    c = 7;
                    break;
                }
                break;
            case -1270820115:
                if (str.equals("isFocused")) {
                    c = '\b';
                    break;
                }
                break;
            case -1186468415:
                if (str.equals("overrideScrollViewContentInsetAdjustmentBehavior")) {
                    c = '\t';
                    break;
                }
                break;
            case -1167193694:
                if (str.equals("isTitleUndefined")) {
                    c = '\n';
                    break;
                }
                break;
            case -881409398:
                if (str.equals("tabKey")) {
                    c = 11;
                    break;
                }
                break;
            case -776576227:
                if (str.equals("iconImageSource")) {
                    c = '\f';
                    break;
                }
                break;
            case -737911981:
                if (str.equals("iconType")) {
                    c = '\r';
                    break;
                }
                break;
            case -558395241:
                if (str.equals("tabBarItemAccessibilityLabel")) {
                    c = 14;
                    break;
                }
                break;
            case -270334418:
                if (str.equals("scrollEdgeAppearance")) {
                    c = 15;
                    break;
                }
                break;
            case -10721392:
                if (str.equals("drawableIconResourceName")) {
                    c = 16;
                    break;
                }
                break;
            case 28389121:
                if (str.equals("standardAppearance")) {
                    c = 17;
                    break;
                }
                break;
            case 110371416:
                if (str.equals(C5126m4.i.f35925G0)) {
                    c = 18;
                    break;
                }
                break;
            case 642560482:
                if (str.equals("systemItem")) {
                    c = 19;
                    break;
                }
                break;
            case 1001537282:
                if (str.equals("selectedIconImageSource")) {
                    c = 20;
                    break;
                }
                break;
            case 1072026510:
                if (str.equals("badgeValue")) {
                    c = 21;
                    break;
                }
                break;
            case 1519110851:
                if (str.equals("tabBarItemBadgeBackgroundColor")) {
                    c = 22;
                    break;
                }
                break;
            case 1577043198:
                if (str.equals("tabBarItemTestID")) {
                    c = 23;
                    break;
                }
                break;
            case 1595935908:
                if (str.equals("tabBarItemBadgeTextColor")) {
                    c = 24;
                    break;
                }
                break;
            case 2021932941:
                if (str.equals("selectedIconResourceName")) {
                    c = 25;
                    break;
                }
                break;
            case 2109188258:
                if (str.equals("imageIconResource")) {
                    c = 26;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((InterfaceC11190gx1) onLayoutChangeListener).setBottomScrollEdgeEffect(view, (String) obj);
                break;
            case 1:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTopScrollEdgeEffect(view, (String) obj);
                break;
            case 2:
                ((InterfaceC11190gx1) onLayoutChangeListener).setUserInterfaceStyle(view, (String) obj);
                break;
            case 3:
                ((InterfaceC11190gx1) onLayoutChangeListener).setLeftScrollEdgeEffect(view, (String) obj);
                break;
            case 4:
                ((InterfaceC11190gx1) onLayoutChangeListener).setSpecialEffects(view, (ReadableMap) obj);
                break;
            case 5:
                ((InterfaceC11190gx1) onLayoutChangeListener).setRightScrollEdgeEffect(view, (String) obj);
                break;
            case 6:
                ((InterfaceC11190gx1) onLayoutChangeListener).setIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC11190gx1) onLayoutChangeListener).setOrientation(view, (String) obj);
                break;
            case '\b':
                ((InterfaceC11190gx1) onLayoutChangeListener).setIsFocused(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\t':
                ((InterfaceC11190gx1) onLayoutChangeListener).setOverrideScrollViewContentInsetAdjustmentBehavior(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '\n':
                ((InterfaceC11190gx1) onLayoutChangeListener).setIsTitleUndefined(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 11:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTabKey(view, obj != null ? (String) obj : null);
                break;
            case '\f':
                ((InterfaceC11190gx1) onLayoutChangeListener).setIconImageSource(view, (ReadableMap) obj);
                break;
            case '\r':
                ((InterfaceC11190gx1) onLayoutChangeListener).setIconType(view, (String) obj);
                break;
            case 14:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTabBarItemAccessibilityLabel(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((InterfaceC11190gx1) onLayoutChangeListener).setScrollEdgeAppearance(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC11190gx1) onLayoutChangeListener).setDrawableIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((InterfaceC11190gx1) onLayoutChangeListener).setStandardAppearance(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((InterfaceC11190gx1) onLayoutChangeListener).setSystemItem(view, (String) obj);
                break;
            case 20:
                ((InterfaceC11190gx1) onLayoutChangeListener).setSelectedIconImageSource(view, (ReadableMap) obj);
                break;
            case 21:
                ((InterfaceC11190gx1) onLayoutChangeListener).setBadgeValue(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTabBarItemBadgeBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 23:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTabBarItemTestID(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((InterfaceC11190gx1) onLayoutChangeListener).setTabBarItemBadgeTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 25:
                ((InterfaceC11190gx1) onLayoutChangeListener).setSelectedIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 26:
                ((InterfaceC11190gx1) onLayoutChangeListener).setImageIconResource(view, (ReadableMap) obj);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J0 */
    private final void m32593J0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 2;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 3;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 4;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 5;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 6;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = 7;
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\b';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\t';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = '\n';
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = 11;
                    break;
                }
                break;
            case ASSET_WRITE_ERROR_VALUE:
                if (str.equals(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ)) {
                    c = '\f';
                    break;
                }
                break;
            case 3189:
                if (str.equals("cx")) {
                    c = '\r';
                    break;
                }
                break;
            case 3190:
                if (str.equals("cy")) {
                    c = 14;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = 15;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 16;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 17;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 18;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 19;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 20;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 21;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 22;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 23;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 24;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 25;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 26;
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = 27;
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 28;
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = 29;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC11353hx1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((InterfaceC11353hx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 3:
                ((InterfaceC11353hx1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC11353hx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC11353hx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC11353hx1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((InterfaceC11353hx1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\b':
                ((InterfaceC11353hx1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\t':
                ((InterfaceC11353hx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case '\n':
                ((InterfaceC11353hx1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                InterfaceC11353hx1 interfaceC11353hx1 = (InterfaceC11353hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC11353hx1.setStrokeDashoffset(view, f);
                break;
            case '\f':
                ((InterfaceC11353hx1) baseViewManager).setR(view, new DynamicFromObject(obj));
                break;
            case '\r':
                ((InterfaceC11353hx1) baseViewManager).setCx(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC11353hx1) baseViewManager).setCy(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC11353hx1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((InterfaceC11353hx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((InterfaceC11353hx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 18:
                InterfaceC11353hx1 interfaceC11353hx12 = (InterfaceC11353hx1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC11353hx12.setStrokeMiterlimit(view, f);
                break;
            case 19:
                ((InterfaceC11353hx1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 20:
                ((InterfaceC11353hx1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 21:
                ((InterfaceC11353hx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((InterfaceC11353hx1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((InterfaceC11353hx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((InterfaceC11353hx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 25:
                ((InterfaceC11353hx1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((InterfaceC11353hx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((InterfaceC11353hx1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((InterfaceC11353hx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 29:
                ((InterfaceC11353hx1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K0 */
    private final void m32594K0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    c = 0;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 1;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 2;
                    break;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    c = 3;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 4;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 5;
                    break;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    c = 6;
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c = 7;
                    break;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    c = '\b';
                    break;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    c = '\t';
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = '\n';
                    break;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    c = 11;
                    break;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    c = '\f';
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c = '\r';
                    break;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    c = 14;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 15;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 16;
                    break;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    c = 17;
                    break;
                }
                break;
            case 94842723:
                if (str.equals(C5126m4.i.f35949V)) {
                    c = 18;
                    break;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    c = 19;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 20;
                    break;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    c = 21;
                    break;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    c = 22;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = 23;
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = 24;
                    break;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    c = 25;
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = 26;
                    break;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    c = 27;
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 28;
                    break;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    c = 29;
                    break;
                }
                break;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (c) {
            case 0:
                ((InterfaceC11516ix1) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((InterfaceC11516ix1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 3:
                ((InterfaceC11516ix1) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 4:
                ((InterfaceC11516ix1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC11516ix1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC11516ix1) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((InterfaceC11516ix1) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case '\b':
                ((InterfaceC11516ix1) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case '\t':
                ((InterfaceC11516ix1) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\n':
                ((InterfaceC11516ix1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((InterfaceC11516ix1) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case '\f':
                InterfaceC11516ix1 interfaceC11516ix1 = (InterfaceC11516ix1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC11516ix1.setStrokeDashoffset(view, f);
                break;
            case '\r':
                ((InterfaceC11516ix1) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((InterfaceC11516ix1) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((InterfaceC11516ix1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 16:
                ((InterfaceC11516ix1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 17:
                InterfaceC11516ix1 interfaceC11516ix12 = (InterfaceC11516ix1) baseViewManager;
                if (obj != null) {
                    f = ((Double) obj).floatValue();
                }
                interfaceC11516ix12.setStrokeMiterlimit(view, f);
                break;
            case 18:
                ((InterfaceC11516ix1) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 19:
                ((InterfaceC11516ix1) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 20:
                ((InterfaceC11516ix1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 21:
                ((InterfaceC11516ix1) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((InterfaceC11516ix1) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((InterfaceC11516ix1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((InterfaceC11516ix1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 25:
                ((InterfaceC11516ix1) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((InterfaceC11516ix1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((InterfaceC11516ix1) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((InterfaceC11516ix1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 29:
                ((InterfaceC11516ix1) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L0 */
    private final void m32595L0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 0;
                    break;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    c = 1;
                    break;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    c = 2;
                    break;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    c = 3;
                    break;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    c = 4;
                    break;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    c = 5;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 6;
                    break;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    c = 7;
                    break;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    c = '\b';
                    break;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    c = '\t';
                    break;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    c = '\n';
                    break;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                baseViewManager.setOpacity(view, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case 1:
                ((InterfaceC11679jx1) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 2:
                ((InterfaceC11679jx1) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 3:
                ((InterfaceC11679jx1) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((InterfaceC11679jx1) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((InterfaceC11679jx1) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((InterfaceC11679jx1) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((InterfaceC11679jx1) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((InterfaceC11679jx1) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case '\t':
                ((InterfaceC11679jx1) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case '\n':
                ((InterfaceC11679jx1) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((InterfaceC11679jx1) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1155:0x0b8b, code lost:
    
        if (r31.equals("scrollEnabled") == false) goto L547;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1255:0x121e, code lost:
    
        if (r31.equals("initialPage") == false) goto L1211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1341:0x1324, code lost:
    
        if (r31.equals("animationType") == false) goto L1281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1476:0x1479, code lost:
    
        if (r31.equals("enableMergePathsAndroidForKitKatAndAbove") == false) goto L1373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1562:0x16b1, code lost:
    
        if (r31.equals("placement") == false) goto L1533;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1638:0x1759, code lost:
    
        if (r31.equals("placement") == false) goto L1580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1710:0x189f, code lost:
    
        if (r31.equals("trackColorForTrue") == false) goto L1672;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1766:0x19b5, code lost:
    
        if (r31.equals("size") == false) goto L1738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1826:0x1a68, code lost:
    
        if (r31.equals(com.facebook.react.views.progressbar.ReactProgressBarViewManager.PROP_STYLE) == false) goto L1785;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1868:0x1b44, code lost:
    
        if (r31.equals("drawerLockMode") == false) goto L1849;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x028c, code lost:
    
        if (r31.equals("screenId") == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if (r31.equals("activityMode") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0668, code lost:
    
        if (r31.equals(com.ironsource.C5266r2.f37147e) == false) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x06f5, code lost:
    
        if (r31.equals("foreground") == false) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f5, code lost:
    
        if (r31.equals("hidesSharedBackground") == false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo9R(android.view.View r30, java.lang.String r31, java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 8626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7720n9.mo9R(android.view.View, java.lang.String, java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x018a, code lost:
    
        if (r11.equals("setPage") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01da, code lost:
    
        if (r11.equals("reset") == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0237, code lost:
    
        if (r11.equals("highlightElements") == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0283, code lost:
    
        if (r11.equals("destroyAd") == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        if (r11.equals("setText") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00e5, code lost:
    
        if (r11.equals("clearFormData") == false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo6D(android.view.View r10, java.lang.String r11, com.facebook.react.bridge.ReadableArray r12) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7720n9.mo6D(android.view.View, java.lang.String, com.facebook.react.bridge.ReadableArray):void");
    }
}

package com.adapty.p007ui.internal.p008ui;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC10695dv1;
import p000.AbstractC9028Gz0;
import p000.C11021fv1;
import p000.C1602YC;
import p000.C6548fC;
import p000.D02;
import p000.FB1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC9094Ie0;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000°\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a3\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\u0006\u001a\u00020\u00042\u001a\u0010\t\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\b\"\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\n\u001a\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\"*\u0010\u0015\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00110\u0003j\u0002`\u00140\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\":\u0010\u001a\u001a\"\u0012\u001e\u0012\u001c\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e0\u0003j\u0002`\u00190\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\":\u0010!\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001cj\u0002` 0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u001a\u0010$\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\" \u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018\" \u0010*\u001a\b\u0012\u0004\u0012\u00020#0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\u0018\" \u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010\u0016\u001a\u0004\b.\u0010\u0018\"\"\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010\u0016\u001a\u0004\b1\u0010\u0018\"\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010\u0016\u001a\u0004\b4\u0010\u0018\",\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002050\u000b0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010\u0016\u001a\u0004\b7\u0010\u0018\"0\u0010:\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002080\u000bj\u0002`90\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010\u0016\u001a\u0004\b;\u0010\u0018\"\"\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010\u0016\u001a\u0004\b>\u0010\u0018\"\"\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010\u0016\u001a\u0004\b@\u0010\u0018\",\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00040A0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010\u0016\u001a\u0004\bD\u0010\u0018\" \u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010\u0016\u001a\u0004\bG\u0010\u0018\"4\u0010L\u001a\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001cj\u0002` 8GX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010K\u001a\u0004\bH\u0010I¨\u0006M"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ldv1;", "local", "Lkotlin/Function0;", "LTi2;", "content", "ClearCompositionLocalProvider", "(Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V", "", "locals", "([Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "resolveAssets", "(LXB;I)Ljava/util/Map;", "Lcom/adapty/ui/internal/script/StateAccessor;", "resolveState", "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;", "Lcom/adapty/ui/internal/ui/element/ResolveState;", "LocalResolveState", "Ldv1;", "getLocalResolveState", "()Ldv1;", "Lcom/adapty/ui/internal/ui/element/ResolveAssets;", "LocalResolveAssets", "getLocalResolveAssets", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/text/StringId;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/text/StringWrapper;", "Lcom/adapty/ui/internal/ui/element/ResolveText;", "LocalResolveText", "getLocalResolveText", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "FAKE_NAVIGATOR_ENTRY", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "getFAKE_NAVIGATOR_ENTRY", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "LocalScreenInstance", "getLocalScreenInstance", "LocalNavigatorEntry", "getLocalNavigatorEntry", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", "LocalScreenBundle", "getLocalScreenBundle", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "LocalNavigatorConfig", "getLocalNavigatorConfig", "Lcom/adapty/ui/internal/store/ScrollCommand;", "LocalScrollCommand", "getLocalScrollCommand", "Lcom/adapty/ui/internal/store/TimerSetCommand;", "LocalTimerCommands", "getLocalTimerCommands", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "Lcom/adapty/ui/internal/mapping/element/Texts;", "LocalTexts", "getLocalTexts", "Lcom/adapty/ui/internal/store/FocusCommand;", "LocalFocusCommand", "getLocalFocusCommand", "LocalCurrentFocusId", "getLocalCurrentFocusId", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LocalDispatch", "getLocalDispatch", "", "LocalUiEnabled", "getLocalUiEnabled", "getResolveText", "(LXB;I)LIe0;", "getResolveText$annotations", "()V", "resolveText", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CompositionLocalUtilsKt {
    private static final AbstractC10695dv1 LocalResolveState = new D02(CompositionLocalUtilsKt$LocalResolveState$1.INSTANCE);
    private static final AbstractC10695dv1 LocalResolveAssets = new D02(CompositionLocalUtilsKt$LocalResolveAssets$1.INSTANCE);
    private static final AbstractC10695dv1 LocalResolveText = new D02(CompositionLocalUtilsKt$LocalResolveText$1.INSTANCE);
    private static final NavigationEntry FAKE_NAVIGATOR_ENTRY = new NavigationEntry("fake", "fake", null, "fake", null, 0, 32, null);
    private static final AbstractC10695dv1 LocalScreenInstance = new C1602YC(CompositionLocalUtilsKt$LocalScreenInstance$1.INSTANCE);
    private static final AbstractC10695dv1 LocalNavigatorEntry = new C1602YC(CompositionLocalUtilsKt$LocalNavigatorEntry$1.INSTANCE);
    private static final AbstractC10695dv1 LocalScreenBundle = new C1602YC(CompositionLocalUtilsKt$LocalScreenBundle$1.INSTANCE);
    private static final AbstractC10695dv1 LocalNavigatorConfig = new C1602YC(CompositionLocalUtilsKt$LocalNavigatorConfig$1.INSTANCE);
    private static final AbstractC10695dv1 LocalScrollCommand = new C1602YC(CompositionLocalUtilsKt$LocalScrollCommand$1.INSTANCE);
    private static final AbstractC10695dv1 LocalTimerCommands = new C1602YC(CompositionLocalUtilsKt$LocalTimerCommands$1.INSTANCE);
    private static final AbstractC10695dv1 LocalTexts = new D02(CompositionLocalUtilsKt$LocalTexts$1.INSTANCE);
    private static final AbstractC10695dv1 LocalFocusCommand = new C1602YC(CompositionLocalUtilsKt$LocalFocusCommand$1.INSTANCE);
    private static final AbstractC10695dv1 LocalCurrentFocusId = new C1602YC(CompositionLocalUtilsKt$LocalCurrentFocusId$1.INSTANCE);
    private static final AbstractC10695dv1 LocalDispatch = new C1602YC(CompositionLocalUtilsKt$LocalDispatch$1.INSTANCE);
    private static final AbstractC10695dv1 LocalUiEnabled = new C1602YC(CompositionLocalUtilsKt$LocalUiEnabled$1.INSTANCE);

    public static final <T> void ClearCompositionLocalProvider(AbstractC10695dv1 abstractC10695dv1, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        AbstractC10379bz0.m10865q(abstractC10695dv1, "local");
        AbstractC10379bz0.m10865q(function2, "content");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1200398151);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(abstractC10695dv1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            AbstractC9028Gz0.m2871b(abstractC10695dv1.mo1432a(null), FB1.m2147S(c6548fC, -2022111879, new CompositionLocalUtilsKt$ClearCompositionLocalProvider$1(function2, i2)), c6548fC, 56);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new CompositionLocalUtilsKt$ClearCompositionLocalProvider$2(abstractC10695dv1, function2, i);
    }

    public static final NavigationEntry getFAKE_NAVIGATOR_ENTRY() {
        return FAKE_NAVIGATOR_ENTRY;
    }

    public static final AbstractC10695dv1 getLocalCurrentFocusId() {
        return LocalCurrentFocusId;
    }

    public static final AbstractC10695dv1 getLocalDispatch() {
        return LocalDispatch;
    }

    public static final AbstractC10695dv1 getLocalFocusCommand() {
        return LocalFocusCommand;
    }

    public static final AbstractC10695dv1 getLocalNavigatorConfig() {
        return LocalNavigatorConfig;
    }

    public static final AbstractC10695dv1 getLocalNavigatorEntry() {
        return LocalNavigatorEntry;
    }

    public static final AbstractC10695dv1 getLocalResolveAssets() {
        return LocalResolveAssets;
    }

    public static final AbstractC10695dv1 getLocalResolveState() {
        return LocalResolveState;
    }

    public static final AbstractC10695dv1 getLocalResolveText() {
        return LocalResolveText;
    }

    public static final AbstractC10695dv1 getLocalScreenBundle() {
        return LocalScreenBundle;
    }

    public static final AbstractC10695dv1 getLocalScreenInstance() {
        return LocalScreenInstance;
    }

    public static final AbstractC10695dv1 getLocalScrollCommand() {
        return LocalScrollCommand;
    }

    public static final AbstractC10695dv1 getLocalTexts() {
        return LocalTexts;
    }

    public static final AbstractC10695dv1 getLocalTimerCommands() {
        return LocalTimerCommands;
    }

    public static final AbstractC10695dv1 getLocalUiEnabled() {
        return LocalUiEnabled;
    }

    public static final InterfaceC9094Ie0 getResolveText(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1762689076);
        InterfaceC9094Ie0 interfaceC9094Ie0 = (InterfaceC9094Ie0) c6548fC.m29357j(LocalResolveText);
        c6548fC.m29367p(false);
        return interfaceC9094Ie0;
    }

    @InternalAdaptyApi
    public static /* synthetic */ void getResolveText$annotations() {
    }

    @InternalAdaptyApi
    public static final Map<String, AdaptyUI.FlowConfiguration.Asset> resolveAssets(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1296487416);
        Map<String, AdaptyUI.FlowConfiguration.Asset> map = (Map) ((InterfaceC13254te0) c6548fC.m29357j(LocalResolveAssets)).invoke();
        c6548fC.m29367p(false);
        return map;
    }

    @InternalAdaptyApi
    public static final StateAccessor resolveState(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(868127506);
        StateAccessor stateAccessor = (StateAccessor) ((Function2) c6548fC.m29357j(LocalResolveState)).invoke(c6548fC, 0);
        c6548fC.m29367p(false);
        return stateAccessor;
    }

    public static final void ClearCompositionLocalProvider(AbstractC10695dv1[] abstractC10695dv1Arr, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(abstractC10695dv1Arr, "locals");
        AbstractC10379bz0.m10865q(function2, "content");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-596194483);
        int i2 = (i & 112) == 0 ? (c6548fC.m29353h(function2) ? 32 : 16) | i : i;
        c6548fC.m29334V(-1757211201, Integer.valueOf(abstractC10695dv1Arr.length));
        for (AbstractC10695dv1 abstractC10695dv1 : abstractC10695dv1Arr) {
            i2 |= c6548fC.m29349f(abstractC10695dv1) ? 4 : 0;
        }
        c6548fC.m29367p(false);
        if ((i2 & 14) == 0) {
            i2 |= 2;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            ArrayList arrayList = new ArrayList(abstractC10695dv1Arr.length);
            for (AbstractC10695dv1 abstractC10695dv12 : abstractC10695dv1Arr) {
                AbstractC10379bz0.m10863o(abstractC10695dv12, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
                arrayList.add(abstractC10695dv12.mo1432a(null));
            }
            C11021fv1[] c11021fv1Arr = (C11021fv1[]) arrayList.toArray(new C11021fv1[0]);
            AbstractC9028Gz0.m2873c((C11021fv1[]) Arrays.copyOf(c11021fv1Arr, c11021fv1Arr.length), FB1.m2147S(c6548fC, 1239133837, new CompositionLocalUtilsKt$ClearCompositionLocalProvider$3(function2, i2)), c6548fC, 56);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new CompositionLocalUtilsKt$ClearCompositionLocalProvider$4(abstractC10695dv1Arr, function2, i);
    }
}

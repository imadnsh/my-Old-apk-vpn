package com.facebook.react.views.text;

import android.content.Context;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.BaseViewManager;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8978Ga2;
import p000.AbstractC9783Uy1;
import p000.C11257hN0;
import p000.EnumC0252Dp;
import p000.EnumC0452Gp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.GC1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13843xB1;
import p000.W81;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b,\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001bH\u0001¢\u0006\u0004\b!\u0010\u001eJ!\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b$\u0010\u0016J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\bH\u0001¢\u0006\u0004\b'\u0010\fJ!\u0010,\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b.\u0010\u0016J'\u00104\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u001bH\u0001¢\u0006\u0004\b2\u00103J!\u00107\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b6\u0010\u0016J'\u0010:\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u001bH\u0001¢\u0006\u0004\b9\u00103J)\u0010=\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\bH\u0001¢\u0006\u0004\b?\u0010\fJ\u001f\u0010C\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\bH\u0001¢\u0006\u0004\bB\u0010\fJ!\u0010F\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\bE\u0010\u0016¨\u0006G"}, m32050d2 = {"Lcom/facebook/react/views/text/ReactTextAnchorViewManager;", "LUy1;", "C", "Lcom/facebook/react/uimanager/BaseViewManager;", "LGC1;", "<init>", "()V", AdaptyUiEventListener.VIEW, "", "accessible", "LTi2;", "setAccessible$ReactAndroid_release", "(LGC1;Z)V", "setAccessible", "", "numberOfLines", "setNumberOfLines$ReactAndroid_release", "(LGC1;I)V", "setNumberOfLines", "", "ellipsizeMode", "setEllipsizeMode$ReactAndroid_release", "(LGC1;Ljava/lang/String;)V", "setEllipsizeMode", "adjustsFontSizeToFit", "setAdjustFontSizeToFit$ReactAndroid_release", "setAdjustFontSizeToFit", "", "fontSize", "setFontSize$ReactAndroid_release", "(LGC1;F)V", "setFontSize", "letterSpacing", "setLetterSpacing$ReactAndroid_release", "setLetterSpacing", "textAlignVertical", "setTextAlignVertical$ReactAndroid_release", "setTextAlignVertical", "isSelectable", "setSelectable$ReactAndroid_release", "setSelectable", C5126m4.i.f35949V, "setSelectionColor$ReactAndroid_release", "(LGC1;Ljava/lang/Integer;)V", "setSelectionColor", "frequency", "setAndroidHyphenationFrequency$ReactAndroid_release", "setAndroidHyphenationFrequency", FirebaseAnalytics.Param.INDEX, Snapshot.BORDER_RADIUS, "setBorderRadius$ReactAndroid_release", "(LGC1;IF)V", "setBorderRadius", "borderStyle", "setBorderStyle$ReactAndroid_release", "setBorderStyle", "width", "setBorderWidth$ReactAndroid_release", "setBorderWidth", "setBorderColor$ReactAndroid_release", "(LGC1;ILjava/lang/Integer;)V", "setBorderColor", "includepad", "setIncludeFontPadding$ReactAndroid_release", "setIncludeFontPadding", C5266r2.f37147e, "setDisabled$ReactAndroid_release", "setDisabled", "type", "setDataDetectorType$ReactAndroid_release", "setDataDetectorType", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class ReactTextAnchorViewManager<C extends AbstractC9783Uy1> extends BaseViewManager<GC1, C> {
    @InterfaceC13680wB1(name = "accessible")
    public final void setAccessible$ReactAndroid_release(GC1 view, boolean accessible) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFocusable(accessible);
    }

    @InterfaceC13680wB1(name = "adjustsFontSizeToFit")
    public final void setAdjustFontSizeToFit$ReactAndroid_release(GC1 view, boolean adjustsFontSizeToFit) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setAdjustFontSizeToFit(adjustsFontSizeToFit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r5.equals("none") == false) goto L21;
     */
    @p000.InterfaceC13680wB1(name = "android_hyphenationFrequency")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAndroidHyphenationFrequency$ReactAndroid_release(p000.GC1 r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            r0 = 0
            if (r5 == 0) goto L4f
            int r1 = r5.hashCode()
            r2 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r1 == r2) goto L33
            r2 = 3154575(0x30228f, float:4.420501E-39)
            if (r1 == r2) goto L25
            r2 = 3387192(0x33af38, float:4.746467E-39)
            if (r1 == r2) goto L1c
            goto L3b
        L1c:
            java.lang.String r1 = "none"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L4f
            goto L3b
        L25:
            java.lang.String r1 = "full"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L2e
            goto L3b
        L2e:
            r5 = 2
            r4.setHyphenationFrequency(r5)
            return
        L33:
            java.lang.String r1 = "normal"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L4a
        L3b:
            java.lang.String r1 = "Invalid android_hyphenationFrequency: "
            java.lang.String r5 = r1.concat(r5)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r5)
            r4.setHyphenationFrequency(r0)
            return
        L4a:
            r5 = 1
            r4.setHyphenationFrequency(r5)
            return
        L4f:
            r4.setHyphenationFrequency(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextAnchorViewManager.setAndroidHyphenationFrequency$ReactAndroid_release(GC1, java.lang.String):void");
    }

    @InterfaceC13843xB1(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor$ReactAndroid_release(GC1 view, int index, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2701j0(view, EnumC10453cT0.values()[index], color);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius$ReactAndroid_release(GC1 view, int index, float borderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2703k0(view, EnumC0252Dp.values()[index], Float.isNaN(borderRadius) ? null : new C11257hN0(borderRadius, EnumC11420iN0.f47086a));
    }

    @InterfaceC13680wB1(name = "borderStyle")
    public final void setBorderStyle$ReactAndroid_release(GC1 view, String borderStyle) {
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
    public final void setBorderWidth$ReactAndroid_release(GC1 view, int index, float width) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2707m0(view, EnumC10453cT0.values()[index], Float.valueOf(width));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @InterfaceC13680wB1(name = "dataDetectorType")
    public final void setDataDetectorType$ReactAndroid_release(GC1 view, String type) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (type != null) {
            switch (type.hashCode()) {
                case -1192969641:
                    if (type.equals("phoneNumber")) {
                        view.setLinkifyMask(4);
                        return;
                    }
                    break;
                case 96673:
                    if (type.equals("all")) {
                        view.setLinkifyMask(15);
                        return;
                    }
                    break;
                case 3321850:
                    if (type.equals("link")) {
                        view.setLinkifyMask(1);
                        return;
                    }
                    break;
                case 96619420:
                    if (type.equals(Scopes.EMAIL)) {
                        view.setLinkifyMask(2);
                        return;
                    }
                    break;
            }
        }
        view.setLinkifyMask(0);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = C5266r2.f37147e)
    public final void setDisabled$ReactAndroid_release(GC1 view, boolean disabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r3.equals("tail") == false) goto L22;
     */
    @p000.InterfaceC13680wB1(name = "ellipsizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setEllipsizeMode$ReactAndroid_release(p000.GC1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L54
            int r0 = r3.hashCode()
            switch(r0) {
                case -1074341483: goto L35;
                case 3056464: goto L27;
                case 3198432: goto L18;
                case 3552336: goto Lf;
                default: goto Le;
            }
        Le:
            goto L3d
        Lf:
            java.lang.String r0 = "tail"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L54
            goto L3d
        L18:
            java.lang.String r0 = "head"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L21
            goto L3d
        L21:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.START
            r2.setEllipsizeLocation(r3)
            return
        L27:
            java.lang.String r0 = "clip"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L30
            goto L3d
        L30:
            r3 = 0
            r2.setEllipsizeLocation(r3)
            return
        L35:
            java.lang.String r0 = "middle"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4e
        L3d:
            java.lang.String r0 = "Invalid ellipsizeMode: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r0, r3)
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.END
            r2.setEllipsizeLocation(r3)
            return
        L4e:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.MIDDLE
            r2.setEllipsizeLocation(r3)
            return
        L54:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.END
            r2.setEllipsizeLocation(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextAnchorViewManager.setEllipsizeMode$ReactAndroid_release(GC1, java.lang.String):void");
    }

    @InterfaceC13680wB1(name = "fontSize")
    public final void setFontSize$ReactAndroid_release(GC1 view, float fontSize) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFontSize(fontSize);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding$ReactAndroid_release(GC1 view, boolean includepad) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setIncludeFontPadding(includepad);
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "letterSpacing")
    public final void setLetterSpacing$ReactAndroid_release(GC1 view, float letterSpacing) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setLetterSpacing(letterSpacing);
    }

    @InterfaceC13680wB1(defaultInt = Integer.MAX_VALUE, name = "numberOfLines")
    public final void setNumberOfLines$ReactAndroid_release(GC1 view, int numberOfLines) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNumberOfLines(numberOfLines);
    }

    @InterfaceC13680wB1(name = "selectable")
    public final void setSelectable$ReactAndroid_release(GC1 view, boolean isSelectable) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTextIsSelectable(isSelectable);
    }

    @InterfaceC13680wB1(customType = "Color", name = "selectionColor")
    public final void setSelectionColor$ReactAndroid_release(GC1 view, Integer color) {
        int m34061D;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (color != null) {
            m34061D = color.intValue();
        } else {
            Context context = view.getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            m34061D = AbstractC13019s81.m34061D(context);
        }
        view.setHighlightColor(m34061D);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r4.equals("auto") == false) goto L22;
     */
    @p000.InterfaceC13680wB1(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlignVertical$ReactAndroid_release(p000.GC1 r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            r0 = 0
            if (r4 == 0) goto L54
            int r1 = r4.hashCode()
            switch(r1) {
                case -1383228885: goto L37;
                case -1364013995: goto L28;
                case 115029: goto L19;
                case 3005871: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3f
        L10:
            java.lang.String r1 = "auto"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L54
            goto L3f
        L19:
            java.lang.String r1 = "top"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L22
            goto L3f
        L22:
            r4 = 48
            r3.setGravityVertical(r4)
            return
        L28:
            java.lang.String r1 = "center"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L31
            goto L3f
        L31:
            r4 = 16
            r3.setGravityVertical(r4)
            return
        L37:
            java.lang.String r1 = "bottom"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L4e
        L3f:
            java.lang.String r1 = "Invalid textAlignVertical: "
            java.lang.String r4 = r1.concat(r4)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r4)
            r3.setGravityVertical(r0)
            return
        L4e:
            r4 = 80
            r3.setGravityVertical(r4)
            return
        L54:
            r3.setGravityVertical(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextAnchorViewManager.setTextAlignVertical$ReactAndroid_release(GC1, java.lang.String):void");
    }
}

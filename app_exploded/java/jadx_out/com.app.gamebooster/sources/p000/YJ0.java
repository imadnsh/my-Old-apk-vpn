package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class YJ0 extends C10909fC1 {

    /* renamed from: y */
    public final XJ0 f18476y = new XJ0();

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    /* renamed from: H */
    public final int m8559H(int i) {
        S92 s92 = this.f44796d;
        R81.m6236m(s92);
        if (s92.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
            if (i == 0) {
                return 4;
            }
            if (i == 2) {
                return 5;
            }
        }
        return i;
    }

    @InterfaceC13680wB1(name = "alignContent")
    public void setAlignContent(String str) {
        if (mo7869e()) {
        }
        if (str == null) {
            m29395w(2);
            return;
        }
        switch (str) {
            case "stretch":
                m29395w(5);
                break;
            case "baseline":
                m29395w(6);
                break;
            case "center":
                m29395w(3);
                break;
            case "flex-start":
                m29395w(2);
                break;
            case "auto":
                m29395w(1);
                break;
            case "space-between":
                m29395w(7);
                break;
            case "flex-end":
                m29395w(4);
                break;
            case "space-around":
                m29395w(8);
                break;
            case "space-evenly":
                m29395w(9);
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for alignContent: ".concat(str));
                m29395w(2);
                break;
        }
    }

    @InterfaceC13680wB1(name = "alignItems")
    public void setAlignItems(String str) {
        if (mo7869e()) {
        }
        if (str == null) {
            m29396x(5);
            return;
        }
        switch (str) {
            case "stretch":
                m29396x(5);
                break;
            case "baseline":
                m29396x(6);
                break;
            case "center":
                m29396x(3);
                break;
            case "flex-start":
                m29396x(2);
                break;
            case "auto":
                m29396x(1);
                break;
            case "space-between":
                m29396x(7);
                break;
            case "flex-end":
                m29396x(4);
                break;
            case "space-around":
                m29396x(8);
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for alignItems: ".concat(str));
                m29396x(5);
                break;
        }
    }

    @InterfaceC13680wB1(name = "alignSelf")
    public void setAlignSelf(String str) {
        if (mo7869e()) {
        }
        if (str == null) {
            m29397y(1);
            return;
        }
        switch (str) {
            case "stretch":
                m29397y(5);
                break;
            case "baseline":
                m29397y(6);
                break;
            case "center":
                m29397y(3);
                break;
            case "flex-start":
                m29397y(2);
                break;
            case "auto":
                m29397y(1);
                break;
            case "space-between":
                m29397y(7);
                break;
            case "flex-end":
                m29397y(4);
                break;
            case "space-around":
                m29397y(8);
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for alignSelf: ".concat(str));
                m29397y(1);
                break;
        }
    }

    @InterfaceC13680wB1(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f44813u.f26898f, f);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i, float f) {
        if (mo7869e()) {
            return;
        }
        int m8559H = m8559H(No2.f10448a[i]);
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(AbstractC13186t92.m34583a(m8559H)), AbstractC13263th0.m34703X(f));
    }

    @InterfaceC13680wB1(name = "collapsable")
    public void setCollapsable(boolean z) {
    }

    @InterfaceC13680wB1(name = "collapsableChildren")
    public void setCollapsableChildren(boolean z) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r1 != 3) goto L16;
     */
    @p000.InterfaceC13680wB1(name = "columnGap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setColumnGap(com.facebook.react.bridge.Dynamic r6) {
        /*
            r5 = this;
            boolean r0 = r5.mo7869e()
            if (r0 == 0) goto L7
            return
        L7:
            XJ0 r0 = r5.f18476y
            r0.m8188a(r6)
            int r1 = r0.f17589a
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            r2 = 0
            com.facebook.yoga.YogaNodeJNIBase r3 = r5.f44813u
            if (r1 == 0) goto L29
            r4 = 1
            if (r1 == r4) goto L29
            r4 = 2
            if (r1 == r4) goto L21
            r4 = 3
            if (r1 == r4) goto L29
            goto L30
        L21:
            float r0 = r0.f17590b
            long r3 = r3.f26898f
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapPercentJNI(r3, r2, r0)
            goto L30
        L29:
            float r0 = r0.f17590b
            long r3 = r3.f26898f
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r3, r2, r0)
        L30:
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YJ0.setColumnGap(com.facebook.react.bridge.Dynamic):void");
    }

    @InterfaceC13680wB1(name = "display")
    public void setDisplay(String str) {
        if (mo7869e()) {
            return;
        }
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (str == null) {
            YogaNative.jni_YGNodeStyleSetDisplayJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
            return;
        }
        if (str.equals("flex")) {
            YogaNative.jni_YGNodeStyleSetDisplayJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
        } else if (str.equals("none")) {
            YogaNative.jni_YGNodeStyleSetDisplayJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(2));
        } else {
            AbstractC13498v50.m35073s("ReactNative", "invalid value for display: ".concat(str));
            YogaNative.jni_YGNodeStyleSetDisplayJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
        }
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "flex")
    public void setFlex(float f) {
        if (mo7869e()) {
            return;
        }
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f44813u.f26898f, f);
    }

    @InterfaceC13680wB1(name = "flexBasis")
    public void setFlexBasis(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetFlexBasisJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        } else if (m4582A == 2) {
            YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        } else if (m4582A == 3) {
            YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(yogaNodeJNIBase.f26898f);
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "flexDirection")
    public void setFlexDirection(String str) {
        if (mo7869e()) {
        }
        if (str == null) {
            m29398z(1);
            return;
        }
        switch (str) {
            case "row-reverse":
                m29398z(4);
                break;
            case "column":
                m29398z(1);
                break;
            case "row":
                m29398z(3);
                break;
            case "column-reverse":
                m29398z(2);
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for flexDirection: ".concat(str));
                m29398z(1);
                break;
        }
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "flexGrow")
    public void setFlexGrow(float f) {
        if (mo7869e()) {
            return;
        }
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f44813u.f26898f, f);
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "flexShrink")
    public void setFlexShrink(float f) {
        if (mo7869e()) {
            return;
        }
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f44813u.f26898f, f);
    }

    @InterfaceC13680wB1(name = "flexWrap")
    public void setFlexWrap(String str) {
        if (mo7869e()) {
        }
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (str == null) {
            YogaNative.jni_YGNodeStyleSetFlexWrapJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
            return;
        }
        switch (str) {
            case "nowrap":
                YogaNative.jni_YGNodeStyleSetFlexWrapJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
                break;
            case "wrap-reverse":
                YogaNative.jni_YGNodeStyleSetFlexWrapJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(3));
                break;
            case "wrap":
                YogaNative.jni_YGNodeStyleSetFlexWrapJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(2));
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for flexWrap: ".concat(str));
                YogaNative.jni_YGNodeStyleSetFlexWrapJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r1 != 3) goto L15;
     */
    @p000.InterfaceC13680wB1(name = "gap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setGap(com.facebook.react.bridge.Dynamic r6) {
        /*
            r5 = this;
            boolean r0 = r5.mo7869e()
            if (r0 == 0) goto L7
            return
        L7:
            XJ0 r0 = r5.f18476y
            r0.m8188a(r6)
            int r1 = r0.f17589a
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNodeJNIBase r2 = r5.f44813u
            r3 = 2
            if (r1 == 0) goto L28
            r4 = 1
            if (r1 == r4) goto L28
            if (r1 == r3) goto L20
            r4 = 3
            if (r1 == r4) goto L28
            goto L2f
        L20:
            float r0 = r0.f17590b
            long r1 = r2.f26898f
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r1, r3, r0)
            goto L2f
        L28:
            float r0 = r0.f17590b
            long r1 = r2.f26898f
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r1, r3, r0)
        L2f:
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YJ0.setGap(com.facebook.react.bridge.Dynamic):void");
    }

    @InterfaceC13680wB1(name = "height")
    public void setHeight(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetHeightJNI(this.f44813u.f26898f, xj0.f17590b);
        } else {
            YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
            if (m4582A == 2) {
                YogaNative.jni_YGNodeStyleSetHeightPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
            } else if (m4582A == 3) {
                YogaNative.jni_YGNodeStyleSetHeightAutoJNI(yogaNodeJNIBase.f26898f);
            }
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "inset")
    public void setInset(Dynamic dynamic) {
    }

    @InterfaceC13843xB1(names = {"insetBlock", "insetBlockEnd", "insetBlockStart"})
    public void setInsetBlock(int i, Dynamic dynamic) {
    }

    @InterfaceC13843xB1(names = {"insetInline", "insetInlineEnd", "insetInlineStart"})
    public void setInsetInline(int i, Dynamic dynamic) {
    }

    @InterfaceC13680wB1(name = "justifyContent")
    public void setJustifyContent(String str) {
        if (mo7869e()) {
        }
        if (str == null) {
            m29379B(1);
            return;
        }
        switch (str) {
            case "center":
                m29379B(2);
                break;
            case "flex-start":
                m29379B(1);
                break;
            case "space-between":
                m29379B(4);
                break;
            case "flex-end":
                m29379B(3);
                break;
            case "space-around":
                m29379B(5);
                break;
            case "space-evenly":
                m29379B(6);
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for justifyContent: ".concat(str));
                m29379B(1);
                break;
        }
    }

    @InterfaceC13843xB1(names = {"marginBlock", "marginBlockEnd", "marginBlockStart"})
    public void setMarginBlock(int i, Dynamic dynamic) {
    }

    @InterfaceC13843xB1(names = {"marginInline", "marginInlineEnd", "marginInlineStart"})
    public void setMarginInline(int i, Dynamic dynamic) {
    }

    @InterfaceC13843xB1(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        int m8559H = m8559H(No2.f10449b[i]);
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        if (m4582A == 0 || m4582A == 1) {
            m29380C(xj0.f17590b, m8559H);
        } else {
            YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
            if (m4582A == 2) {
                YogaNative.jni_YGNodeStyleSetMarginPercentJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(AbstractC13186t92.m34583a(m8559H)), xj0.f17590b);
            } else if (m4582A == 3) {
                YogaNative.jni_YGNodeStyleSetMarginAutoJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(AbstractC13186t92.m34583a(m8559H)));
            }
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "maxHeight")
    public void setMaxHeight(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetMaxHeightJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        } else if (m4582A == 2) {
            YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "maxWidth")
    public void setMaxWidth(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetMaxWidthJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        } else if (m4582A == 2) {
            YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "minHeight")
    public void setMinHeight(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetMinHeightJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        } else if (m4582A == 2) {
            YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "minWidth")
    public void setMinWidth(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetMinWidthJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        } else if (m4582A == 2) {
            YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = "overflow")
    public void setOverflow(String str) {
        if (mo7869e()) {
        }
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (str == null) {
            YogaNative.jni_YGNodeStyleSetOverflowJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
            return;
        }
        switch (str) {
            case "hidden":
                YogaNative.jni_YGNodeStyleSetOverflowJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(2));
                break;
            case "scroll":
                YogaNative.jni_YGNodeStyleSetOverflowJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(3));
                break;
            case "visible":
                YogaNative.jni_YGNodeStyleSetOverflowJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
                break;
            default:
                AbstractC13498v50.m35073s("ReactNative", "invalid value for overflow: ".concat(str));
                YogaNative.jni_YGNodeStyleSetOverflowJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(1));
                break;
        }
    }

    @InterfaceC13843xB1(names = {"paddingBlock", "paddingBlockEnd", "paddingBlockStart"})
    public void setPaddingBlock(int i, Dynamic dynamic) {
    }

    @InterfaceC13843xB1(names = {"paddingInline", "paddingInlineEnd", "paddingInlineStart"})
    public void setPaddingInline(int i, Dynamic dynamic) {
    }

    @InterfaceC13843xB1(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        int m8559H = m8559H(No2.f10449b[i]);
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        if (m4582A == 0 || m4582A == 1) {
            mo117c(xj0.f17590b, m8559H);
        } else if (m4582A == 2) {
            this.f44811s[m8559H] = xj0.f17590b;
            this.f44812t[m8559H] = !AbstractC10351bp2.m10731c(r0);
            m29383F();
        }
        dynamic.recycle();
    }

    @InterfaceC13680wB1(name = C5126m4.i.f35940O)
    public void setPosition(String str) {
        if (mo7869e()) {
            return;
        }
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (str == null) {
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(2));
            return;
        }
        if (str.equals("relative")) {
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(2));
        } else if (str.equals("absolute")) {
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(3));
        } else {
            AbstractC13498v50.m35073s("ReactNative", "invalid value for position: ".concat(str));
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(2));
        }
    }

    @InterfaceC13843xB1(names = {"start", "end", "left", "right", "top", "bottom"})
    public void setPositionValues(int i, Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        int m8559H = m8559H(new int[]{4, 5, 0, 2, 1, 3}[i]);
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetPositionJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(AbstractC13186t92.m34583a(m8559H)), xj0.f17590b);
        } else if (m4582A == 2) {
            YogaNative.jni_YGNodeStyleSetPositionPercentJNI(yogaNodeJNIBase.f26898f, AbstractC0804Lz.m4582A(AbstractC13186t92.m34583a(m8559H)), xj0.f17590b);
        }
        dynamic.recycle();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r1 != 3) goto L15;
     */
    @p000.InterfaceC13680wB1(name = "rowGap")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setRowGap(com.facebook.react.bridge.Dynamic r6) {
        /*
            r5 = this;
            boolean r0 = r5.mo7869e()
            if (r0 == 0) goto L7
            return
        L7:
            XJ0 r0 = r5.f18476y
            r0.m8188a(r6)
            int r1 = r0.f17589a
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNodeJNIBase r2 = r5.f44813u
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L28
            r4 = 2
            if (r1 == r4) goto L20
            r4 = 3
            if (r1 == r4) goto L28
            goto L2f
        L20:
            float r0 = r0.f17590b
            long r1 = r2.f26898f
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapPercentJNI(r1, r3, r0)
            goto L2f
        L28:
            float r0 = r0.f17590b
            long r1 = r2.f26898f
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetGapJNI(r1, r3, r0)
        L2f:
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YJ0.setRowGap(com.facebook.react.bridge.Dynamic):void");
    }

    @InterfaceC13680wB1(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z) {
        this.f44797e = z;
    }

    @InterfaceC13680wB1(name = "onPointerEnter")
    public void setShouldNotifyPointerEnter(boolean z) {
    }

    @InterfaceC13680wB1(name = "onPointerLeave")
    public void setShouldNotifyPointerLeave(boolean z) {
    }

    @InterfaceC13680wB1(name = "onPointerMove")
    public void setShouldNotifyPointerMove(boolean z) {
    }

    @InterfaceC13680wB1(name = "width")
    public void setWidth(Dynamic dynamic) {
        if (mo7869e()) {
            return;
        }
        XJ0 xj0 = this.f18476y;
        xj0.m8188a(dynamic);
        int m4582A = AbstractC0804Lz.m4582A(xj0.f17589a);
        if (m4582A == 0 || m4582A == 1) {
            YogaNative.jni_YGNodeStyleSetWidthJNI(this.f44813u.f26898f, xj0.f17590b);
        } else {
            YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
            if (m4582A == 2) {
                YogaNative.jni_YGNodeStyleSetWidthPercentJNI(yogaNodeJNIBase.f26898f, xj0.f17590b);
            } else if (m4582A == 3) {
                YogaNative.jni_YGNodeStyleSetWidthAutoJNI(yogaNodeJNIBase.f26898f);
            }
        }
        dynamic.recycle();
    }
}

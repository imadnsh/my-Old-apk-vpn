package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC10695dv1;
import p000.AbstractC1609YI;
import p000.AbstractC8323vk;
import p000.C14046yV0;
import p000.C1602YC;
import p000.InterfaceC7587l7;
import p000.InterfaceC7718n7;
import p000.InterfaceC7869p7;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0000H\u0080\u0002¢\u0006\u0004\b\u0004\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\b\u001a\u00020\n*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u000b\u001a\u0013\u0010\b\u001a\u00020\f*\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0007*\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0007*\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\n*\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\" \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a\" \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", C5266r2.f37146d, "Lcom/adapty/ui/internal/ui/attributes/Align;", "plus", "(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;", "(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;", "Ln7;", "toComposeAlignment", "(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Ln7;", "Ll7;", "(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Ll7;", "Lp7;", "(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;", "toComposeVerticalAlignment", "(Lcom/adapty/ui/internal/ui/attributes/Align;)Ln7;", "toComposeHorizontalAlignment", "(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;", "toVerticalAlignmentOrCenter", "(Lp7;)Ln7;", "toHorizontalAlignmentOrCenter", "(Lp7;)Ll7;", "Ldv1;", "LocalContentAlignment", "Ldv1;", "getLocalContentAlignment", "()Ldv1;", "LocalOverflowAnchorVertical", "getLocalOverflowAnchorVertical", "LocalOverflowAnchorHorizontal", "getLocalOverflowAnchorHorizontal", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AlignKt {
    private static final AbstractC10695dv1 LocalContentAlignment = new C1602YC(AlignKt$LocalContentAlignment$1.INSTANCE);
    private static final AbstractC10695dv1 LocalOverflowAnchorVertical = new C1602YC(AlignKt$LocalOverflowAnchorVertical$1.INSTANCE);
    private static final AbstractC10695dv1 LocalOverflowAnchorHorizontal = new C1602YC(AlignKt$LocalOverflowAnchorHorizontal$1.INSTANCE);

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[VerticalAlign.values().length];
            try {
                iArr[VerticalAlign.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerticalAlign.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerticalAlign.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HorizontalAlign.values().length];
            try {
                iArr2[HorizontalAlign.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[HorizontalAlign.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HorizontalAlign.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HorizontalAlign.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[HorizontalAlign.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Align.values().length];
            try {
                iArr3[Align.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Align.CENTER_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Align.CENTER_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[Align.TOP_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Align.TOP_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Align.TOP_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Align.BOTTOM_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[Align.BOTTOM_CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[Align.BOTTOM_END.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[Align.CENTER_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[Align.CENTER_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[Align.TOP_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[Align.TOP_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[Align.BOTTOM_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[Align.BOTTOM_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final AbstractC10695dv1 getLocalContentAlignment() {
        return LocalContentAlignment;
    }

    public static final AbstractC10695dv1 getLocalOverflowAnchorHorizontal() {
        return LocalOverflowAnchorHorizontal;
    }

    public static final AbstractC10695dv1 getLocalOverflowAnchorVertical() {
        return LocalOverflowAnchorVertical;
    }

    public static final Align plus(HorizontalAlign horizontalAlign, VerticalAlign verticalAlign) {
        AbstractC10379bz0.m10865q(horizontalAlign, "<this>");
        AbstractC10379bz0.m10865q(verticalAlign, C5266r2.f37146d);
        Align orNull = Align.INSTANCE.getOrNull(horizontalAlign.getIntValue() | verticalAlign.getIntValue());
        if (orNull != null) {
            return orNull;
        }
        String name = horizontalAlign.name();
        int intValue = horizontalAlign.getIntValue();
        String name2 = verticalAlign.name();
        int intValue2 = verticalAlign.getIntValue();
        StringBuilder m35206q = AbstractC8323vk.m35206q("Can't find composite alignment from ", name, " (", intValue, ") and ");
        m35206q.append(name2);
        m35206q.append(" (");
        m35206q.append(intValue2);
        m35206q.append(")");
        throw LibraryGroupInternalsKt.adaptyError$default(null, m35206q.toString(), AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    public static final InterfaceC7718n7 toComposeAlignment(VerticalAlign verticalAlign) {
        AbstractC10379bz0.m10865q(verticalAlign, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[verticalAlign.ordinal()];
        if (i == 1) {
            return C14046yV0.f61201l;
        }
        if (i == 2) {
            return C14046yV0.f61200k;
        }
        if (i == 3) {
            return C14046yV0.f61202m;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final InterfaceC7587l7 toComposeHorizontalAlignment(Align align) {
        AbstractC10379bz0.m10865q(align, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[align.ordinal()]) {
            case 1:
            case 5:
            case 8:
                return C14046yV0.f61204o;
            case 2:
            case 4:
            case 7:
                return C14046yV0.f61203n;
            case 3:
            case 6:
            case 9:
                return C14046yV0.f61205p;
            case 10:
            case 12:
            case 14:
                return AbstractC1609YI.f18458g;
            case 11:
            case 13:
            case 15:
                return AbstractC1609YI.f18459h;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final InterfaceC7718n7 toComposeVerticalAlignment(Align align) {
        AbstractC10379bz0.m10865q(align, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[align.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 10:
            case 11:
                return C14046yV0.f61201l;
            case 4:
            case 5:
            case 6:
            case 12:
            case 13:
                return C14046yV0.f61200k;
            case 7:
            case 8:
            case 9:
            case 14:
            case 15:
                return C14046yV0.f61202m;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final InterfaceC7587l7 toHorizontalAlignmentOrCenter(InterfaceC7869p7 interfaceC7869p7) {
        AbstractC10379bz0.m10865q(interfaceC7869p7, "<this>");
        if (interfaceC7869p7.equals(C14046yV0.f61191b) ? true : interfaceC7869p7.equals(C14046yV0.f61194e) ? true : interfaceC7869p7.equals(C14046yV0.f61197h)) {
            return C14046yV0.f61203n;
        }
        if (interfaceC7869p7.equals(C14046yV0.f61193d) ? true : interfaceC7869p7.equals(C14046yV0.f61196g) ? true : interfaceC7869p7.equals(C14046yV0.f61199j)) {
            return C14046yV0.f61205p;
        }
        if (interfaceC7869p7.equals(AbstractC1609YI.f18452a) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18454c) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18456e)) {
            return AbstractC1609YI.f18458g;
        }
        return interfaceC7869p7.equals(AbstractC1609YI.f18453b) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18455d) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18457f) ? AbstractC1609YI.f18459h : C14046yV0.f61204o;
    }

    public static final InterfaceC7718n7 toVerticalAlignmentOrCenter(InterfaceC7869p7 interfaceC7869p7) {
        AbstractC10379bz0.m10865q(interfaceC7869p7, "<this>");
        if (interfaceC7869p7.equals(C14046yV0.f61191b) ? true : interfaceC7869p7.equals(C14046yV0.f61192c) ? true : interfaceC7869p7.equals(C14046yV0.f61193d) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18452a) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18453b)) {
            return C14046yV0.f61200k;
        }
        return interfaceC7869p7.equals(C14046yV0.f61197h) ? true : interfaceC7869p7.equals(C14046yV0.f61198i) ? true : interfaceC7869p7.equals(C14046yV0.f61199j) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18456e) ? true : interfaceC7869p7.equals(AbstractC1609YI.f18457f) ? C14046yV0.f61202m : C14046yV0.f61201l;
    }

    public static final InterfaceC7587l7 toComposeAlignment(HorizontalAlign horizontalAlign) {
        AbstractC10379bz0.m10865q(horizontalAlign, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[horizontalAlign.ordinal()];
        if (i == 1) {
            return C14046yV0.f61204o;
        }
        if (i == 2) {
            return C14046yV0.f61203n;
        }
        if (i == 3) {
            return C14046yV0.f61205p;
        }
        if (i == 4) {
            return AbstractC1609YI.f18458g;
        }
        if (i == 5) {
            return AbstractC1609YI.f18459h;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final InterfaceC7869p7 toComposeAlignment(Align align) {
        AbstractC10379bz0.m10865q(align, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[align.ordinal()]) {
            case 1:
                return C14046yV0.f61195f;
            case 2:
                return C14046yV0.f61194e;
            case 3:
                return C14046yV0.f61196g;
            case 4:
                return C14046yV0.f61191b;
            case 5:
                return C14046yV0.f61192c;
            case 6:
                return C14046yV0.f61193d;
            case 7:
                return C14046yV0.f61197h;
            case 8:
                return C14046yV0.f61198i;
            case 9:
                return C14046yV0.f61199j;
            case 10:
                return AbstractC1609YI.f18454c;
            case 11:
                return AbstractC1609YI.f18455d;
            case 12:
                return AbstractC1609YI.f18452a;
            case 13:
                return AbstractC1609YI.f18453b;
            case 14:
                return AbstractC1609YI.f18456e;
            case 15:
                return AbstractC1609YI.f18457f;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final Align plus(VerticalAlign verticalAlign, HorizontalAlign horizontalAlign) {
        AbstractC10379bz0.m10865q(verticalAlign, "<this>");
        AbstractC10379bz0.m10865q(horizontalAlign, C5266r2.f37146d);
        Align orNull = Align.INSTANCE.getOrNull(verticalAlign.getIntValue() | horizontalAlign.getIntValue());
        if (orNull != null) {
            return orNull;
        }
        String name = verticalAlign.name();
        int intValue = verticalAlign.getIntValue();
        String name2 = horizontalAlign.name();
        int intValue2 = horizontalAlign.getIntValue();
        StringBuilder m35206q = AbstractC8323vk.m35206q("Can't find composite alignment from ", name, " (", intValue, ") and ");
        m35206q.append(name2);
        m35206q.append(" (");
        m35206q.append(intValue2);
        m35206q.append(")");
        throw LibraryGroupInternalsKt.adaptyError$default(null, m35206q.toString(), AdaptyErrorCode.DECODING_FAILED, 1, null);
    }
}

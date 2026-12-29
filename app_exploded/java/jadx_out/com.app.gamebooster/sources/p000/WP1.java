package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class WP1 {

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC12711qF0[] f16935a;

    static {
        L31 l31 = new L31(WP1.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1);
        JF1 jf1 = IF1.f6249a;
        f16935a = new InterfaceC12711qF0[]{jf1.mo3772f(l31), AbstractC9327Mm1.m4801h(WP1.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "fillableData", "getFillableData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/FillableData;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1, jf1), AbstractC9327Mm1.m4801h(WP1.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1, jf1)};
        XP1 xp1 = UP1.f15409a;
        XP1 xp12 = JP1.f7105a;
    }

    /* renamed from: a */
    public static void m7938a(YP1 yp1, Function1 function1) {
        yp1.mo100a(JP1.f7105a, new C8543z2(null, function1));
    }

    /* renamed from: b */
    public static final void m7939b(YP1 yp1, String str) {
        XP1 xp1 = UP1.f15409a;
        yp1.mo100a(UP1.f15409a, Uv2.m7483R(str));
    }

    /* renamed from: c */
    public static final void m7940c(YP1 yp1, InterfaceC6747iF interfaceC6747iF) {
        XP1 xp1 = UP1.f15409a;
        XP1 xp12 = UP1.f15425q;
        InterfaceC12711qF0 interfaceC12711qF0 = f16935a[8];
        yp1.mo100a(xp12, interfaceC6747iF);
    }

    /* renamed from: d */
    public static final void m7941d(YP1 yp1, int i) {
        XP1 xp1 = UP1.f15433y;
        InterfaceC12711qF0 interfaceC12711qF0 = f16935a[14];
        yp1.mo100a(xp1, new C12720qJ1(i));
    }

    /* renamed from: e */
    public static final void m7942e(YP1 yp1, boolean z) {
        XP1 xp1 = UP1.f15409a;
        XP1 xp12 = UP1.f15401I;
        InterfaceC12711qF0 interfaceC12711qF0 = f16935a[22];
        yp1.mo100a(xp12, Boolean.valueOf(z));
    }

    /* renamed from: f */
    public static final void m7943f(YP1 yp1, AS1 as1) {
        XP1 xp1 = UP1.f15409a;
        XP1 xp12 = UP1.f15408P;
        InterfaceC12711qF0 interfaceC12711qF0 = f16935a[28];
        yp1.mo100a(xp12, as1);
    }

    /* renamed from: g */
    public static final void m7944g(YP1 yp1) {
        XP1 xp1 = UP1.f15421m;
        InterfaceC12711qF0 interfaceC12711qF0 = f16935a[6];
        yp1.mo100a(xp1, Boolean.TRUE);
    }
}

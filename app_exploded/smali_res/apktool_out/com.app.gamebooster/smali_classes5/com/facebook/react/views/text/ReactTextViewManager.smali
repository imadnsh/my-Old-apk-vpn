.class public Lcom/facebook/react/views/text/ReactTextViewManager;
.super Lcom/facebook/react/views/text/ReactTextAnchorViewManager;
.source "SourceFile"

# interfaces
.implements Lrp0;
.implements LLC1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/views/text/ReactTextAnchorViewManager<",
        "LEC1;",
        ">;",
        "Lrp0;",
        "LLC1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0010\u0008\u0017\u0018\u0000 D2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001EB\u0015\u0008\u0007\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u001b\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0019\u0010!\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008!\u0010#J\u0015\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010\'\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\'\u0010\u001aJ\u000f\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008)\u0010*J)\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u001d\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e\u0018\u00010/H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0017\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u000202H\u0016\u00a2\u0006\u0004\u00084\u00105J7\u0010;\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00082\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u00109\u001a\u0002062\u0006\u0010:\u001a\u000206H\u0016\u00a2\u0006\u0004\u0008;\u0010<J!\u0010>\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010=\u001a\u0004\u0018\u00010\u0015H\u0007\u00a2\u0006\u0004\u0008>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010@\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010\u0007\u00a8\u0006F"
    }
    d2 = {
        "Lcom/facebook/react/views/text/ReactTextViewManager;",
        "Lcom/facebook/react/views/text/ReactTextAnchorViewManager;",
        "LEC1;",
        "Lrp0;",
        "LLC1;",
        "reactTextViewManagerCallback",
        "<init>",
        "(LLC1;)V",
        "LGC1;",
        "view",
        "LiC1;",
        "props",
        "LCV0;",
        "state",
        "",
        "getReactTextUpdate",
        "(LGC1;LiC1;LCV0;)Ljava/lang/Object;",
        "LS92;",
        "reactContext",
        "prepareToRecycleView",
        "(LS92;LGC1;)LGC1;",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LTi2;",
        "updateViewAccessibility",
        "(LGC1;)V",
        "context",
        "createViewInstance",
        "(LS92;)LGC1;",
        "extraData",
        "updateExtraData",
        "(LGC1;Ljava/lang/Object;)V",
        "createShadowNodeInstance",
        "()LEC1;",
        "(LLC1;)LEC1;",
        "Ljava/lang/Class;",
        "getShadowNodeClass",
        "()Ljava/lang/Class;",
        "onAfterUpdateTransaction",
        "",
        "needsCustomLayoutForChildren",
        "()Z",
        "Lt02;",
        "stateWrapper",
        "updateState",
        "(LGC1;LiC1;Lt02;)Ljava/lang/Object;",
        "",
        "getExportedCustomDirectEventTypeConstants",
        "()Ljava/util/Map;",
        "Landroid/text/Spannable;",
        "text",
        "onPostProcessSpannable",
        "(Landroid/text/Spannable;)V",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "setPadding",
        "(LGC1;IIII)V",
        "overflow",
        "setOverflow",
        "(LGC1;Ljava/lang/String;)V",
        "LLC1;",
        "getReactTextViewManagerCallback",
        "()LLC1;",
        "setReactTextViewManagerCallback",
        "Companion",
        "KC1",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LxA1;
    name = "RCTText"
.end annotation


# static fields
.field public static final Companion:LKC1;

.field public static final REACT_CLASS:Ljava/lang/String; = "RCTText"

.field private static final TX_STATE_KEY_ATTRIBUTED_STRING:S = 0x0s

.field private static final TX_STATE_KEY_PARAGRAPH_ATTRIBUTES:S = 0x1s


# instance fields
.field private reactTextViewManagerCallback:LLC1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LKC1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/text/ReactTextViewManager;->Companion:LKC1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/views/text/ReactTextViewManager;-><init>(LLC1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LLC1;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/facebook/react/views/text/ReactTextAnchorViewManager;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/facebook/react/views/text/ReactTextViewManager;->reactTextViewManagerCallback:LLC1;

    .line 5
    sget-object p1, LZI;->f:LIA1;

    check-cast p1, LJA1;

    invoke-virtual {p1}, LJA1;->enableViewRecyclingForText()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->setupViewRecycling()V

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(LLC1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/facebook/react/views/text/ReactTextViewManager;-><init>(LLC1;)V

    return-void
.end method

.method private final getReactTextUpdate(LGC1;LiC1;LCV0;)Ljava/lang/Object;
    .locals 11

    const/4 v0, 0x0

    invoke-interface {p3, v0}, LCV0;->A(I)LCV0;

    move-result-object v1

    const/4 v2, 0x1

    invoke-interface {p3, v2}, LCV0;->A(I)LCV0;

    move-result-object p3

    sget-object v3, Ld92;->a:Lib;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const-string v4, "getContext(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, p0, Lcom/facebook/react/views/text/ReactTextViewManager;->reactTextViewManagerCallback:LLC1;

    invoke-static {v3, v1, v4}, Ld92;->g(Landroid/content/Context;LCV0;LLC1;)Landroid/text/Spannable;

    move-result-object v6

    invoke-virtual {p1, v6}, LGC1;->setSpanned(Landroid/text/Spannable;)V

    const/4 v3, 0x6

    invoke-interface {p3, v3}, LCV0;->getDouble(I)D

    move-result-wide v3

    double-to-float v3, v3

    invoke-virtual {p1, v3}, LGC1;->setMinimumFontSize(F)V

    const/4 v3, 0x2

    invoke-interface {p3, v3}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_0

    const-string v4, "balanced"

    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    const-string v4, "simple"

    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_1

    :cond_0
    move v9, v2

    goto :goto_0

    :cond_1
    move v9, v0

    goto :goto_0

    :cond_2
    move v9, v3

    :goto_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getJustificationMode()I

    move-result p1

    new-instance v5, LFC1;

    invoke-static {v1}, Ld92;->i(LCV0;)Ljava/lang/String;

    move-result-object p3

    invoke-static {v1, v6, p3}, Ld92;->h(LCV0;Landroid/text/Spannable;Ljava/lang/String;)Landroid/text/Layout$Alignment;

    move-result-object p3

    sget-object v1, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v4

    invoke-interface {v1, v6, v0, v4}, Landroid/text/TextDirectionHeuristic;->isRtl(Ljava/lang/CharSequence;II)Z

    move-result v1

    sget-object v4, Lc92;->a:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    aget p3, v4, p3

    const/4 v4, 0x5

    const/4 v7, 0x3

    if-eq p3, v2, :cond_7

    if-eq p3, v3, :cond_4

    if-ne p3, v7, :cond_3

    move v8, v2

    goto :goto_2

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    if-eqz v1, :cond_6

    :cond_5
    move v8, v7

    goto :goto_2

    :cond_6
    :goto_1
    move v8, v4

    goto :goto_2

    :cond_7
    if-eqz v1, :cond_5

    goto :goto_1

    :goto_2
    const-string p3, "textAlign"

    invoke-virtual {p2, p3}, LiC1;->c(Ljava/lang/String;)Z

    move-result p3

    if-nez p3, :cond_8

    move v10, p1

    goto :goto_3

    :cond_8
    invoke-virtual {p2}, LiC1;->b()Ljava/lang/String;

    move-result-object p1

    const-string p2, "justify"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    move v10, v2

    goto :goto_3

    :cond_9
    move v10, v0

    :goto_3
    const/4 v7, -0x1

    invoke-direct/range {v5 .. v10}, LFC1;-><init>(Landroid/text/Spannable;IIII)V

    return-object v5
.end method


# virtual methods
.method public createShadowNodeInstance()LEC1;
    .locals 2

    .line 2
    new-instance v0, LEC1;

    iget-object v1, p0, Lcom/facebook/react/views/text/ReactTextViewManager;->reactTextViewManagerCallback:LLC1;

    invoke-direct {v0, v1}, LEC1;-><init>(LLC1;)V

    return-object v0
.end method

.method public createShadowNodeInstance(LLC1;)LEC1;
    .locals 1

    .line 3
    new-instance v0, LEC1;

    invoke-direct {v0, p1}, LEC1;-><init>(LLC1;)V

    return-object v0
.end method

.method public bridge synthetic createShadowNodeInstance()LeC1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/views/text/ReactTextViewManager;->createShadowNodeInstance()LEC1;

    move-result-object v0

    return-object v0
.end method

.method public createViewInstance(LS92;)LGC1;
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LGC1;

    const/4 v1, 0x0

    .line 3
    invoke-direct {v0, p1, v1}, LYf;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    sget-object p1, LUh1;->b:LUh1;

    iput-object p1, v0, LGC1;->r:LUh1;

    .line 5
    invoke-virtual {v0}, LGC1;->h()V

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/text/ReactTextViewManager;->createViewInstance(LS92;)LGC1;

    move-result-object p1

    return-object p1
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lcom/facebook/react/uimanager/BaseViewManager;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    :cond_0
    const-string v1, "registrationName"

    const-string v2, "onTextLayout"

    invoke-static {v1, v2}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "topTextLayout"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RCTText"

    return-object v0
.end method

.method public final getReactTextViewManagerCallback()LLC1;
    .locals 1

    iget-object v0, p0, Lcom/facebook/react/views/text/ReactTextViewManager;->reactTextViewManagerCallback:LLC1;

    return-object v0
.end method

.method public getShadowNodeClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "LEC1;",
            ">;"
        }
    .end annotation

    const-class v0, LEC1;

    return-object v0
.end method

.method public needsCustomLayoutForChildren()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public onAfterUpdateTransaction(LGC1;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onAfterUpdateTransaction(Landroid/view/View;)V

    .line 3
    iget v0, p1, LGC1;->i:I

    const v1, 0x7fffffff

    if-eq v0, v1, :cond_1

    iget-boolean v0, p1, LGC1;->k:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p1, LGC1;->j:Landroid/text/TextUtils$TruncateAt;

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 5
    :goto_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    return-void
.end method

.method public bridge synthetic onAfterUpdateTransaction(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LGC1;

    invoke-virtual {p0, p1}, Lcom/facebook/react/views/text/ReactTextViewManager;->onAfterUpdateTransaction(LGC1;)V

    return-void
.end method

.method public onPostProcessSpannable(Landroid/text/Spannable;)V
    .locals 1

    const-string v0, "text"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/facebook/react/views/text/ReactTextViewManager;->reactTextViewManagerCallback:LLC1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LLC1;->onPostProcessSpannable(Landroid/text/Spannable;)V

    :cond_0
    return-void
.end method

.method public prepareToRecycleView(LS92;LGC1;)LGC1;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->prepareToRecycleView(LS92;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    check-cast p1, LGC1;

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, LGC1;->i()V

    const/4 p2, 0x0

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/text/ReactTextAnchorViewManager;->setSelectionColor$ReactAndroid_release(LGC1;Ljava/lang/Integer;)V

    :cond_0
    return-object p1
.end method

.method public bridge synthetic prepareToRecycleView(LS92;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    check-cast p2, LGC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/text/ReactTextViewManager;->prepareToRecycleView(LS92;LGC1;)LGC1;

    move-result-object p1

    return-object p1
.end method

.method public final setOverflow(LGC1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "overflow"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LGC1;->setOverflow(Ljava/lang/String;)V

    return-void
.end method

.method public setPadding(LGC1;IIII)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method public bridge synthetic setPadding(Landroid/view/View;IIII)V
    .locals 0

    .line 1
    check-cast p1, LGC1;

    invoke-virtual/range {p0 .. p5}, Lcom/facebook/react/views/text/ReactTextViewManager;->setPadding(LGC1;IIII)V

    return-void
.end method

.method public final setReactTextViewManagerCallback(LLC1;)V
    .locals 0

    iput-object p1, p0, Lcom/facebook/react/views/text/ReactTextViewManager;->reactTextViewManagerCallback:LLC1;

    return-void
.end method

.method public updateExtraData(LGC1;Ljava/lang/Object;)V
    .locals 4

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extraData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LW42;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v1, "ReactTextViewManager.updateExtraData"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    .line 5
    :try_start_0
    check-cast p2, LFC1;

    .line 6
    iget-object v1, p2, LFC1;->a:Landroid/text/Spannable;

    .line 7
    iget-boolean v2, p2, LFC1;->c:Z

    if-eqz v2, :cond_0

    .line 8
    sget v2, LH82;->a:I

    invoke-static {v1, p1}, LH02;->N(Landroid/text/Spannable;Landroid/widget/TextView;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 9
    :cond_0
    :goto_0
    invoke-virtual {p1, p2}, LGC1;->setText(LFC1;)V

    .line 10
    new-instance p2, LIC1;

    invoke-direct {p2, v1}, LIC1;-><init>(Landroid/text/Spanned;)V

    .line 11
    iget-object v1, p2, LIC1;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    if-lez v1, :cond_1

    goto :goto_1

    :cond_1
    move-object p2, v2

    :goto_1
    const v1, 0x7f0a0036

    .line 12
    invoke-virtual {p1, v1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 13
    sget p2, LJC1;->y:I

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->isFocusable()Z

    move-result p2

    invoke-virtual {p1}, Landroid/view/View;->getImportantForAccessibility()I

    move-result v1

    .line 15
    new-instance v3, LJC1;

    invoke-direct {v3, p1, v1, p2}, LJC1;-><init>(Landroid/view/View;IZ)V

    .line 16
    invoke-static {p1, v3}, Lxn2;->q(Landroid/view/View;LC2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-static {v0, v2}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    return-void

    :goto_2
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {v0, p1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public bridge synthetic updateExtraData(Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LGC1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/text/ReactTextViewManager;->updateExtraData(LGC1;Ljava/lang/Object;)V

    return-void
.end method

.method public updateState(LGC1;LiC1;Lt02;)Ljava/lang/Object;
    .locals 2

    .line 2
    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "props"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stateWrapper"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LW42;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v1, "ReactTextViewManager.updateState"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    .line 5
    :try_start_0
    invoke-interface {p3}, Lt02;->getStateDataMapBuffer()Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    move-result-object p3

    const/4 v1, 0x0

    if-eqz p3, :cond_0

    .line 6
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/views/text/ReactTextViewManager;->getReactTextUpdate(LGC1;LiC1;LCV0;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    move-object p1, v1

    .line 7
    :goto_0
    invoke-static {v0, v1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    return-object p1

    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {v0, p1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public bridge synthetic updateState(Landroid/view/View;LiC1;Lt02;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LGC1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/text/ReactTextViewManager;->updateState(LGC1;LiC1;Lt02;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public updateViewAccessibility(LGC1;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget v0, LJC1;->y:I

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->isFocusable()Z

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getImportantForAccessibility()I

    move-result v1

    .line 4
    invoke-static {p1, v1, v0}, LR81;->R(Landroid/view/View;IZ)V

    return-void
.end method

.method public bridge synthetic updateViewAccessibility(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LGC1;

    invoke-virtual {p0, p1}, Lcom/facebook/react/views/text/ReactTextViewManager;->updateViewAccessibility(LGC1;)V

    return-void
.end method

.class public final Lcom/adapty/ui/internal/ui/element/PagerElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;
.implements Lcom/adapty/ui/internal/ui/element/MultiContainer;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\"\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J1\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J+\u0010!\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0003\u00a2\u0006\u0004\u0008!\u0010\"J_\u0010+\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010\'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00010\nH\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008)\u0010*JG\u0010/\u001a\u00020\u001a2\u0006\u0010\'\u001a\u00020&2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u001eH\u0082@\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008/\u00100J/\u00105\u001a\u00020\u001a*\u00020&2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u0010-\u001a\u00020,H\u0082@\u00f8\u0001\u0001\u00a2\u0006\u0004\u00085\u00106J7\u0010:\u001a\u00020\u001a*\u00020&2\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u0002032\u0006\u00109\u001a\u0002032\u0006\u0010-\u001a\u00020,H\u0082@\u00f8\u0001\u0001\u00a2\u0006\u0004\u0008:\u0010;J)\u0010=\u001a\u00020\u001a2\u0006\u0010\'\u001a\u00020&2\u0006\u0010<\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0003\u00a2\u0006\u0004\u0008=\u0010>J!\u0010A\u001a\u00020\u001a2\u0008\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003\u00a2\u0006\u0004\u0008A\u0010BR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010C\u001a\u0004\u0008D\u0010ER\u001a\u0010\u0005\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010C\u001a\u0004\u0008F\u0010ER\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010G\u001a\u0004\u0008H\u0010IR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010J\u001a\u0004\u0008K\u0010LR(\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00010\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010M\u001a\u0004\u0008N\u0010O\"\u0004\u0008P\u0010QR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010R\u001a\u0004\u0008S\u0010TR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010U\u001a\u0004\u0008V\u0010WR\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010X\u001a\u0004\u0008Y\u0010ZR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010[\u001a\u0004\u0008\\\u0010]R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010^\u001a\u0004\u0008_\u0010`\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006a"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/PagerElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/element/MultiContainer;",
        "Lcom/adapty/ui/internal/ui/attributes/PageSize;",
        "pageWidth",
        "pageHeight",
        "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "pagePadding",
        "",
        "spacing",
        "",
        "content",
        "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;",
        "pagerIndicator",
        "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;",
        "animation",
        "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
        "interactionBehavior",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "pageIndex",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Ljava/lang/Float;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "renderPagerInternal",
        "(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V",
        "LGV;",
        "maxAvailableWidth",
        "maxAvailableHeight",
        "LXk1;",
        "pagerState",
        "pages",
        "renderHorizontalPager-X35cekY",
        "(FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V",
        "renderHorizontalPager",
        "",
        "animationsDisabled",
        "onFinishedForever",
        "slideNext",
        "(LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;",
        "",
        "page",
        "Lcom/adapty/ui/internal/ui/attributes/Transition;",
        "transition",
        "slideToPage",
        "(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;",
        "targetPage",
        "repeatTransition",
        "pageTransition",
        "slideBackToStart",
        "(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;",
        "data",
        "renderHorizontalPagerIndicator",
        "(LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V",
        "Lcom/adapty/ui/internal/ui/attributes/ComposeFill;",
        "fill",
        "RoundDot",
        "(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V",
        "Lcom/adapty/ui/internal/ui/attributes/PageSize;",
        "getPageWidth$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/PageSize;",
        "getPageHeight$adapty_ui_release",
        "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "getPagePadding$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "Ljava/lang/Float;",
        "getSpacing$adapty_ui_release",
        "()Ljava/lang/Float;",
        "Ljava/util/List;",
        "getContent",
        "()Ljava/util/List;",
        "setContent",
        "(Ljava/util/List;)V",
        "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;",
        "getPagerIndicator$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;",
        "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;",
        "getAnimation$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;",
        "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
        "getInteractionBehavior$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "getPageIndex$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final animation:Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

.field private final baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

.field private content:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation
.end field

.field private final interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

.field private final pageHeight:Lcom/adapty/ui/internal/ui/attributes/PageSize;

.field private final pageIndex:Lcom/adapty/ui/internal/utils/TwoWayBinding;

.field private final pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

.field private final pageWidth:Lcom/adapty/ui/internal/ui/attributes/PageSize;

.field private final pagerIndicator:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

.field private final spacing:Ljava/lang/Float;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Ljava/lang/Float;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/PageSize;",
            "Lcom/adapty/ui/internal/ui/attributes/PageSize;",
            "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
            "Ljava/lang/Float;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;",
            "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;",
            "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
            "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    const-string v0, "pageWidth"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pageHeight"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interactionBehavior"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageWidth:Lcom/adapty/ui/internal/ui/attributes/PageSize;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageHeight:Lcom/adapty/ui/internal/ui/attributes/PageSize;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->spacing:Ljava/lang/Float;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->content:Ljava/util/List;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagerIndicator:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->animation:Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageIndex:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method private final RoundDot(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V
    .locals 3

    check-cast p3, LfC;

    const v0, 0x929e6ac

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0xe

    if-nez v0, :cond_1

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x70

    if-nez v1, :cond_3

    invoke-virtual {p3, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x5b

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual {p3}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p3}, LfC;->R()V

    goto :goto_4

    :cond_5
    :goto_3
    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_6

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_7

    :cond_6
    new-instance v2, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$1$1;

    invoke-direct {v2, p1}, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$1$1;-><init>(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;)V

    invoke-virtual {p3, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v2, Lkotlin/jvm/functions/Function1;

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {v2, p2, p3, v0}, LYI;->a(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    :goto_4
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-nez p3, :cond_8

    return-void

    :cond_8
    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$2;

    invoke-direct {v0, p0, p1, p2, p4}, Lcom/adapty/ui/internal/ui/element/PagerElement$RoundDot$2;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;I)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static final synthetic access$RoundDot(Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/PagerElement;->RoundDot(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V

    return-void
.end method

.method public static final synthetic access$renderHorizontalPager-X35cekY(Lcom/adapty/ui/internal/ui/element/PagerElement;FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V
    .locals 0

    invoke-direct/range {p0 .. p9}, Lcom/adapty/ui/internal/ui/element/PagerElement;->renderHorizontalPager-X35cekY(FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V

    return-void
.end method

.method public static final synthetic access$renderHorizontalPagerIndicator(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/ui/internal/ui/element/PagerElement;->renderHorizontalPagerIndicator(LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V

    return-void
.end method

.method public static final synthetic access$renderPagerInternal(Lcom/adapty/ui/internal/ui/element/PagerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/element/PagerElement;->renderPagerInternal(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    return-void
.end method

.method public static final synthetic access$slideBackToStart(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideBackToStart(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$slideNext(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideNext(LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$slideToPage(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideToPage(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final renderHorizontalPager-X35cekY(FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "LXk1;",
            "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v15, p8

    check-cast v15, LfC;

    const v0, -0x673f4ece

    invoke-virtual {v15, v0}, LfC;->a0(I)LfC;

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->spacing:Ljava/lang/Float;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    :goto_0
    move v7, v0

    goto :goto_1

    :cond_0
    int-to-float v0, v2

    goto :goto_0

    :goto_1
    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-static {v0, v15, v2}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->getHorizontalSumOrDefault(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F

    move-result v0

    iget-object v3, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-static {v3, v15, v2}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->getVerticalSumOrDefault(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F

    move-result v3

    iget-object v4, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageWidth:Lcom/adapty/ui/internal/ui/attributes/PageSize;

    instance-of v5, v4, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;

    const/16 v6, 0x30

    if-eqz v5, :cond_1

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v4

    sget-object v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v4, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v4

    goto :goto_2

    :cond_1
    instance-of v5, v4, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    if-eqz v5, :cond_18

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;->getFraction$adapty_ui_release()F

    move-result v4

    mul-float v4, v4, p1

    :goto_2
    sub-float/2addr v4, v0

    new-instance v0, LGV;

    invoke-direct {v0, v4}, LGV;-><init>(F)V

    const/4 v4, 0x1

    int-to-float v5, v4

    invoke-static {v5, v0}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, LGV;

    iget v10, v0, LGV;->a:F

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageHeight:Lcom/adapty/ui/internal/ui/attributes/PageSize;

    const v5, -0x6c17ba52

    invoke-virtual {v15, v5}, LfC;->Z(I)V

    instance-of v5, v0, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;

    const/high16 v8, 0x3f800000    # 1.0f

    const/high16 v9, 0x7f800000    # Float.POSITIVE_INFINITY

    const v11, 0x7fffffff

    const/4 v12, 0x0

    if-eqz v5, :cond_2

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    sget-object v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v0, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v0

    sub-float/2addr v0, v3

    new-instance v3, LGV;

    invoke-direct {v3, v0}, LGV;-><init>(F)V

    int-to-float v0, v2

    invoke-static {v0, v3}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, LGV;

    goto :goto_4

    :cond_2
    instance-of v5, v0, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    if-eqz v5, :cond_17

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;->getFraction$adapty_ui_release()F

    move-result v5

    cmpg-float v5, v5, v8

    if-nez v5, :cond_3

    goto :goto_3

    :cond_3
    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    and-int/2addr v5, v11

    if-ge v5, v9, :cond_4

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;->getFraction$adapty_ui_release()F

    move-result v0

    mul-float v0, v0, p2

    sub-float/2addr v0, v3

    new-instance v3, LGV;

    invoke-direct {v3, v0}, LGV;-><init>(F)V

    int-to-float v0, v2

    invoke-static {v0, v3}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, LGV;

    goto :goto_4

    :cond_4
    :goto_3
    move-object v0, v12

    :goto_4
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    iget-object v3, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    if-eqz v3, :cond_5

    invoke-static {v3}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->getHasAnyNegative(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z

    move-result v3

    if-eqz v3, :cond_5

    const v3, -0x6c17b865

    invoke-virtual {v15, v3}, LfC;->Z(I)V

    iget-object v3, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v3

    sget-object v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v3, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v3

    new-instance v12, LGV;

    invoke-direct {v12, v3}, LGV;-><init>(F)V

    int-to-float v3, v2

    new-instance v13, LGV;

    invoke-direct {v13, v3}, LGV;-><init>(F)V

    invoke-static {v12, v13}, Lfk0;->o(LGV;LGV;)Ljava/lang/Comparable;

    move-result-object v12

    check-cast v12, LGV;

    iget v12, v12, LGV;->a:F

    iget-object v13, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-virtual {v13}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v13

    invoke-static {v13, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v13

    new-instance v14, LGV;

    invoke-direct {v14, v13}, LGV;-><init>(F)V

    new-instance v13, LGV;

    invoke-direct {v13, v3}, LGV;-><init>(F)V

    invoke-static {v14, v13}, Lfk0;->o(LGV;LGV;)Ljava/lang/Comparable;

    move-result-object v13

    check-cast v13, LGV;

    iget v13, v13, LGV;->a:F

    iget-object v14, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v14

    invoke-static {v14, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v14

    new-instance v4, LGV;

    invoke-direct {v4, v14}, LGV;-><init>(F)V

    invoke-static {v3, v4}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, LGV;

    iget v4, v4, LGV;->a:F

    iget-object v14, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v14

    invoke-static {v14, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v5

    new-instance v14, LGV;

    invoke-direct {v14, v5}, LGV;-><init>(F)V

    invoke-static {v3, v14}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, LGV;

    iget v5, v5, LGV;->a:F

    iget-object v14, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v14

    move/from16 v16, v11

    sget-object v11, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v14, v11, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v14

    new-instance v8, LGV;

    invoke-direct {v8, v14}, LGV;-><init>(F)V

    invoke-static {v3, v8}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v8

    check-cast v8, LGV;

    iget v8, v8, LGV;->a:F

    iget-object v14, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v14

    invoke-static {v14, v11, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v6

    new-instance v11, LGV;

    invoke-direct {v11, v6}, LGV;-><init>(F)V

    invoke-static {v3, v11}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v6

    check-cast v6, LGV;

    iget v6, v6, LGV;->a:F

    sub-float v11, p1, v12

    sub-float/2addr v11, v13

    sub-float/2addr v11, v10

    sub-float/2addr v11, v4

    new-instance v12, LGV;

    invoke-direct {v12, v11}, LGV;-><init>(F)V

    invoke-static {v3, v12}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v3

    check-cast v3, LGV;

    iget v3, v3, LGV;->a:F

    new-instance v11, LGV;

    invoke-direct {v11, v5}, LGV;-><init>(F)V

    new-instance v5, LGV;

    invoke-direct {v5, v3}, LGV;-><init>(F)V

    invoke-static {v11, v5}, LHP;->H(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    move-result-object v3

    check-cast v3, LGV;

    iget v3, v3, LGV;->a:F

    new-instance v5, Ltk1;

    invoke-direct {v5, v4, v8, v3, v6}, Ltk1;-><init>(FFFF)V

    iget-object v3, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    shr-int/lit8 v4, p9, 0xf

    and-int/lit8 v4, v4, 0xe

    move-object/from16 v14, p6

    invoke-static {v14, v3, v15, v4}, Lcom/adapty/ui/internal/ui/ModifierKt;->negativePaddingInset(Lh11;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lh11;

    move-result-object v3

    invoke-virtual {v15, v2}, LfC;->p(Z)V

    move-object v4, v5

    goto/16 :goto_11

    :cond_5
    move-object/from16 v14, p6

    move/from16 v16, v11

    const v3, -0x6c17b455

    invoke-virtual {v15, v3}, LfC;->Z(I)V

    iget-object v3, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v3

    goto :goto_5

    :cond_6
    move-object v3, v12

    :goto_5
    const v4, -0x6c17b422

    invoke-virtual {v15, v4}, LfC;->Z(I)V

    if-nez v3, :cond_7

    move-object v4, v12

    goto :goto_6

    :cond_7
    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v3, v4, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v3

    new-instance v4, LGV;

    invoke-direct {v4, v3}, LGV;-><init>(F)V

    :goto_6
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    if-eqz v4, :cond_8

    iget v3, v4, LGV;->a:F

    goto :goto_7

    :cond_8
    int-to-float v3, v2

    :goto_7
    iget-object v4, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    if-eqz v4, :cond_9

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v4

    goto :goto_8

    :cond_9
    move-object v4, v12

    :goto_8
    const v5, -0x6c17b3d3

    invoke-virtual {v15, v5}, LfC;->Z(I)V

    if-nez v4, :cond_a

    move-object v5, v12

    goto :goto_9

    :cond_a
    sget-object v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v4, v5, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v4

    new-instance v5, LGV;

    invoke-direct {v5, v4}, LGV;-><init>(F)V

    :goto_9
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    if-eqz v5, :cond_b

    iget v4, v5, LGV;->a:F

    goto :goto_a

    :cond_b
    int-to-float v4, v2

    :goto_a
    iget-object v5, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    if-eqz v5, :cond_c

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v5

    goto :goto_b

    :cond_c
    move-object v5, v12

    :goto_b
    const v8, -0x6c17b384

    invoke-virtual {v15, v8}, LfC;->Z(I)V

    if-nez v5, :cond_d

    move-object v8, v12

    goto :goto_c

    :cond_d
    sget-object v8, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v5, v8, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v5

    new-instance v8, LGV;

    invoke-direct {v8, v5}, LGV;-><init>(F)V

    :goto_c
    invoke-virtual {v15, v2}, LfC;->p(Z)V

    if-eqz v8, :cond_e

    iget v5, v8, LGV;->a:F

    goto :goto_d

    :cond_e
    int-to-float v5, v2

    :goto_d
    iget-object v8, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    if-eqz v8, :cond_f

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v8

    goto :goto_e

    :cond_f
    move-object v8, v12

    :goto_e
    if-nez v8, :cond_10

    goto :goto_f

    :cond_10
    sget-object v11, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v8, v11, v15, v6}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v6

    new-instance v12, LGV;

    invoke-direct {v12, v6}, LGV;-><init>(F)V

    :goto_f
    if-eqz v12, :cond_11

    iget v6, v12, LGV;->a:F

    goto :goto_10

    :cond_11
    int-to-float v6, v2

    :goto_10
    sub-float v8, p1, v10

    sub-float/2addr v8, v3

    new-instance v11, LGV;

    invoke-direct {v11, v8}, LGV;-><init>(F)V

    int-to-float v8, v2

    invoke-static {v8, v11}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v8

    check-cast v8, LGV;

    iget v8, v8, LGV;->a:F

    new-instance v11, LGV;

    invoke-direct {v11, v4}, LGV;-><init>(F)V

    new-instance v4, LGV;

    invoke-direct {v4, v8}, LGV;-><init>(F)V

    invoke-static {v11, v4}, LHP;->H(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, LGV;

    iget v4, v4, LGV;->a:F

    new-instance v8, Ltk1;

    invoke-direct {v8, v3, v5, v4, v6}, Ltk1;-><init>(FFFF)V

    invoke-virtual {v15, v2}, LfC;->p(Z)V

    move-object v4, v8

    move-object v3, v14

    :goto_11
    new-instance v5, Lwk1;

    invoke-direct {v5, v10}, Lwk1;-><init>(F)V

    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    and-int v6, v6, v16

    if-ge v6, v9, :cond_12

    move v6, v2

    goto :goto_12

    :cond_12
    invoke-interface/range {p7 .. p7}, Ljava/util/List;->size()I

    move-result v6

    :goto_12
    if-eqz v0, :cond_13

    sget-object v8, LyV0;->k:LCn;

    :goto_13
    move-object/from16 v16, v8

    goto :goto_14

    :cond_13
    sget-object v8, LyV0;->l:LCn;

    goto :goto_13

    :goto_14
    sget-object v8, Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;->NONE:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    move-object/from16 v9, p4

    if-eq v9, v8, :cond_14

    const/4 v2, 0x1

    :cond_14
    if-eqz v0, :cond_15

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v3, v8}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v3

    :cond_15
    new-instance v8, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;

    move-object/from16 v12, p5

    move-object/from16 v11, p7

    move/from16 v13, p9

    move-object v9, v0

    invoke-direct/range {v8 .. v13}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$1;-><init>(LGV;FLjava/util/List;Lkotlin/jvm/functions/Function1;I)V

    const v0, 0xe0f61b3

    invoke-static {v15, v0, v8}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    shr-int/lit8 v8, p9, 0x6

    and-int/lit8 v8, v8, 0xe

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object/from16 v10, v16

    move/from16 v16, v8

    move-object v8, v10

    move-object v14, v0

    move v10, v2

    move-object/from16 v2, p3

    invoke-static/range {v2 .. v16}, Lbv2;->a(LXk1;Lh11;Ltk1;Lwk1;IFLCn;LGW1;ZLs71;LMW1;Ls9;LwB;LXB;I)V

    invoke-virtual {v15}, LfC;->r()LND1;

    move-result-object v10

    if-nez v10, :cond_16

    return-void

    :cond_16
    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;

    move/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPager$2;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;I)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_17
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_18
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method private final renderHorizontalPagerIndicator(LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V
    .locals 16

    move-object/from16 v0, p4

    check-cast v0, LfC;

    const v1, -0x4188a974

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, p6, 0x4

    sget-object v2, Le11;->a:Le11;

    if-eqz v1, :cond_0

    move-object v7, v2

    goto :goto_0

    :cond_0
    move-object/from16 v7, p3

    :goto_0
    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getSpacing()F

    move-result v1

    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getPadding()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    move-result-object v3

    const/4 v4, 0x6

    invoke-static {v2, v3, v0, v4}, Lcom/adapty/ui/internal/ui/ModifierKt;->marginsOrSkip(Lh11;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lh11;

    move-result-object v3

    invoke-interface {v3, v7}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    sget-object v4, LLh;->a:LV81;

    sget-object v5, LyV0;->k:LCn;

    const/4 v6, 0x0

    invoke-static {v4, v5, v0, v6}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v4

    iget-wide v8, v0, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v0, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_1

    invoke-virtual {v0, v9}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, LfC;->m0()V

    :goto_1
    sget-object v9, LTB;->f:LAb;

    invoke-static {v0, v4, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v0, v8, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->g:LAb;

    iget-boolean v8, v0, LfC;->S:Z

    if-nez v8, :cond_2

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3

    :cond_2
    invoke-static {v5, v0, v5, v4}, LLz;->s(ILfC;ILAb;)V

    :cond_3
    sget-object v4, LTB;->d:LAb;

    invoke-static {v0, v3, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual/range {p1 .. p1}, LXk1;->m()I

    move-result v3

    move v4, v6

    :goto_2
    const/4 v5, 0x1

    if-ge v4, v3, :cond_19

    move-object/from16 v8, p1

    iget-object v9, v8, LXk1;->d:LjG0;

    iget-object v9, v9, LjG0;->c:Ljava/lang/Object;

    check-cast v9, LLl1;

    invoke-virtual {v9}, LLl1;->h()I

    move-result v9

    if-ne v4, v9, :cond_4

    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getSelectedColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v9

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v9

    :goto_3
    const/4 v10, 0x0

    if-eqz v9, :cond_17

    const v11, 0x7a2a967b

    invoke-virtual {v0, v11}, LfC;->Z(I)V

    const v11, 0x35dd10f2

    invoke-virtual {v0, v11}, LfC;->Z(I)V

    invoke-virtual {v9}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v11

    invoke-static {v11, v0, v6}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object v11

    if-nez v11, :cond_5

    :goto_4
    move-object v11, v10

    goto/16 :goto_b

    :cond_5
    invoke-virtual {v9}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v9

    check-cast v9, Ljava/lang/Iterable;

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_7

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v13}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v13

    invoke-interface {v13, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Boolean;

    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    if-eqz v13, :cond_6

    goto :goto_5

    :cond_7
    move-object v12, v10

    :goto_5
    check-cast v12, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v12, :cond_8

    const/4 v9, -0x1

    goto :goto_6

    :cond_8
    sget-object v9, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    aget v9, v9, v12

    :goto_6
    const/4 v12, 0x2

    if-eq v9, v5, :cond_10

    if-eq v9, v12, :cond_9

    const v9, -0x60dd23f5

    invoke-virtual {v0, v9}, LfC;->Z(I)V

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    goto :goto_4

    :cond_9
    const v9, 0x2e6c7a8f

    const v13, -0x4792b755

    invoke-static {v0, v9, v0, v6, v13}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v9

    const/16 v13, 0x188

    invoke-static {v9, v11, v5, v0, v13}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v14

    if-eqz v14, :cond_b

    instance-of v15, v14, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v15, :cond_a

    move-object v14, v10

    :cond_a
    check-cast v14, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_7

    :cond_b
    move-object v14, v10

    :goto_7
    invoke-static {v9, v11, v6, v0, v13}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v9

    if-eqz v9, :cond_d

    instance-of v11, v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v11, :cond_c

    move-object v9, v10

    :cond_c
    check-cast v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_8

    :cond_d
    move-object v9, v10

    :goto_8
    if-eqz v14, :cond_e

    if-eqz v9, :cond_e

    new-instance v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v11, v14, v9}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_9

    :cond_e
    if-eqz v9, :cond_f

    new-instance v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v11, v9, v10, v12, v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_9

    :cond_f
    move-object v11, v10

    :goto_9
    invoke-virtual {v0, v6}, LfC;->p(Z)V

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    goto :goto_b

    :cond_10
    const v9, 0x2e6c79e3

    invoke-virtual {v0, v9}, LfC;->Z(I)V

    invoke-virtual {v0, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v9, :cond_11

    sget-object v9, LWB;->a:LZ81;

    if-ne v13, v9, :cond_13

    :cond_11
    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v13, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v11}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v11

    invoke-direct {v13, v11, v10, v12, v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v9, v13, v10, v12, v10}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v9}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v11

    instance-of v11, v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v11, :cond_12

    move-object v13, v9

    goto :goto_a

    :cond_12
    move-object v13, v10

    :goto_a
    invoke-virtual {v0, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    move-object v11, v13

    check-cast v11, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v0, v6}, LfC;->p(Z)V

    :goto_b
    invoke-virtual {v0, v6}, LfC;->p(Z)V

    if-eqz v11, :cond_14

    invoke-virtual {v11}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v9

    check-cast v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_c

    :cond_14
    move-object v9, v10

    :goto_c
    instance-of v12, v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    const-string v13, "null cannot be cast to non-null type com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite<T of com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite.cast>"

    if-eqz v12, :cond_15

    invoke-static {v11, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object v10

    goto :goto_d

    :cond_15
    instance-of v9, v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v9, :cond_16

    invoke-static {v11, v13}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object v10

    :cond_16
    :goto_d
    invoke-virtual {v0, v6}, LfC;->p(Z)V

    :cond_17
    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getDotSize()F

    move-result v9

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v9

    shr-int/lit8 v11, p5, 0x3

    and-int/lit16 v11, v11, 0x380

    move-object/from16 v12, p0

    invoke-direct {v12, v10, v9, v0, v11}, Lcom/adapty/ui/internal/ui/element/PagerElement;->RoundDot(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V

    invoke-virtual {v8}, LXk1;->m()I

    move-result v9

    sub-int/2addr v9, v5

    if-ge v4, v9, :cond_18

    int-to-float v5, v6

    invoke-static {v1, v5}, LGV;->a(FF)I

    move-result v5

    if-lez v5, :cond_18

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v5

    invoke-static {v0, v5}, LGz0;->q(LXB;Lh11;)V

    :cond_18
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_2

    :cond_19
    move-object/from16 v12, p0

    move-object/from16 v8, p1

    invoke-virtual {v0, v5}, LfC;->p(Z)V

    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v0

    if-nez v0, :cond_1a

    return-void

    :cond_1a
    new-instance v3, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;

    move-object/from16 v6, p2

    move/from16 v9, p6

    move-object v5, v8

    move-object v4, v12

    move/from16 v8, p5

    invoke-direct/range {v3 .. v9}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderHorizontalPagerIndicator$2;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;II)V

    iput-object v3, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private final renderPagerInternal(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v10, p2

    move/from16 v11, p4

    sget-object v12, LyV0;->f:LDn;

    move-object/from16 v13, p3

    check-cast v13, LfC;

    const v0, -0x1183c55d

    invoke-virtual {v13, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v11, 0xe

    const/4 v2, 0x4

    if-nez v0, :cond_1

    invoke-virtual {v13, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v11

    goto :goto_1

    :cond_1
    move v0, v11

    :goto_1
    and-int/lit8 v4, v11, 0x70

    if-nez v4, :cond_3

    invoke-virtual {v13, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v0, v4

    :cond_3
    and-int/lit16 v4, v11, 0x380

    if-nez v4, :cond_5

    invoke-virtual {v13, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v0, v4

    :cond_5
    move v14, v0

    and-int/lit16 v0, v14, 0x2db

    const/16 v4, 0x92

    if-ne v0, v4, :cond_7

    invoke-virtual {v13}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v13}, LfC;->R()V

    move-object v6, v1

    move-object v7, v3

    move-object v12, v10

    move-object v3, v13

    goto/16 :goto_f

    :cond_7
    :goto_4
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getContent()Ljava/util/List;

    move-result-object v6

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerState$1;

    invoke-direct {v0, v6}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerState$1;-><init>(Ljava/util/List;)V

    sget v4, LZk1;->a:F

    const/4 v15, 0x0

    new-array v4, v15, [Ljava/lang/Object;

    sget-object v5, LpP;->J:LPH1;

    invoke-virtual {v13, v15}, LfC;->d(I)Z

    move-result v7

    const/4 v8, 0x0

    invoke-virtual {v13, v8}, LfC;->c(F)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual {v13, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v9, LWB;->a:LZ81;

    if-nez v7, :cond_8

    if-ne v8, v9, :cond_9

    :cond_8
    new-instance v8, Li;

    const/4 v7, 0x5

    invoke-direct {v8, v0, v7}, Li;-><init>(Lte0;I)V

    invoke-virtual {v13, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v8, Lte0;

    invoke-static {v4, v5, v8, v13, v15}, LC90;->W([Ljava/lang/Object;LKL1;Lte0;LXB;I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LpP;

    iget-object v5, v4, LpP;->I:LOl1;

    invoke-virtual {v5, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, v4, LXk1;->r:Lt31;

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_a

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v5

    invoke-virtual {v13, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    move-object v7, v5

    check-cast v7, LV31;

    invoke-virtual {v13, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    move/from16 p3, v5

    const/4 v5, 0x0

    if-nez p3, :cond_b

    if-ne v8, v9, :cond_c

    :cond_b
    new-instance v8, LsW;

    invoke-direct {v8, v0, v7, v5}, LsW;-><init>(LSx0;LV31;LyF;)V

    invoke-virtual {v13, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_c
    check-cast v8, Lkotlin/jvm/functions/Function2;

    invoke-static {v13, v0, v8}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_d

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_d
    move-object v8, v0

    check-cast v8, LV31;

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_e

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    move-object/from16 v16, v0

    check-cast v16, LV31;

    sget-object v0, LP8;->b:LD02;

    invoke-virtual {v13, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {v13, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v17

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v17, :cond_f

    if-ne v5, v9, :cond_10

    :cond_f
    invoke-static {v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->areAnimationsDisabled(Landroid/content/Context;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v13, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v17

    const v0, -0xa1f36a8

    invoke-virtual {v13, v0}, LfC;->Z(I)V

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageIndex:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    if-eqz v0, :cond_18

    invoke-static {v13, v15}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v0

    invoke-static {}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->getLocalScreenInstance()Ldv1;

    move-result-object v5

    invoke-virtual {v13, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/internal/ui/NavigationEntry;

    filled-new-array {v4, v3, v1, v5}, [Ljava/lang/Object;

    move-result-object v19

    move/from16 v20, v15

    :goto_5
    if-ge v15, v2, :cond_11

    aget-object v2, v19, v15

    invoke-virtual {v13, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    or-int v20, v20, v2

    add-int/lit8 v15, v15, 0x1

    const/4 v2, 0x4

    goto :goto_5

    :cond_11
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v20, :cond_12

    if-ne v2, v9, :cond_13

    :cond_12
    move-object v2, v0

    goto :goto_6

    :cond_13
    move-object v15, v0

    move-object v0, v2

    move-object v2, v4

    const/16 v18, 0x1

    goto :goto_7

    :goto_6
    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;

    move-object v1, v4

    move-object v4, v5

    const/4 v5, 0x0

    const/16 v18, 0x1

    move-object v15, v2

    move-object v2, v3

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$1$1;-><init>(LXk1;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/element/PagerElement;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)V

    move-object v2, v1

    move-object v1, v3

    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {v13, v2, v0}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageIndex:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    const/16 v3, 0x40

    invoke-static {v15, v0, v13, v3}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsInt(Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    if-gez v3, :cond_14

    const/4 v3, 0x0

    :cond_14
    const/4 v4, 0x0

    invoke-static {v0, v4, v3}, Lfk0;->r(III)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_8

    :cond_15
    const/4 v5, 0x0

    :goto_8
    invoke-virtual {v13, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v13, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_16

    if-ne v3, v9, :cond_17

    :cond_16
    new-instance v3, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$2$1;

    const/4 v0, 0x0

    invoke-direct {v3, v5, v2, v0}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$2$1;-><init>(Ljava/lang/Integer;LXk1;LyF;)V

    invoke-virtual {v13, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    check-cast v3, Lkotlin/jvm/functions/Function2;

    invoke-static {v13, v5, v3}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v4, 0x0

    goto :goto_9

    :cond_18
    move-object v2, v4

    const/16 v18, 0x1

    move v4, v15

    :goto_9
    invoke-virtual {v13, v4}, LfC;->p(Z)V

    const v0, -0xa1f32cb

    invoke-virtual {v13, v0}, LfC;->Z(I)V

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->animation:Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    if-eqz v0, :cond_1b

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v0

    move/from16 v3, v18

    if-le v0, v3, :cond_1b

    invoke-interface {v7}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1a

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    sget-object v3, Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;->CANCEL_ANIMATION:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    if-ne v0, v3, :cond_19

    invoke-interface {v8}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1a

    :cond_19
    invoke-interface/range {v16 .. v16}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1a

    const/4 v3, 0x1

    goto :goto_a

    :cond_1a
    const/4 v3, 0x0

    :goto_a
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;

    const/4 v9, 0x0

    move-object v4, v1

    move-object v5, v2

    move-object v1, v7

    move-object v2, v8

    move-object/from16 v8, v16

    move/from16 v7, v17

    invoke-direct/range {v0 .. v9}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$3;-><init>(Ld02;LV31;ZLcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Ljava/util/List;ZLV31;LyF;)V

    move-object v1, v4

    move-object v2, v5

    move-object v5, v6

    invoke-static {v13, v15, v0}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    :goto_b
    const/4 v4, 0x0

    goto :goto_c

    :cond_1b
    move-object v5, v6

    goto :goto_b

    :goto_c
    invoke-virtual {v13, v4}, LfC;->p(Z)V

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    sget-object v3, Le11;->a:Le11;

    if-eqz v0, :cond_1c

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->getHasAnyNegative(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z

    move-result v0

    const/4 v4, 0x1

    if-ne v0, v4, :cond_1c

    sget-object v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;

    invoke-static {v3, v0}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    :cond_1c
    sget-object v7, Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;->INSTANCE:Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;

    invoke-interface {v3, v7}, Lh11;->then(Lh11;)Lh11;

    move-result-object v8

    iget-object v0, v1, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagerIndicator:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    if-nez v0, :cond_1d

    const v0, -0xa1f2f1a

    invoke-virtual {v13, v0}, LfC;->Z(I)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;

    move-object/from16 v3, p1

    move-object v4, v10

    move v6, v14

    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$4;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;I)V

    move-object v6, v1

    const v1, 0x5718d71

    invoke-static {v13, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v4, 0xc30

    const/4 v5, 0x4

    move-object v0, v8

    move-object v1, v12

    move-object v3, v13

    invoke-static/range {v0 .. v5}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    move-object v8, v3

    const/4 v4, 0x0

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    :goto_d
    move-object/from16 v7, p1

    move-object/from16 v12, p2

    goto/16 :goto_f

    :cond_1d
    move-object v6, v1

    move-object v1, v2

    move-object v10, v8

    move-object v9, v12

    move-object v8, v13

    move v2, v14

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getLayout()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;

    move-result-object v0

    sget-object v3, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;->OVERLAID:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;

    if-eq v0, v3, :cond_1f

    iget-object v0, v6, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagerIndicator:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;->getVAlign()Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v0

    sget-object v3, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->CENTER:Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    if-ne v0, v3, :cond_1e

    goto :goto_e

    :cond_1e
    const v0, -0xa1f28b0

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;

    move-object v4, v1

    move-object v3, v6

    move-object/from16 v1, p2

    move-object v6, v5

    move-object/from16 v5, p1

    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$6;-><init>(Lh11;ILcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    const v1, -0x4e7a4806

    invoke-static {v8, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v4, 0xc06

    const/4 v5, 0x6

    const/4 v1, 0x0

    move-object v0, v7

    move-object v3, v8

    invoke-static/range {v0 .. v5}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    const/4 v4, 0x0

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    move-object/from16 v6, p0

    goto :goto_d

    :cond_1f
    :goto_e
    const v0, -0xa1f2d1c    # -5.6999603E32f

    invoke-virtual {v8, v0}, LfC;->Z(I)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move v6, v2

    move-object v2, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$5;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;I)V

    move-object v6, v1

    move-object v7, v3

    move-object v12, v4

    const v1, 0x5400c9da

    invoke-static {v8, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v4, 0xc30

    const/4 v5, 0x4

    move-object v3, v8

    move-object v1, v9

    move-object v0, v10

    invoke-static/range {v0 .. v5}, Lpe0;->c(Lh11;Lp7;LwB;LXB;II)V

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, LfC;->p(Z)V

    :goto_f
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v0

    if-nez v0, :cond_20

    return-void

    :cond_20
    new-instance v1, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$7;

    invoke-direct {v1, v6, v7, v12, v11}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$7;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;Lkotlin/jvm/functions/Function1;Lh11;I)V

    iput-object v1, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method private final slideBackToStart(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXk1;",
            "I",
            "Lcom/adapty/ui/internal/ui/attributes/Transition;",
            "Lcom/adapty/ui/internal/ui/attributes/Transition;",
            "Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p1

    move/from16 v1, p2

    move-object/from16 v2, p6

    instance-of v3, v2, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;

    iget v4, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->label:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->label:I

    move-object/from16 v4, p0

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;

    move-object/from16 v4, p0

    invoke-direct {v3, v4, v2}, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LyF;)V

    :goto_0
    iget-object v2, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->result:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->label:I

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    sget-object v10, LTi2;->a:LTi2;

    if-eqz v6, :cond_4

    if-eq v6, v9, :cond_3

    if-eq v6, v8, :cond_2

    if-ne v6, v7, :cond_1

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v10

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v10

    :cond_3
    iget v0, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->I$0:I

    iget-object v1, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->L$0:Ljava/lang/Object;

    check-cast v1, LXk1;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v16, v1

    move v1, v0

    move-object/from16 v0, v16

    goto :goto_1

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v2

    iget v2, v2, LKk1;->b:I

    invoke-virtual {v0}, LXk1;->l()LKk1;

    move-result-object v6

    iget v6, v6, LKk1;->c:I

    iget-object v11, v0, LXk1;->d:LjG0;

    iget-object v11, v11, LjG0;->c:Ljava/lang/Object;

    check-cast v11, LLl1;

    invoke-virtual {v11}, LLl1;->h()I

    move-result v11

    if-ne v11, v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual/range {p4 .. p4}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getDurationMillis$adapty_ui_release()F

    move-result v12

    invoke-virtual/range {p4 .. p4}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getStartDelayMillis$adapty_ui_release()F

    move-result v13

    add-float/2addr v13, v12

    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getDurationMillis$adapty_ui_release()F

    move-result v12

    sub-float v12, v13, v12

    const/4 v14, 0x0

    cmpg-float v15, v12, v14

    if-gez v15, :cond_6

    move v12, v14

    :cond_6
    if-eqz p5, :cond_9

    float-to-double v6, v13

    invoke-static {v6, v7}, Lfk0;->m0(D)J

    move-result-wide v6

    const-wide/16 v11, 0x1f4

    cmp-long v2, v6, v11

    if-gez v2, :cond_7

    move-wide v6, v11

    :cond_7
    iput-object v0, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->L$0:Ljava/lang/Object;

    iput v1, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->I$0:I

    iput v9, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->label:I

    invoke-static {v6, v7, v3}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v5, :cond_8

    goto :goto_2

    :cond_8
    :goto_1
    const/4 v2, 0x0

    iput-object v2, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->L$0:Ljava/lang/Object;

    iput v8, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->label:I

    invoke-static {v0, v1, v3}, LXk1;->t(LXk1;ILAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_a

    goto :goto_2

    :cond_9
    sub-int/2addr v1, v11

    add-int/2addr v2, v6

    mul-int/2addr v2, v1

    int-to-float v1, v2

    invoke-virtual/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getDurationMillis$adapty_ui_release()F

    move-result v2

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    invoke-static {v12}, Lfk0;->l0(F)I

    move-result v6

    invoke-static/range {p3 .. p3}, Lcom/adapty/ui/internal/ui/attributes/TransitionKt;->getEasing(Lcom/adapty/ui/internal/ui/attributes/Transition;)LNY;

    move-result-object v8

    new-instance v9, Llf2;

    invoke-direct {v9, v2, v6, v8}, Llf2;-><init>(IILNY;)V

    iput v7, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideBackToStart$1;->label:I

    invoke-static {v0, v1, v9, v3}, LZI;->f(LdO1;FLf80;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_a

    :goto_2
    return-object v5

    :cond_a
    :goto_3
    return-object v10
.end method

.method private final slideNext(LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXk1;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;",
            "Z",
            "Lte0;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v7, p2

    move-object/from16 v8, p3

    move/from16 v4, p4

    move-object/from16 v9, p5

    move-object/from16 v2, p6

    instance-of v3, v2, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;

    iget v5, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    const/high16 v6, -0x80000000

    and-int v10, v5, v6

    if-eqz v10, :cond_0

    sub-int/2addr v5, v6

    iput v5, v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    :goto_0
    move-object v10, v3

    goto :goto_1

    :cond_0
    new-instance v3, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;

    invoke-direct {v3, v0, v2}, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v2, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->result:Ljava/lang/Object;

    sget-object v11, LTG;->a:LTG;

    iget v3, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    const/4 v6, 0x4

    const/4 v5, 0x3

    const/4 v12, 0x2

    sget-object v13, LTi2;->a:LTi2;

    const/4 v14, 0x1

    const/4 v15, 0x0

    if-eqz v3, :cond_5

    if-eq v3, v14, :cond_4

    if-eq v3, v12, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v6, :cond_1

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v13

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-boolean v1, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->Z$0:Z

    iget-object v3, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$4:Ljava/lang/Object;

    check-cast v3, Lte0;

    iget-object v4, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$3:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    iget-object v5, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    iget-object v7, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$1:Ljava/lang/Object;

    check-cast v7, LXk1;

    iget-object v8, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$0:Ljava/lang/Object;

    check-cast v8, Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v0, v7

    move-object v7, v5

    move-object v5, v0

    move-object v9, v3

    move-object v0, v8

    move v8, v1

    goto/16 :goto_3

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v13

    :cond_4
    iget-boolean v1, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->Z$0:Z

    iget-object v3, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$4:Ljava/lang/Object;

    check-cast v3, Lte0;

    iget-object v4, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$3:Ljava/lang/Object;

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    iget-object v5, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    iget-object v6, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$1:Ljava/lang/Object;

    check-cast v6, LXk1;

    iget-object v7, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v7

    move-object v7, v4

    move-object v4, v8

    move-object v8, v6

    move-object v6, v5

    move-object v5, v8

    move v8, v1

    move-object v9, v3

    goto :goto_2

    :cond_5
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v1, LXk1;->d:LjG0;

    iget-object v2, v2, LjG0;->c:Ljava/lang/Object;

    check-cast v2, LLl1;

    invoke-virtual {v2}, LLl1;->h()I

    move-result v2

    add-int/2addr v2, v14

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v3

    rem-int/2addr v2, v3

    if-nez v2, :cond_8

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;->getRepeatTransition$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Transition;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;->getPageTransition$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Transition;

    move-result-object v2

    iput-object v0, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$0:Ljava/lang/Object;

    iput-object v1, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$1:Ljava/lang/Object;

    iput-object v7, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$2:Ljava/lang/Object;

    iput-object v8, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$3:Ljava/lang/Object;

    iput-object v9, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$4:Ljava/lang/Object;

    iput-boolean v4, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->Z$0:Z

    iput v14, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    move-object v4, v2

    const/4 v2, 0x0

    move/from16 v5, p4

    move-object v6, v10

    invoke-direct/range {v0 .. v6}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideBackToStart(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;

    move-result-object v2

    move v4, v5

    if-ne v2, v11, :cond_6

    goto :goto_4

    :cond_6
    move-object v5, v1

    move-object v6, v7

    move-object v7, v8

    move v8, v4

    move-object v4, v0

    :goto_2
    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$0:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$1:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$2:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$3:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$4:Ljava/lang/Object;

    iput v12, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    invoke-direct/range {v4 .. v10}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideNext(LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v11, :cond_a

    goto :goto_4

    :cond_7
    invoke-interface {v9}, Lte0;->invoke()Ljava/lang/Object;

    return-object v13

    :cond_8
    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;->getPageTransition$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Transition;

    move-result-object v3

    iput-object v0, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$0:Ljava/lang/Object;

    iput-object v1, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$1:Ljava/lang/Object;

    iput-object v7, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$2:Ljava/lang/Object;

    iput-object v8, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$3:Ljava/lang/Object;

    iput-object v9, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$4:Ljava/lang/Object;

    iput-boolean v4, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->Z$0:Z

    iput v5, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideToPage(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v11, :cond_9

    goto :goto_4

    :cond_9
    move-object/from16 v0, p0

    move-object/from16 v5, p1

    move-object v4, v8

    move/from16 v8, p4

    :goto_3
    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$0:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$1:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$2:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$3:Ljava/lang/Object;

    iput-object v15, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->L$4:Ljava/lang/Object;

    iput v6, v10, Lcom/adapty/ui/internal/ui/element/PagerElement$slideNext$1;->label:I

    move-object v6, v7

    move-object v7, v4

    move-object v4, v0

    invoke-direct/range {v4 .. v10}, Lcom/adapty/ui/internal/ui/element/PagerElement;->slideNext(LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_a

    :goto_4
    return-object v11

    :cond_a
    return-object v13
.end method

.method private final slideToPage(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXk1;",
            "I",
            "Lcom/adapty/ui/internal/ui/attributes/Transition;",
            "Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p5, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;

    iget v1, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;

    invoke-direct {v0, p0, p5}, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LyF;)V

    :goto_0
    iget-object p5, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_3
    iget p2, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->L$0:Ljava/lang/Object;

    check-cast p1, LXk1;

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p4, :cond_7

    invoke-virtual {p3}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getStartDelayMillis$adapty_ui_release()F

    move-result p3

    float-to-double p3, p3

    invoke-static {p3, p4}, Lfk0;->m0(D)J

    move-result-wide p3

    const-wide/16 v7, 0x1f4

    cmp-long p5, p3, v7

    if-gez p5, :cond_5

    move-wide p3, v7

    :cond_5
    iput-object p1, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->L$0:Ljava/lang/Object;

    iput p2, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->I$0:I

    iput v6, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    invoke-static {p3, p4, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_6

    goto :goto_2

    :cond_6
    :goto_1
    const/4 p3, 0x0

    iput-object p3, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->L$0:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    invoke-static {p1, p2, v0}, LXk1;->t(LXk1;ILAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    goto :goto_2

    :cond_7
    invoke-virtual {p3}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getDurationMillis$adapty_ui_release()F

    move-result p4

    invoke-static {p4}, Lfk0;->l0(F)I

    move-result p4

    invoke-virtual {p3}, Lcom/adapty/ui/internal/ui/attributes/Transition;->getStartDelayMillis$adapty_ui_release()F

    move-result p5

    invoke-static {p5}, Lfk0;->l0(F)I

    move-result p5

    invoke-static {p3}, Lcom/adapty/ui/internal/ui/attributes/TransitionKt;->getEasing(Lcom/adapty/ui/internal/ui/attributes/Transition;)LNY;

    move-result-object p3

    new-instance v2, Llf2;

    invoke-direct {v2, p4, p5, p3}, Llf2;-><init>(IILNY;)V

    iput v4, v0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    invoke-static {p1, p2, v2, v0, v5}, LXk1;->g(LXk1;ILlf2;LAF;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    :goto_2
    return-object v1

    :cond_8
    return-object v3
.end method


# virtual methods
.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->anyLayoutVariant(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;)Z

    move-result p1

    return p1
.end method

.method public final getAnimation$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->animation:Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public bridge synthetic getContent()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getContent()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getContent()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->content:Ljava/util/List;

    return-object v0
.end method

.method public final getInteractionBehavior$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->interactionBehavior:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->getLayoutRelevantProps(Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public final getPageHeight$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PageSize;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageHeight:Lcom/adapty/ui/internal/ui/attributes/PageSize;

    return-object v0
.end method

.method public final getPageIndex$adapty_ui_release()Lcom/adapty/ui/internal/utils/TwoWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageIndex:Lcom/adapty/ui/internal/utils/TwoWayBinding;

    return-object v0
.end method

.method public final getPagePadding$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagePadding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    return-object v0
.end method

.method public final getPageWidth$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PageSize;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pageWidth:Lcom/adapty/ui/internal/ui/attributes/PageSize;

    return-object v0
.end method

.method public final getPagerIndicator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->pagerIndicator:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    return-object v0
.end method

.method public final getSpacing$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->spacing:Ljava/lang/Float;

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->layoutRelevantPropsResolved(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setContent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/PagerElement;->setContent(Ljava/util/List;)V

    return-void
.end method

.method public setContent(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;->content:Ljava/util/List;

    return-void
.end method

.method public toComposable(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    const-string v0, "dispatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modifier"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$toComposable$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/PagerElement$toComposable$1;-><init>(Lcom/adapty/ui/internal/ui/element/PagerElement;Lkotlin/jvm/functions/Function1;Lh11;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, 0x30edff1a

    invoke-direct {p1, v0, p2, v1}, LwB;-><init>(Ljava/lang/Object;ZI)V

    return-object p1
.end method

.method public toComposableInColumn(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbA;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInColumn(Lcom/adapty/ui/internal/ui/element/UIElement;LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

.method public toComposableInRow(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LkK1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            ")",
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/UIElement$DefaultImpls;->toComposableInRow(Lcom/adapty/ui/internal/ui/element/UIElement;LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;

    move-result-object p1

    return-object p1
.end method

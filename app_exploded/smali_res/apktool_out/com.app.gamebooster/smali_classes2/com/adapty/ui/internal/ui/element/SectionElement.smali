.class public final Lcom/adapty/ui/internal/ui/element/SectionElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/ui/element/UIElement;
.implements Lcom/adapty/ui/internal/ui/element/MultiContainer;


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/SectionElement$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u0008\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00017B?\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0017\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u000fH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ1\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00100!2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010$\u001a\u0004\u0008%\u0010&R(\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\'\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010,\u001a\u0004\u0008-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010/\u001a\u0004\u00080\u00101R\u001a\u0010\u000c\u001a\u00020\u000b8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u00102\u001a\u0004\u00083\u00104R\u0014\u00106\u001a\u00020\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00085\u00104\u00a8\u00068"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/SectionElement;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/ui/element/MultiContainer;",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "index",
        "",
        "content",
        "",
        "animationDurationMillis",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "animationInterpolator",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "<init>",
        "(Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/element/BaseProps;)V",
        "Lkotlin/Function1;",
        "LTi2;",
        "renderChild",
        "renderSection",
        "(LHe0;LXB;I)V",
        "layoutRelevantPropsResolved",
        "(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "",
        "predicate",
        "anyLayoutVariant",
        "(Lkotlin/jvm/functions/Function1;)Z",
        "activeSlotOrNull$adapty_ui_release",
        "(LXB;I)Lcom/adapty/ui/internal/ui/element/UIElement;",
        "activeSlotOrNull",
        "Lcom/adapty/ui/internal/store/Message;",
        "dispatch",
        "Lh11;",
        "modifier",
        "Lkotlin/Function0;",
        "toComposable",
        "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "getIndex$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "Ljava/util/List;",
        "getContent",
        "()Ljava/util/List;",
        "setContent",
        "(Ljava/util/List;)V",
        "Ljava/lang/Integer;",
        "getAnimationDurationMillis$adapty_ui_release",
        "()Ljava/lang/Integer;",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "getAnimationInterpolator$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getBaseProps",
        "()Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "getLayoutRelevantProps",
        "layoutRelevantProps",
        "Companion",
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

.field public static final Companion:Lcom/adapty/ui/internal/ui/element/SectionElement$Companion;


# instance fields
.field private final animationDurationMillis:Ljava/lang/Integer;

.field private final animationInterpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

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

.field private final index:Lcom/adapty/ui/internal/utils/OneWayBinding;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/ui/element/SectionElement$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/element/SectionElement$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/SectionElement;->Companion:Lcom/adapty/ui/internal/ui/element/SectionElement$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/element/BaseProps;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "Ljava/lang/Integer;",
            "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")V"
        }
    .end annotation

    const-string v0, "index"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "animationInterpolator"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "baseProps"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->index:Lcom/adapty/ui/internal/utils/OneWayBinding;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->content:Ljava/util/List;

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->animationDurationMillis:Ljava/lang/Integer;

    .line 5
    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->animationInterpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/element/BaseProps;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    const/4 p3, 0x0

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 7
    new-instance p4, Lcom/adapty/ui/internal/ui/attributes/Interpolator$Named;

    const-string p3, "ease_in_out"

    invoke-direct {p4, p3}, Lcom/adapty/ui/internal/ui/attributes/Interpolator$Named;-><init>(Ljava/lang/String;)V

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    .line 8
    sget-object p3, Lcom/adapty/ui/internal/ui/element/BaseProps;->Companion:Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

    invoke-virtual {p3}, Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;->getEMPTY()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p5

    :cond_2
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/SectionElement;-><init>(Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-void
.end method

.method public static final synthetic access$renderSection(Lcom/adapty/ui/internal/ui/element/SectionElement;LHe0;LXB;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/SectionElement;->renderSection(LHe0;LXB;I)V

    return-void
.end method

.method private final renderSection(LHe0;LXB;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHe0;",
            "LXB;",
            "I)V"
        }
    .end annotation

    move-object v7, p2

    check-cast v7, LfC;

    const p2, -0x2ae14f35

    invoke-virtual {v7, p2}, LfC;->a0(I)LfC;

    and-int/lit8 p2, p3, 0xe

    if-nez p2, :cond_1

    invoke-virtual {v7, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x4

    goto :goto_0

    :cond_0
    const/4 p2, 0x2

    :goto_0
    or-int/2addr p2, p3

    goto :goto_1

    :cond_1
    move p2, p3

    :goto_1
    and-int/lit8 v0, p3, 0x70

    if-nez v0, :cond_3

    invoke-virtual {v7, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x20

    goto :goto_2

    :cond_2
    const/16 v0, 0x10

    :goto_2
    or-int/2addr p2, v0

    :cond_3
    and-int/lit8 v0, p2, 0x5b

    const/16 v1, 0x12

    if-ne v0, v1, :cond_5

    invoke-virtual {v7}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v7}, LfC;->R()V

    goto/16 :goto_8

    :cond_5
    :goto_3
    const/4 v10, 0x0

    invoke-static {v7, v10}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->index:Lcom/adapty/ui/internal/utils/OneWayBinding;

    const/16 v2, 0x40

    invoke-static {v0, v1, v7, v2}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsInt(Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_4

    :cond_6
    move v0, v10

    :goto_4
    if-ltz v0, :cond_e

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_e

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->animationDurationMillis:Ljava/lang/Integer;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-gtz v2, :cond_7

    goto :goto_5

    :cond_7
    const v2, 0x189cc09d

    invoke-virtual {v7, v2}, LfC;->Z(I)V

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->animationInterpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    invoke-static {v2}, Lcom/adapty/ui/internal/ui/attributes/AnimationKt;->toEasing(Lcom/adapty/ui/internal/ui/attributes/Interpolator;)LNY;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v7, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_8

    sget-object v3, LWB;->a:LZ81;

    if-ne v4, v3, :cond_9

    :cond_8
    new-instance v4, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;

    invoke-direct {v4, v1, v2}, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;-><init>(Ljava/lang/Integer;LNY;)V

    invoke-virtual {v7, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    move-object v2, v4

    check-cast v2, Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$3;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$3;-><init>(LHe0;I)V

    const p2, 0x6e7f5fc6

    invoke-static {v7, p2, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v6

    const v8, 0x186000

    const/16 v9, 0x2a

    const/4 v1, 0x0

    const/4 v3, 0x0

    const-string v4, "SectionAnimatedContent"

    const/4 v5, 0x0

    invoke-static/range {v0 .. v9}, Lfc;->b(Ljava/lang/Object;Lh11;Lkotlin/jvm/functions/Function1;Lp7;Ljava/lang/String;Lkotlin/jvm/functions/Function1;LwB;LXB;II)V

    invoke-virtual {v7, v10}, LfC;->p(Z)V

    goto :goto_8

    :cond_a
    :goto_5
    const v1, 0x189cbfb9

    invoke-virtual {v7, v1}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-interface {v1}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getEventHandlers$adapty_ui_release()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    if-eqz v2, :cond_c

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    goto :goto_6

    :cond_b
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_7

    :cond_c
    :goto_6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    :goto_7
    const v2, 0x189cc063

    invoke-virtual {v7, v2, v1}, LfC;->V(ILjava/lang/Object;)V

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    shl-int/lit8 p2, p2, 0x3

    and-int/lit8 p2, p2, 0x70

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, v0, v7, p2}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7, v10}, LfC;->p(Z)V

    invoke-virtual {v7, v10}, LfC;->p(Z)V

    :goto_8
    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object p2

    if-nez p2, :cond_d

    goto :goto_9

    :cond_d
    new-instance v0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$4;

    invoke-direct {v0, p0, p1, p3}, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$4;-><init>(Lcom/adapty/ui/internal/ui/element/SectionElement;LHe0;I)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_e
    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object p2

    if-nez p2, :cond_f

    :goto_9
    return-void

    :cond_f
    new-instance v0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$1;

    invoke-direct {v0, p0, p1, p3}, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$1;-><init>(Lcom/adapty/ui/internal/ui/element/SectionElement;LHe0;I)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void
.end method


# virtual methods
.method public final activeSlotOrNull$adapty_ui_release(LXB;I)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 3

    check-cast p1, LfC;

    const p2, 0xfcd983b

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->index:Lcom/adapty/ui/internal/utils/OneWayBinding;

    const/16 v2, 0x40

    invoke-static {v0, v1, p1, v2}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/script/StateHandlerKt;->toJsInt(Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, p2

    :goto_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return-object v0
.end method

.method public anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")Z"
        }
    .end annotation

    const-string v0, "predicate"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return v2

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-interface {v1, p1}, Lcom/adapty/ui/internal/ui/element/UIElement;->anyLayoutVariant(Lkotlin/jvm/functions/Function1;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_2
    return v2
.end method

.method public final getAnimationDurationMillis$adapty_ui_release()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->animationDurationMillis:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getAnimationInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->animationInterpolator:Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    return-object v0
.end method

.method public getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->baseProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public bridge synthetic getContent()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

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
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->content:Ljava/util/List;

    return-object v0
.end method

.method public final getIndex$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->index:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/SectionElement;->getContent()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/UIElement;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/adapty/ui/internal/ui/element/UIElement;->getLayoutRelevantProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    sget-object v0, Lcom/adapty/ui/internal/ui/element/BaseProps;->Companion:Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;->getEMPTY()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    return-object v0
.end method

.method public layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    check-cast p1, LfC;

    const v0, 0x4c715b

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    and-int/lit8 p2, p2, 0xe

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/SectionElement;->activeSlotOrNull$adapty_ui_release(LXB;I)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p2

    const/4 v0, 0x0

    if-nez p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/internal/ui/element/UIElement;->layoutRelevantPropsResolved(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p2

    :goto_0
    if-nez p2, :cond_1

    sget-object p2, Lcom/adapty/ui/internal/ui/element/BaseProps;->Companion:Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;->getEMPTY()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p2

    :cond_1
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object p2
.end method

.method public bridge synthetic setContent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/SectionElement;->setContent(Ljava/util/List;)V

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
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement;->content:Ljava/util/List;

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

    new-instance v0, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;

    invoke-direct {v0, p2, p0, p1}, Lcom/adapty/ui/internal/ui/element/SectionElement$toComposable$1;-><init>(Lh11;Lcom/adapty/ui/internal/ui/element/SectionElement;Lkotlin/jvm/functions/Function1;)V

    new-instance p1, LwB;

    const/4 p2, 0x1

    const v1, -0x4fdedfa2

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

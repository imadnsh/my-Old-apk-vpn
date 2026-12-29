.class public final Lcom/adapty/ui/internal/utils/InsetWrapperKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/utils/InsetWrapperKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0005*\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0006\u001a\u000f\u0010\u0008\u001a\u00020\u0007H\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0015\u0010\u000c\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0004*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\" \u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u001a8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0014\u0010 \u001a\u00020\u001f8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008 \u0010!\" \u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u001a8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u001c\u001a\u0004\u0008#\u0010\u001e\" \u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0\u001a8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008%\u0010\u001c\u001a\u0004\u0008&\u0010\u001e\u00a8\u0006\'"
    }
    d2 = {
        "Llt2;",
        "Lcom/adapty/ui/internal/utils/InsetWrapper$System;",
        "wrap",
        "(Llt2;)Lcom/adapty/ui/internal/utils/InsetWrapper$System;",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;",
        "(Lcom/adapty/ui/AdaptyFlowInsets;)Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;",
        "Lcom/adapty/ui/internal/utils/InsetWrapper;",
        "getInsets",
        "(LXB;I)Lcom/adapty/ui/internal/utils/InsetWrapper;",
        "Landroid/view/View;",
        "LSw0;",
        "rootBarOrCutoutInsets",
        "(Landroid/view/View;)LSw0;",
        "",
        "systemInsetsDelivered",
        "(LXB;I)Z",
        "LbJ0;",
        "layoutDirection",
        "fallbackBarOrCutoutInsets",
        "(Landroid/view/View;LbJ0;)Lcom/adapty/ui/AdaptyFlowInsets;",
        "LcR;",
        "density",
        "Lcom/adapty/ui/internal/utils/SafeAreaInsets;",
        "computeSafeAreaInsets",
        "(LcR;LbJ0;LXB;I)Lcom/adapty/ui/internal/utils/SafeAreaInsets;",
        "Ldv1;",
        "LocalCustomInsets",
        "Ldv1;",
        "getLocalCustomInsets",
        "()Ldv1;",
        "",
        "INSETS_DELIVERY_WAIT_FRAMES",
        "I",
        "LocalSafeAreaInsets",
        "getLocalSafeAreaInsets",
        "Lcom/adapty/ui/internal/utils/ScreenDimensions;",
        "LocalScreenDimensions",
        "getLocalScreenDimensions",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSETS_DELIVERY_WAIT_FRAMES:I = 0x3

.field private static final LocalCustomInsets:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalSafeAreaInsets:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalScreenDimensions:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lcom/adapty/ui/internal/utils/InsetWrapperKt$LocalCustomInsets$1;->INSTANCE:Lcom/adapty/ui/internal/utils/InsetWrapperKt$LocalCustomInsets$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalCustomInsets:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/utils/InsetWrapperKt$LocalSafeAreaInsets$1;->INSTANCE:Lcom/adapty/ui/internal/utils/InsetWrapperKt$LocalSafeAreaInsets$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalSafeAreaInsets:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/utils/InsetWrapperKt$LocalScreenDimensions$1;->INSTANCE:Lcom/adapty/ui/internal/utils/InsetWrapperKt$LocalScreenDimensions$1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalScreenDimensions:Ldv1;

    return-void
.end method

.method public static final computeSafeAreaInsets(LcR;LbJ0;LXB;I)Lcom/adapty/ui/internal/utils/SafeAreaInsets;
    .locals 7

    const-string p3, "density"

    invoke-static {p0, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "layoutDirection"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const p3, -0x768fa24a

    invoke-virtual {p2, p3}, LfC;->Z(I)V

    const/4 p3, 0x0

    invoke-static {p2, p3}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->getInsets(LXB;I)Lcom/adapty/ui/internal/utils/InsetWrapper;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/utils/SafeAreaInsets;

    invoke-virtual {v0, p0, p1}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getLeft(LcR;LbJ0;)I

    move-result v2

    invoke-interface {p0, v2}, LcR;->X(I)F

    move-result v2

    invoke-virtual {v0, p0}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getTop(LcR;)I

    move-result v3

    invoke-interface {p0, v3}, LcR;->X(I)F

    move-result v3

    invoke-virtual {v0, p0, p1}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getRight(LcR;LbJ0;)I

    move-result p1

    invoke-interface {p0, p1}, LcR;->X(I)F

    move-result v4

    invoke-virtual {v0, p0}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getBottom(LcR;)I

    move-result p1

    invoke-interface {p0, p1}, LcR;->X(I)F

    move-result v5

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;-><init>(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v1
.end method

.method public static final fallbackBarOrCutoutInsets(Landroid/view/View;LbJ0;)Lcom/adapty/ui/AdaptyFlowInsets;
    .locals 10

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "layoutDirection"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->rootBarOrCutoutInsets(Landroid/view/View;)LSw0;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object p0, Lcom/adapty/ui/AdaptyFlowInsets;->None:Lcom/adapty/ui/AdaptyFlowInsets;

    return-object p0

    :cond_0
    sget-object v1, LSw0;->e:LSw0;

    invoke-virtual {v0, v1}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p0, Lcom/adapty/ui/AdaptyFlowInsets;->None:Lcom/adapty/ui/AdaptyFlowInsets;

    return-object p0

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-lez v3, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    if-lez v3, :cond_2

    if-lez v1, :cond_2

    if-lez v2, :cond_2

    move v3, v4

    goto :goto_0

    :cond_2
    move v3, v5

    :goto_0
    const/4 v6, 0x2

    new-array v6, v6, [I

    if-eqz v3, :cond_3

    invoke-virtual {p0, v6}, Landroid/view/View;->getLocationInWindow([I)V

    goto :goto_1

    :cond_3
    sget-object v7, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v8, Lcom/adapty/ui/internal/utils/InsetWrapperKt$fallbackBarOrCutoutInsets$1;->INSTANCE:Lcom/adapty/ui/internal/utils/InsetWrapperKt$fallbackBarOrCutoutInsets$1;

    invoke-static {v7, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_1
    if-eqz v3, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v7

    goto :goto_2

    :cond_4
    move v7, v1

    :goto_2
    if-eqz v3, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    goto :goto_3

    :cond_5
    move p0, v2

    :goto_3
    aget v3, v6, v5

    if-gez v3, :cond_6

    move v8, v5

    goto :goto_4

    :cond_6
    move v8, v3

    :goto_4
    aget v6, v6, v4

    if-gez v6, :cond_7

    move v9, v5

    goto :goto_5

    :cond_7
    move v9, v6

    :goto_5
    add-int/2addr v3, v7

    sub-int/2addr v1, v3

    if-gez v1, :cond_8

    move v1, v5

    :cond_8
    add-int/2addr v6, p0

    sub-int/2addr v2, v6

    if-gez v2, :cond_9

    move v2, v5

    :cond_9
    iget p0, v0, LSw0;->a:I

    sub-int v3, p0, v8

    invoke-static {v3, v5, p0}, Lfk0;->r(III)I

    move-result p0

    iget v3, v0, LSw0;->b:I

    sub-int v6, v3, v9

    invoke-static {v6, v5, v3}, Lfk0;->r(III)I

    move-result v3

    iget v6, v0, LSw0;->c:I

    sub-int v1, v6, v1

    invoke-static {v1, v5, v6}, Lfk0;->r(III)I

    move-result v1

    iget v0, v0, LSw0;->d:I

    sub-int v2, v0, v2

    invoke-static {v2, v5, v0}, Lfk0;->r(III)I

    move-result v0

    sget-object v2, Lcom/adapty/ui/internal/utils/InsetWrapperKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v2, p1

    if-ne p1, v4, :cond_a

    sget-object p1, Lcom/adapty/ui/AdaptyFlowInsets;->Companion:Lcom/adapty/ui/AdaptyFlowInsets$Companion;

    invoke-virtual {p1, v1, v3, p0, v0}, Lcom/adapty/ui/AdaptyFlowInsets$Companion;->of(IIII)Lcom/adapty/ui/AdaptyFlowInsets;

    move-result-object p0

    return-object p0

    :cond_a
    sget-object p1, Lcom/adapty/ui/AdaptyFlowInsets;->Companion:Lcom/adapty/ui/AdaptyFlowInsets$Companion;

    invoke-virtual {p1, p0, v3, v1, v0}, Lcom/adapty/ui/AdaptyFlowInsets$Companion;->of(IIII)Lcom/adapty/ui/AdaptyFlowInsets;

    move-result-object p0

    return-object p0
.end method

.method public static final getInsets(LXB;I)Lcom/adapty/ui/internal/utils/InsetWrapper;
    .locals 2

    check-cast p0, LfC;

    const p1, 0x5ed0ee74

    invoke-virtual {p0, p1}, LfC;->Z(I)V

    sget-object p1, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalCustomInsets:Ldv1;

    invoke-virtual {p0, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->getInsets$adapty_ui_release()Lcom/adapty/ui/AdaptyFlowInsets;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/AdaptyFlowInsets;->Unspecified:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    check-cast p1, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;

    if-nez p1, :cond_1

    sget-object p1, LXt2;->w:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lyj1;->g(LfC;)LXt2;

    move-result-object p1

    iget-object p1, p1, LXt2;->l:LSi2;

    invoke-static {p1}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->wrap(Llt2;)Lcom/adapty/ui/internal/utils/InsetWrapper$System;

    move-result-object p1

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LfC;->p(Z)V

    return-object p1
.end method

.method public static final getLocalCustomInsets()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalCustomInsets:Ldv1;

    return-object v0
.end method

.method public static final getLocalSafeAreaInsets()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalSafeAreaInsets:Ldv1;

    return-object v0
.end method

.method public static final getLocalScreenDimensions()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->LocalScreenDimensions:Ldv1;

    return-object v0
.end method

.method public static final rootBarOrCutoutInsets(Landroid/view/View;)LSw0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object p0

    if-eqz p0, :cond_0

    const/16 v0, 0x287

    iget-object p0, p0, LQt2;->a:LMt2;

    invoke-virtual {p0, v0}, LMt2;->g(I)LSw0;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final systemInsetsDelivered(LXB;I)Z
    .locals 4

    check-cast p0, LfC;

    const p1, 0x5ca37195

    invoke-virtual {p0, p1}, LfC;->Z(I)V

    sget-object p1, LXt2;->w:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lyj1;->g(LfC;)LXt2;

    move-result-object p1

    iget-object p1, p1, LXt2;->l:LSi2;

    sget-object v0, LTC;->h:LD02;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcR;

    sget-object v1, LTC;->n:LD02;

    invoke-virtual {p0, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LbJ0;

    invoke-virtual {p1, v0}, LSi2;->a(LcR;)I

    move-result v2

    const/4 v3, 0x0

    if-gtz v2, :cond_1

    invoke-virtual {p1, v0}, LSi2;->c(LcR;)I

    move-result v2

    if-gtz v2, :cond_1

    invoke-virtual {p1, v0, v1}, LSi2;->d(LcR;LbJ0;)I

    move-result v2

    if-gtz v2, :cond_1

    invoke-virtual {p1, v0, v1}, LSi2;->b(LcR;LbJ0;)I

    move-result p1

    if-lez p1, :cond_0

    goto :goto_0

    :cond_0
    move p1, v3

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    invoke-virtual {p0, v3}, LfC;->p(Z)V

    return p1
.end method

.method public static final wrap(Lcom/adapty/ui/AdaptyFlowInsets;)Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;-><init>(Lcom/adapty/ui/AdaptyFlowInsets;)V

    return-object v0
.end method

.method public static final wrap(Llt2;)Lcom/adapty/ui/internal/utils/InsetWrapper$System;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/adapty/ui/internal/utils/InsetWrapper$System;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/utils/InsetWrapper$System;-><init>(Llt2;)V

    return-object v0
.end method

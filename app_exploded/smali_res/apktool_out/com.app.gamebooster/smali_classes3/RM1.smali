.class public LRM1;
.super Landroidx/fragment/app/o;
.source "SourceFile"

# interfaces
.implements LSM1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u000e\u000fB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R(\u0010\r\u001a\u00020\u00058\u0016@\u0016X\u0096.\u00a2\u0006\u0018\n\u0004\u0008\u0006\u0010\u0007\u0012\u0004\u0008\u000c\u0010\u0004\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000b\u00a8\u0006\u0010"
    }
    d2 = {
        "LRM1;",
        "Landroidx/fragment/app/o;",
        "LSM1;",
        "<init>",
        "()V",
        "LDM1;",
        "a",
        "LDM1;",
        "getScreen",
        "()LDM1;",
        "setScreen",
        "(LDM1;)V",
        "getScreen$annotations",
        "screen",
        "PM1",
        "QM1",
        "react-native-screens_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:LDM1;

.field public final b:Ljava/util/ArrayList;

.field public c:Z

.field public d:F

.field public e:Z

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LRM1;->b:Ljava/util/ArrayList;

    const/high16 v0, -0x40800000    # -1.0f

    .line 3
    iput v0, p0, LRM1;->d:F

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, LRM1;->e:Z

    .line 5
    iput-boolean v0, p0, LRM1;->f:Z

    .line 6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    const-string v1, "Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity."

    .line 8
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>(LDM1;)V
    .locals 1

    const-string v0, "screenView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LRM1;->b:Ljava/util/ArrayList;

    const/high16 v0, -0x40800000    # -1.0f

    .line 11
    iput v0, p0, LRM1;->d:F

    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, LRM1;->e:Z

    .line 13
    iput-boolean v0, p0, LRM1;->f:Z

    .line 14
    iput-object p1, p0, LRM1;->a:LDM1;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public b()V
    .locals 3

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LRM1;->c:Z

    return-void

    :cond_0
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {p0}, LRM1;->m()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v2

    invoke-static {v1, v0, v2}, LK8;->z0(LDM1;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method

.method public getScreen()LDM1;
    .locals 1

    iget-object v0, p0, LRM1;->a:LDM1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "screen"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final h()V
    .locals 5

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v0, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v2, Lr52;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    const/16 v4, 0x9

    invoke-direct {v2, v1, v3, v4}, Lr52;-><init>(III)V

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public final i(LPM1;LSM1;)V
    .locals 6

    check-cast p2, LRM1;

    instance-of v0, p2, LaN1;

    if-eqz v0, :cond_11

    move-object v0, p2

    check-cast v0, LaN1;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_2

    if-ne v1, v3, :cond_1

    iget-boolean v1, v0, LRM1;->e:Z

    if-nez v1, :cond_0

    :goto_0
    move v1, v5

    goto :goto_1

    :cond_0
    move v1, v2

    goto :goto_1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    iget-boolean v1, v0, LRM1;->f:Z

    if-nez v1, :cond_0

    goto :goto_0

    :cond_3
    iget-boolean v1, v0, LRM1;->e:Z

    goto :goto_1

    :cond_4
    iget-boolean v1, v0, LRM1;->f:Z

    :goto_1
    if-eqz v1, :cond_11

    invoke-virtual {v0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_8

    if-eq v1, v5, :cond_7

    if-eq v1, v4, :cond_6

    if-ne v1, v3, :cond_5

    iput-boolean v5, p2, LRM1;->e:Z

    goto :goto_2

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_6
    iput-boolean v5, p2, LRM1;->f:Z

    goto :goto_2

    :cond_7
    iput-boolean v2, p2, LRM1;->e:Z

    goto :goto_2

    :cond_8
    iput-boolean v2, p2, LRM1;->f:Z

    :goto_2
    invoke-static {v0}, LLV1;->F(Landroid/view/View;)I

    move-result v1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_c

    if-eq v2, v5, :cond_b

    if-eq v2, v4, :cond_a

    if-ne v2, v3, :cond_9

    new-instance v2, Lr52;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    const/16 v3, 0x12

    invoke-direct {v2, v1, v0, v3}, Lr52;-><init>(III)V

    goto :goto_3

    :cond_9
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_a
    new-instance v2, Lr52;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    const/16 v3, 0xf

    invoke-direct {v2, v1, v0, v3}, Lr52;-><init>(III)V

    goto :goto_3

    :cond_b
    new-instance v2, Lr52;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    const/16 v3, 0x11

    invoke-direct {v2, v1, v0, v3}, Lr52;-><init>(III)V

    goto :goto_3

    :cond_c
    new-instance v2, Lr52;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    const/16 v3, 0xe

    invoke-direct {v2, v1, v0, v3}, Lr52;-><init>(III)V

    :goto_3
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {v0, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_d
    iget-object v0, p2, LRM1;->b:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LHM1;

    invoke-virtual {v3}, LHM1;->getScreenCount()I

    move-result v3

    if-lez v3, :cond_e

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_f
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_10
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_11

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LHM1;

    invoke-virtual {v1}, LHM1;->getTopScreen()LDM1;

    move-result-object v1

    if-eqz v1, :cond_10

    invoke-virtual {v1}, LDM1;->getFragmentWrapper()LSM1;

    move-result-object v1

    if-eqz v1, :cond_10

    invoke-virtual {p2, p1, v1}, LRM1;->i(LPM1;LSM1;)V

    goto :goto_5

    :cond_11
    return-void
.end method

.method public final j(FZ)V
    .locals 8

    instance-of v0, p0, LaN1;

    if-eqz v0, :cond_4

    iget v0, p0, LRM1;->d:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    const/4 v1, 0x0

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iput p1, p0, LRM1;->d:F

    cmpg-float v1, p1, v1

    if-nez v1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    cmpg-float p1, p1, v0

    if-nez p1, :cond_2

    const/4 p1, 0x2

    goto :goto_0

    :cond_2
    const/4 p1, 0x3

    :goto_0
    int-to-short v6, p1

    move-object p1, p0

    check-cast p1, LaN1;

    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    instance-of v1, v0, LWM1;

    if-eqz v1, :cond_3

    check-cast v0, LWM1;

    invoke-virtual {v0}, LWM1;->getGoingForward()Z

    move-result v0

    :goto_1
    move v5, v0

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    goto :goto_1

    :goto_2
    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {v0, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v7

    if-eqz v7, :cond_4

    move-object v1, v0

    new-instance v0, LkN1;

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    invoke-virtual {p1}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v2

    iget v3, p0, LRM1;->d:F

    move v4, p2

    invoke-direct/range {v0 .. v6}, LkN1;-><init>(IIFZZS)V

    invoke-interface {v7, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public final k(Z)V
    .locals 2

    xor-int/lit8 v0, p1, 0x1

    iput-boolean v0, p0, LRM1;->g:Z

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    move-result-object v0

    if-eqz v0, :cond_1

    instance-of v1, v0, LRM1;

    if-eqz v1, :cond_0

    check-cast v0, LRM1;

    iget-boolean v0, v0, LRM1;->g:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ln;

    const/4 v1, 0x6

    invoke-direct {v0, p1, p0, v1}, Ln;-><init>(ZLjava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    :cond_2
    const/4 v0, 0x1

    if-eqz p1, :cond_3

    sget-object p1, LPM1;->c:LPM1;

    invoke-virtual {p0, p1, p0}, LRM1;->i(LPM1;LSM1;)V

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1, v0}, LRM1;->j(FZ)V

    return-void

    :cond_3
    sget-object p1, LPM1;->d:LPM1;

    invoke-virtual {p0, p1, p0}, LRM1;->i(LPM1;LSM1;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1, v0}, LRM1;->j(FZ)V

    return-void
.end method

.method public final l()Landroid/app/Activity;
    .locals 2

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v1, v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v1, :cond_1

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    return-object v0

    :cond_1
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_3

    instance-of v1, v0, LDM1;

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, LDM1;

    invoke-virtual {v1}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    if-eqz v1, :cond_2

    return-object v1

    :cond_2
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method

.method public final m()Lcom/facebook/react/bridge/ReactContext;
    .locals 4

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Lcom/facebook/react/bridge/ReactContext;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_0
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_1
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_3

    instance-of v2, v0, LDM1;

    if-eqz v2, :cond_2

    move-object v2, v0

    check-cast v2, LDM1;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    instance-of v3, v3, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_2
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    const-string p2, "inflater"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object p1

    new-instance p2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 p3, -0x1

    invoke-direct {p2, p3, p3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance p2, LQM1;

    invoke-direct {p2, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object p1

    invoke-static {p1}, Lbv2;->J(Landroid/view/View;)V

    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-object p2

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final onDestroy()V
    .locals 5

    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, LDM1;->getContainer()LHM1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v1

    invoke-virtual {v1}, LDM1;->getFragmentWrapper()LSM1;

    move-result-object v1

    invoke-virtual {v0, v1}, LHM1;->c(LSM1;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v1, v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v1, :cond_1

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v0, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v2, Lr52;

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v3

    const/16 v4, 0x10

    invoke-direct {v2, v1, v3, v4}, Lr52;-><init>(III)V

    invoke-interface {v0, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1
    iget-object v0, p0, LRM1;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public final onResume()V
    .locals 3

    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    iget-boolean v0, p0, LRM1;->c:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LRM1;->c:Z

    invoke-virtual {p0}, LRM1;->getScreen()LDM1;

    move-result-object v0

    invoke-virtual {p0}, LRM1;->l()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {p0}, LRM1;->m()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v2

    invoke-static {v0, v1, v2}, LK8;->z0(LDM1;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_0
    return-void
.end method

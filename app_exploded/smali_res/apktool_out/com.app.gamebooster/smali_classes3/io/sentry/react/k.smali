.class public final Lio/sentry/react/k;
.super Lid0;
.source "SourceFile"


# instance fields
.field public final a:Lio/sentry/android/core/T;

.field public final b:Ljava/lang/Runnable;

.field public final c:Lio/sentry/ILogger;

.field public final d:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/T;Lio/sentry/android/core/t;Lio/sentry/ILogger;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/react/k;->d:Ljava/util/HashMap;

    iput-object p1, p0, Lio/sentry/react/k;->a:Lio/sentry/android/core/T;

    iput-object p2, p0, Lio/sentry/react/k;->b:Ljava/lang/Runnable;

    iput-object p3, p0, Lio/sentry/react/k;->c:Lio/sentry/ILogger;

    return-void
.end method


# virtual methods
.method public final onFragmentViewCreated(Landroidx/fragment/app/x;Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    const-string p4, "aN1"

    invoke-virtual {p4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    iget-object p4, p0, Lio/sentry/react/k;->c:Lio/sentry/ILogger;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "Fragment is not a ScreenStackFragment, won\'t listen for the first draw."

    new-array p3, v0, [Ljava/lang/Object;

    invoke-interface {p4, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    instance-of p1, p3, Landroid/view/ViewGroup;

    if-nez p1, :cond_1

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "Fragment view is not a ViewGroup, won\'t listen for the first draw."

    new-array p3, v0, [Ljava/lang/Object;

    invoke-interface {p4, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_1
    move-object p1, p3

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-nez v1, :cond_2

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "Fragment view has no children, won\'t listen for the first draw."

    new-array p3, v0, [Ljava/lang/Object;

    invoke-interface {p4, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    instance-of v1, v1, Lcom/facebook/react/bridge/ReactContext;

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_4

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "Screen has no id, won\'t listen for the first draw."

    new-array p3, v0, [Ljava/lang/Object;

    invoke-interface {p4, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_4
    invoke-static {p1}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    invoke-static {p1, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    if-nez p1, :cond_5

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "Screen has no event dispatcher, won\'t listen for the first draw."

    new-array p3, v0, [Ljava/lang/Object;

    invoke-interface {p4, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_5
    new-instance p4, Lio/sentry/react/j;

    check-cast p3, Landroid/view/ViewGroup;

    invoke-direct {p4, p0, p1, p2, p3}, Lio/sentry/react/j;-><init>(Lio/sentry/react/k;Lcom/facebook/react/uimanager/events/EventDispatcher;Landroidx/fragment/app/o;Landroid/view/ViewGroup;)V

    invoke-interface {p1, p4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->n(Lg20;)V

    iget-object p1, p0, Lio/sentry/react/k;->d:Ljava/util/HashMap;

    invoke-virtual {p1, p2, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_6
    :goto_0
    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "Fragment view has no ReactContext, won\'t listen for the first draw."

    new-array p3, v0, [Ljava/lang/Object;

    invoke-interface {p4, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final onFragmentViewDestroyed(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V
    .locals 2

    invoke-super {p0, p1, p2}, Lid0;->onFragmentViewDestroyed(Landroidx/fragment/app/x;Landroidx/fragment/app/o;)V

    iget-object p1, p0, Lio/sentry/react/k;->d:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/react/j;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lio/sentry/react/j;->a:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-interface {v1, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->c(Lg20;)V

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

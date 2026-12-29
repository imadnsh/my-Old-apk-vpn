.class public Lcom/swmansion/reanimated/DevMenuUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static addDevMenuOption(Lcom/facebook/react/bridge/ReactApplicationContext;LsS;)V
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, LSy1;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    check-cast p0, LSy1;

    check-cast p0, Lcom/app/gamebooster/MainApplication;

    invoke-virtual {p0}, Lcom/app/gamebooster/MainApplication;->a()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object p0

    iget-object p0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    check-cast p0, LSy1;

    check-cast p0, Lcom/app/gamebooster/MainApplication;

    iget-object p0, p0, Lcom/app/gamebooster/MainApplication;->d:LVA1;

    invoke-virtual {p0}, LUA1;->a()LnA1;

    move-result-object p0

    iget-object p0, p0, LnA1;->i:LBS;

    :goto_0
    if-eqz p0, :cond_1

    const-string v0, "Toggle slow animations (Reanimated)"

    invoke-interface {p0, v0, p1}, LBS;->e(Ljava/lang/String;LsS;)V

    return-void

    :cond_1
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "[Reanimated] DevSupportManager is not available"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    return-void
.end method

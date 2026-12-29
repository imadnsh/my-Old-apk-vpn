.class public abstract LwP;
.super LUA1;
.source "SourceFile"


# virtual methods
.method public f()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getReactPackageTurboModuleManagerDelegateBuilder()LqB1;
    .locals 1

    invoke-virtual {p0}, LwP;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, LqQ;

    invoke-direct {v0}, LqQ;-><init>()V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getUIManagerProvider()Lcom/facebook/react/bridge/UIManagerProvider;
    .locals 1

    invoke-virtual {p0}, LwP;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, LvP;

    invoke-direct {v0, p0}, LvP;-><init>(LwP;)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

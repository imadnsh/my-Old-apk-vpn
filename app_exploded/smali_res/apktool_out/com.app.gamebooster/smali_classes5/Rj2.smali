.class public final LRj2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/Lazy;
.implements Ljava/io/Serializable;


# instance fields
.field public a:Lte0;

.field public b:Ljava/lang/Object;


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LRj2;->b:Ljava/lang/Object;

    sget-object v1, LV81;->m:LV81;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LRj2;->a:Lte0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, LRj2;->b:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, p0, LRj2;->a:Lte0;

    :cond_0
    iget-object v0, p0, LRj2;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public final isInitialized()Z
    .locals 2

    iget-object v0, p0, LRj2;->b:Ljava/lang/Object;

    sget-object v1, LV81;->m:LV81;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, LRj2;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LRj2;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v0, "Lazy value not initialized yet."

    return-object v0
.end method

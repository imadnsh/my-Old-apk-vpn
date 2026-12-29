.class public interface abstract Lcom/ironsource/v5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/kd;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ironsource/kd;"
    }
.end annotation


# virtual methods
.method public abstract b(Lcom/ironsource/P8;)V
.end method

.method public abstract c()Ljava/lang/String;
.end method

.method public abstract d()Lcom/ironsource/n6;
.end method

.method public abstract i()Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end method

.method public j()Z
    .locals 1

    invoke-interface {p0}, Lcom/ironsource/v5;->k()Lcom/ironsource/P8;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    return v0
.end method

.method public abstract k()Lcom/ironsource/P8;
.end method

.method public abstract l()Lcom/ironsource/O7;
.end method

.method public m()V
    .locals 4

    invoke-interface {p0}, Lcom/ironsource/v5;->l()Lcom/ironsource/O7;

    move-result-object v0

    invoke-interface {v0, p0}, Lcom/ironsource/O7;->a(Lcom/ironsource/kd;)V

    invoke-interface {p0}, Lcom/ironsource/v5;->k()Lcom/ironsource/P8;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Lcom/ironsource/v5;->k()Lcom/ironsource/P8;

    move-result-object v0

    invoke-static {v0}, Lcom/ironsource/sdk/utils/IronSourceStorageUtils;->deleteFile(Lcom/ironsource/P8;)Z

    :cond_0
    :try_start_0
    invoke-interface {p0}, Lcom/ironsource/v5;->l()Lcom/ironsource/O7;

    move-result-object v0

    invoke-interface {p0}, Lcom/ironsource/v5;->k()Lcom/ironsource/P8;

    move-result-object v1

    invoke-interface {p0}, Lcom/ironsource/v5;->d()Lcom/ironsource/n6;

    move-result-object v2

    invoke-interface {v2}, Lcom/ironsource/n6;->value()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x5

    invoke-interface {v0, v1, v2, v3, v3}, Lcom/ironsource/O7;->a(Lcom/ironsource/P8;Ljava/lang/String;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    invoke-interface {p0}, Lcom/ironsource/v5;->i()Lkotlin/jvm/functions/Function1;

    move-result-object v1

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    new-instance v2, LjI1;

    invoke-direct {v2, v0}, LjI1;-><init>(Ljava/lang/Object;)V

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

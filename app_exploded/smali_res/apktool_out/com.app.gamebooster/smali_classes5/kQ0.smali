.class public abstract LkQ0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(LXN0;)LoQ0;
    .locals 2

    new-instance v0, LoQ0;

    move-object v1, p0

    check-cast v1, Luo2;

    invoke-interface {v1}, Luo2;->getViewModelStore()Lto2;

    move-result-object v1

    invoke-direct {v0, p0, v1}, LoQ0;-><init>(LXN0;Lto2;)V

    return-object v0
.end method

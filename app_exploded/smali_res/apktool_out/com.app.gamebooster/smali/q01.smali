.class public abstract Lq01;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b()V
.end method

.method public final start()V
    .locals 2

    invoke-virtual {p0}, Lq01;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Recovering missing push subscription ID in the config model store."

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0}, Lq01;->b()V

    :cond_0
    return-void
.end method

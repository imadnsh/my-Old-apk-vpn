.class public final LuB2;
.super LA;
.source "SourceFile"


# instance fields
.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/util/Map;


# direct methods
.method public constructor <init>(LGL1;Lql0;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 0

    iput-object p3, p0, LuB2;->c:Landroid/app/Activity;

    iput-object p4, p0, LuB2;->d:Ljava/lang/String;

    iput-object p5, p0, LuB2;->e:Ljava/lang/String;

    iput-object p6, p0, LuB2;->f:Ljava/util/Map;

    const/16 p1, 0xb

    invoke-direct {p0, p2, p1}, LA;-><init>(Ljava/lang/Object;I)V

    return-void
.end method


# virtual methods
.method public final onAffordanceEnded()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "HPOA service should not be called in service based HSDP."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onAffordanceStarted()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "HPOA service should not be called in service based HSDP."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onDeepLinkStarted()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "HSDP Activity should not be started in service based HSDP."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onError(Landroid/os/Bundle;)V
    .locals 7

    new-instance v0, LMu;

    const/4 v1, 0x5

    const/4 v6, 0x0

    iget-object v2, p0, LuB2;->c:Landroid/app/Activity;

    iget-object v3, p0, LuB2;->d:Ljava/lang/String;

    iget-object v4, p0, LuB2;->e:Ljava/lang/String;

    iget-object v5, p0, LuB2;->f:Ljava/util/Map;

    invoke-direct/range {v0 .. v6}, LMu;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    invoke-virtual {v2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    invoke-super {p0, p1}, LA;->onError(Landroid/os/Bundle;)V

    return-void
.end method

.class public final LwL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LtL1;
.implements LHL1;


# instance fields
.field public final synthetic a:LuL1;

.field public b:LZN0;

.field public c:LFL1;


# direct methods
.method public constructor <init>(LuL1;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LwL1;->a:LuL1;

    const-string v0, "androidx.savedstate.SavedStateRegistry"

    invoke-virtual {p1, v0}, LuL1;->e(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Landroid/os/Bundle;

    if-eqz v2, :cond_0

    check-cast v1, Landroid/os/Bundle;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    iget-object v2, p0, LwL1;->c:LFL1;

    if-nez v2, :cond_1

    new-instance v2, LGL1;

    new-instance v3, LfG;

    const/16 v4, 0x1d

    invoke-direct {v3, p0, v4}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v2, p0, v3}, LGL1;-><init>(LHL1;LfG;)V

    new-instance v3, LFL1;

    invoke-direct {v3, v2}, LFL1;-><init>(LGL1;)V

    iput-object v3, p0, LwL1;->c:LFL1;

    invoke-virtual {v3, v1}, LFL1;->a(Landroid/os/Bundle;)V

    :cond_1
    new-instance v1, LfG;

    const/16 v2, 0x1b

    invoke-direct {v1, p0, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0, v1}, LuL1;->a(Ljava/lang/String;Lte0;)LsL1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lte0;)LsL1;
    .locals 1

    iget-object v0, p0, LwL1;->a:LuL1;

    invoke-virtual {v0, p1, p2}, LuL1;->a(Ljava/lang/String;Lte0;)LsL1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LwL1;->a:LuL1;

    invoke-virtual {v0, p1}, LuL1;->c(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final d()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LwL1;->a:LuL1;

    invoke-virtual {v0}, LuL1;->d()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LwL1;->a:LuL1;

    invoke-virtual {v0, p1}, LuL1;->e(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getLifecycle()LHN0;
    .locals 2

    iget-object v0, p0, LwL1;->b:LZN0;

    if-nez v0, :cond_0

    new-instance v0, LZN0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    iput-object v0, p0, LwL1;->b:LZN0;

    :cond_0
    return-object v0
.end method

.method public final getSavedStateRegistry()LEL1;
    .locals 3

    iget-object v0, p0, LwL1;->c:LFL1;

    if-nez v0, :cond_0

    new-instance v0, LGL1;

    new-instance v1, LfG;

    const/16 v2, 0x1d

    invoke-direct {v1, p0, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, p0, v1}, LGL1;-><init>(LHL1;LfG;)V

    new-instance v1, LFL1;

    invoke-direct {v1, v0}, LFL1;-><init>(LGL1;)V

    iput-object v1, p0, LwL1;->c:LFL1;

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LFL1;->a(Landroid/os/Bundle;)V

    move-object v0, v1

    :cond_0
    iget-object v0, v0, LFL1;->b:LEL1;

    return-object v0
.end method

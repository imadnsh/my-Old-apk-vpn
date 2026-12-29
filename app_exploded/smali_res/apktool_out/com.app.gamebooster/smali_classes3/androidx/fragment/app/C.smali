.class public final Landroidx/fragment/app/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxj0;
.implements LHL1;
.implements Luo2;


# instance fields
.field public final a:Landroidx/fragment/app/o;

.field public final b:Lto2;

.field public final c:Landroidx/fragment/app/j;

.field public d:Lro2;

.field public e:LZN0;

.field public f:LFL1;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;Lto2;Landroidx/fragment/app/j;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/fragment/app/C;->e:LZN0;

    iput-object v0, p0, Landroidx/fragment/app/C;->f:LFL1;

    iput-object p1, p0, Landroidx/fragment/app/C;->a:Landroidx/fragment/app/o;

    iput-object p2, p0, Landroidx/fragment/app/C;->b:Lto2;

    iput-object p3, p0, Landroidx/fragment/app/C;->c:Landroidx/fragment/app/j;

    return-void
.end method


# virtual methods
.method public final a(LEN0;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/C;->e:LZN0;

    invoke-virtual {v0, p1}, LZN0;->e(LEN0;)V

    return-void
.end method

.method public final b()V
    .locals 3

    iget-object v0, p0, Landroidx/fragment/app/C;->e:LZN0;

    if-nez v0, :cond_0

    new-instance v0, LZN0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    iput-object v0, p0, Landroidx/fragment/app/C;->e:LZN0;

    new-instance v0, LGL1;

    new-instance v1, LfG;

    const/16 v2, 0x1d

    invoke-direct {v1, p0, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, p0, v1}, LGL1;-><init>(LHL1;LfG;)V

    new-instance v1, LFL1;

    invoke-direct {v1, v0}, LFL1;-><init>(LGL1;)V

    iput-object v1, p0, Landroidx/fragment/app/C;->f:LFL1;

    invoke-virtual {v0}, LGL1;->c()V

    iget-object v0, p0, Landroidx/fragment/app/C;->c:Landroidx/fragment/app/j;

    invoke-virtual {v0}, Landroidx/fragment/app/j;->run()V

    :cond_0
    return-void
.end method

.method public final getDefaultViewModelCreationExtras()LtH;
    .locals 5

    iget-object v0, p0, Landroidx/fragment/app/C;->a:Landroidx/fragment/app/o;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    :goto_0
    instance-of v2, v1, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_1

    instance-of v2, v1, Landroid/app/Application;

    if-eqz v2, :cond_0

    check-cast v1, Landroid/app/Application;

    goto :goto_1

    :cond_0
    check-cast v1, Landroid/content/ContextWrapper;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_1
    new-instance v2, Lk31;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lk31;-><init>(I)V

    iget-object v3, v2, LtH;->a:Ljava/util/LinkedHashMap;

    if-eqz v1, :cond_2

    sget-object v4, Lqo2;->d:LQc1;

    invoke-interface {v3, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    sget-object v1, Lrh0;->j:La91;

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lrh0;->k:Le91;

    invoke-interface {v3, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_3

    sget-object v1, Lrh0;->l:Lf91;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-object v2
.end method

.method public final getDefaultViewModelProviderFactory()Lro2;
    .locals 4

    iget-object v0, p0, Landroidx/fragment/app/C;->a:Landroidx/fragment/app/o;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getDefaultViewModelProviderFactory()Lro2;

    move-result-object v1

    iget-object v2, v0, Landroidx/fragment/app/o;->mDefaultFactory:Lro2;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    iput-object v1, p0, Landroidx/fragment/app/C;->d:Lro2;

    return-object v1

    :cond_0
    iget-object v1, p0, Landroidx/fragment/app/C;->d:Lro2;

    if-nez v1, :cond_3

    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    :goto_0
    instance-of v2, v1, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_2

    instance-of v2, v1, Landroid/app/Application;

    if-eqz v2, :cond_1

    check-cast v1, Landroid/app/Application;

    goto :goto_1

    :cond_1
    check-cast v1, Landroid/content/ContextWrapper;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_1
    new-instance v2, LIL1;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LIL1;-><init>(Landroid/app/Application;LHL1;Landroid/os/Bundle;)V

    iput-object v2, p0, Landroidx/fragment/app/C;->d:Lro2;

    :cond_3
    iget-object v0, p0, Landroidx/fragment/app/C;->d:Lro2;

    return-object v0
.end method

.method public final getLifecycle()LHN0;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/C;->b()V

    iget-object v0, p0, Landroidx/fragment/app/C;->e:LZN0;

    return-object v0
.end method

.method public final getSavedStateRegistry()LEL1;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/C;->b()V

    iget-object v0, p0, Landroidx/fragment/app/C;->f:LFL1;

    iget-object v0, v0, LFL1;->b:LEL1;

    return-object v0
.end method

.method public final getViewModelStore()Lto2;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/C;->b()V

    iget-object v0, p0, Landroidx/fragment/app/C;->b:Lto2;

    return-object v0
.end method

.class public final Landroidx/fragment/app/k;
.super LXc0;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/k;->a:Landroidx/fragment/app/o;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, Landroidx/fragment/app/k;->a:Landroidx/fragment/app/o;

    iget-object v1, v0, Landroidx/fragment/app/o;->mSavedStateRegistryController:LFL1;

    iget-object v1, v1, LFL1;->a:LGL1;

    invoke-virtual {v1}, LGL1;->c()V

    invoke-static {v0}, Lrh0;->t(LHL1;)V

    iget-object v1, v0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    if-eqz v1, :cond_0

    const-string v2, "registryState"

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v0, v0, Landroidx/fragment/app/o;->mSavedStateRegistryController:LFL1;

    invoke-virtual {v0, v1}, LFL1;->a(Landroid/os/Bundle;)V

    return-void
.end method

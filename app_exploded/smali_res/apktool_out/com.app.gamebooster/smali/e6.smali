.class public final Le6;
.super Lrd0;
.source "SourceFile"


# instance fields
.field public final a:LlZ1;

.field public final b:I

.field public final c:Z


# direct methods
.method public constructor <init>(LlZ1;IZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le6;->a:LlZ1;

    iput p2, p0, Le6;->b:I

    iput-boolean p3, p0, Le6;->c:Z

    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/x;LY81;)V
    .locals 3

    const-string v0, "executor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Landroidx/fragment/app/a;

    invoke-direct {p2, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    const/4 p1, 0x1

    iput-boolean p1, p2, Lxd0;->p:Z

    iget-boolean v0, p0, Le6;->c:Z

    iget-object v1, p0, Le6;->a:LlZ1;

    if-eqz v0, :cond_1

    iget-object v0, v1, LlZ1;->a:LgZ1;

    invoke-virtual {v0}, LgZ1;->getScreenKey()Ljava/lang/String;

    move-result-object v0

    iget-boolean v2, p2, Lxd0;->h:Z

    if-eqz v2, :cond_0

    iput-boolean p1, p2, Lxd0;->g:Z

    iput-object v0, p2, Lxd0;->i:Ljava/lang/String;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This FragmentTransaction is not allowed to be added to the back stack."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget v0, p0, Le6;->b:I

    const/4 v2, 0x0

    invoke-virtual {p2, v0, v1, v2, p1}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    invoke-virtual {p2, v1}, Landroidx/fragment/app/a;->l(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    invoke-virtual {p2, p1, p1}, Landroidx/fragment/app/a;->h(ZZ)I

    return-void
.end method

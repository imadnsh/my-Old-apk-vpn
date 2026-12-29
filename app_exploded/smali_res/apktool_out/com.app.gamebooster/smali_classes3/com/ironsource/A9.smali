.class public final Lcom/ironsource/A9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/bf;

.field private final b:Ljava/lang/Runnable;

.field private final c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field private final e:Lcom/ironsource/Wf;

.field private final f:Lcom/ironsource/B9;

.field private final g:Landroid/content/Context;

.field private h:Lcom/ironsource/Wf$a;

.field private i:Lcom/ironsource/environment/NetworkStateReceiver;

.field private j:Z

.field private k:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ironsource/bf;Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/Wf;Lcom/ironsource/B9;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ironsource/bf;",
            "Ljava/lang/Runnable;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/ironsource/Wf;",
            "Lcom/ironsource/B9;",
            ")V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attempt"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onSucceeded"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onExhausted"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "taskScheduler"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "policy"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/ironsource/A9;->a:Lcom/ironsource/bf;

    .line 3
    iput-object p3, p0, Lcom/ironsource/A9;->b:Ljava/lang/Runnable;

    .line 4
    iput-object p4, p0, Lcom/ironsource/A9;->c:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p5, p0, Lcom/ironsource/A9;->d:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-object p6, p0, Lcom/ironsource/A9;->e:Lcom/ironsource/Wf;

    .line 7
    iput-object p7, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/A9;->g:Landroid/content/Context;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/ironsource/bf;Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/Wf;Lcom/ironsource/B9;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_0

    .line 9
    new-instance v0, Lcom/ironsource/B9;

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/ironsource/B9;-><init>(IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object p8, v0

    :goto_0
    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_0
    move-object p8, p7

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {p1 .. p8}, Lcom/ironsource/A9;-><init>(Landroid/content/Context;Lcom/ironsource/bf;Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/Wf;Lcom/ironsource/B9;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/A9;Z)V
    .locals 1

    .line 17
    iget-boolean v0, p0, Lcom/ironsource/A9;->j:Z

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Lcom/ironsource/A9;->j:Z

    .line 19
    invoke-direct {p0}, Lcom/ironsource/A9;->f()V

    .line 20
    iget-object p1, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    invoke-virtual {p1}, Lcom/ironsource/B9;->e()V

    .line 21
    iget-object p1, p0, Lcom/ironsource/A9;->a:Lcom/ironsource/bf;

    invoke-interface {p1}, Lcom/ironsource/bf;->e()V

    .line 22
    iget-object p0, p0, Lcom/ironsource/A9;->b:Ljava/lang/Runnable;

    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    :cond_1
    :goto_0
    return-void
.end method

.method private final a(Z)V
    .locals 3

    .line 16
    iget-object v0, p0, Lcom/ironsource/A9;->a:Lcom/ironsource/bf;

    new-instance v1, Ln;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Ln;-><init>(Ljava/lang/Object;ZI)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/A9;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/A9;->a(Lcom/ironsource/A9;Z)V

    return-void
.end method

.method private final c()V
    .locals 1

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ironsource/A9;->k:Z

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/ironsource/A9;->j:Z

    .line 4
    iget-object v0, p0, Lcom/ironsource/A9;->h:Lcom/ironsource/Wf$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    :cond_0
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ironsource/A9;->h:Lcom/ironsource/Wf$a;

    .line 6
    invoke-direct {p0}, Lcom/ironsource/A9;->f()V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/A9;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ironsource/A9;->a(Z)V

    return-void
.end method

.method private final f()V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/A9;->i:Lcom/ironsource/environment/NetworkStateReceiver;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/A9;->a:Lcom/ironsource/bf;

    iget-object v2, p0, Lcom/ironsource/A9;->g:Landroid/content/Context;

    const-string v3, "appContext"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v2, v0}, Lcom/ironsource/bf;->a(Landroid/content/Context;Lcom/ironsource/environment/NetworkStateReceiver;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ironsource/A9;->i:Lcom/ironsource/environment/NetworkStateReceiver;

    :cond_0
    return-void
.end method

.method private final g()V
    .locals 4

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ironsource/A9;->j:Z

    iget-object v0, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    const-string v1, "noInternetConnection"

    invoke-virtual {v0, v1}, Lcom/ironsource/B9;->a(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/A9;->a:Lcom/ironsource/bf;

    iget-object v1, p0, Lcom/ironsource/A9;->g:Landroid/content/Context;

    const-string v2, "appContext"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lm;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lm;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1, v2}, Lcom/ironsource/bf;->a(Landroid/content/Context;Lcom/ironsource/Yc;)Lcom/ironsource/environment/NetworkStateReceiver;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/A9;->i:Lcom/ironsource/environment/NetworkStateReceiver;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ironsource/A9;->j:Z

    iget-object v0, p0, Lcom/ironsource/A9;->b:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    invoke-virtual {v0}, Lcom/ironsource/B9;->c()I

    move-result v0

    return v0
.end method

.method public final a(Lcom/ironsource/He;)V
    .locals 1
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-boolean v0, p0, Lcom/ironsource/A9;->k:Z

    if-eqz v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/ironsource/A9;->c()V

    .line 4
    iget-object v0, p0, Lcom/ironsource/A9;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final a(Lcom/ironsource/Je;)V
    .locals 4
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-boolean v0, p0, Lcom/ironsource/A9;->k:Z

    if-eqz v0, :cond_0

    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    invoke-virtual {v0, p1}, Lcom/ironsource/B9;->a(Lcom/ironsource/Je;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 7
    invoke-direct {p0}, Lcom/ironsource/A9;->c()V

    .line 8
    iget-object v0, p0, Lcom/ironsource/A9;->d:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    invoke-virtual {v0, p1}, Lcom/ironsource/B9;->b(Lcom/ironsource/Je;)Lcom/ironsource/ie;

    move-result-object v0

    .line 10
    instance-of v1, v0, Lcom/ironsource/ie$b;

    if-eqz v1, :cond_2

    .line 11
    iget-object p1, p0, Lcom/ironsource/A9;->e:Lcom/ironsource/Wf;

    iget-object v1, p0, Lcom/ironsource/A9;->b:Ljava/lang/Runnable;

    check-cast v0, Lcom/ironsource/ie$b;

    invoke-virtual {v0}, Lcom/ironsource/ie$b;->b()J

    move-result-wide v2

    invoke-interface {p1, v1, v2, v3}, Lcom/ironsource/Wf;->b(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/A9;->h:Lcom/ironsource/Wf$a;

    return-void

    .line 12
    :cond_2
    sget-object v1, Lcom/ironsource/ie$a;->a:Lcom/ironsource/ie$a;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 13
    invoke-direct {p0}, Lcom/ironsource/A9;->c()V

    .line 14
    iget-object v0, p0, Lcom/ironsource/A9;->d:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 15
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final b()Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    invoke-virtual {v0}, Lcom/ironsource/B9;->d()Z

    move-result v0

    return v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/A9;->f:Lcom/ironsource/B9;

    invoke-virtual {v0}, Lcom/ironsource/B9;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e()V
    .locals 3
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    iget-object v0, p0, Lcom/ironsource/A9;->a:Lcom/ironsource/bf;

    iget-object v1, p0, Lcom/ironsource/A9;->g:Landroid/content/Context;

    const-string v2, "appContext"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->b(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ironsource/A9;->b:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/ironsource/A9;->g()V

    return-void
.end method

.class public final LO9;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Loa;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;

.field public final synthetic j:LQ9;

.field public final synthetic k:LXM0;


# direct methods
.method public constructor <init>(Loa;Lkotlin/jvm/functions/Function1;LQ9;LXM0;LyF;)V
    .locals 0

    iput-object p1, p0, LO9;->h:Loa;

    iput-object p2, p0, LO9;->i:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LO9;->j:LQ9;

    iput-object p4, p0, LO9;->k:LXM0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LO9;

    iget-object v3, p0, LO9;->j:LQ9;

    iget-object v4, p0, LO9;->k:LXM0;

    iget-object v1, p0, LO9;->h:Loa;

    iget-object v2, p0, LO9;->i:Lkotlin/jvm/functions/Function1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LO9;-><init>(Loa;Lkotlin/jvm/functions/Function1;LQ9;LXM0;LyF;)V

    iput-object p1, v0, LO9;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LO9;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LO9;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LO9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LO9;->f:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, p0, LO9;->j:LQ9;

    if-eqz v1, :cond_1

    if-eq v1, v3, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LO9;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    sget-object v1, LbN0;->a:LaN0;

    iget-object v5, p0, LO9;->h:Loa;

    iget-object v6, v5, Loa;->a:Landroid/view/View;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LHw0;

    invoke-direct {v1, v6}, LHw0;-><init>(Landroid/view/View;)V

    new-instance v6, LfN0;

    iget-object v7, v5, Loa;->a:Landroid/view/View;

    new-instance v8, LN9;

    iget-object v9, p0, LO9;->k:LXM0;

    invoke-direct {v8, v9}, LN9;-><init>(LXM0;)V

    invoke-direct {v6, v7, v8, v1}, LfN0;-><init>(Landroid/view/View;LN9;LHw0;)V

    sget-boolean v7, LP12;->a:Z

    if-eqz v7, :cond_2

    new-instance v7, LM9;

    invoke-direct {v7, v4, v1, v2}, LM9;-><init>(LQ9;LHw0;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v2, v2, v7, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_2
    iget-object p1, p0, LO9;->i:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_3

    invoke-interface {p1, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iput-object v6, v4, LQ9;->c:LfN0;

    :try_start_1
    iput v3, p0, LO9;->f:I

    invoke-virtual {v5, v6, p0}, Loa;->a(LfN0;LAF;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v0

    :goto_0
    iput-object v2, v4, LQ9;->c:LfN0;

    throw p1
.end method

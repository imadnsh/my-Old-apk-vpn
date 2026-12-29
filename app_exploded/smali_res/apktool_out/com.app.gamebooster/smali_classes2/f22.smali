.class public final Lf22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final a:LA90;

.field public final b:LP32;


# direct methods
.method public constructor <init>(LA90;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf22;->a:LA90;

    check-cast p2, LP32;

    iput-object p2, p0, Lf22;->b:LP32;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Le22;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Le22;

    iget v1, v0, Le22;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Le22;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Le22;

    invoke-direct {v0, p0, p1}, Le22;-><init>(Lf22;LAF;)V

    :goto_0
    iget-object p1, v0, Le22;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Le22;->j:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Le22;->g:LXK1;

    iget-object v5, v0, Le22;->f:Lf22;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v2, LXK1;

    iget-object p1, p0, Lf22;->a:LA90;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v6

    invoke-direct {v2, p1, v6}, LXK1;-><init>(LA90;LHG;)V

    :try_start_1
    iget-object p1, p0, Lf22;->b:LP32;

    iput-object p0, v0, Le22;->f:Lf22;

    iput-object v2, v0, Le22;->g:LXK1;

    iput v5, v0, Le22;->j:I

    invoke-interface {p1, v2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v5, p0

    :goto_1
    invoke-virtual {v2}, LAF;->releaseIntercepted()V

    iget-object p1, v5, Lf22;->a:LA90;

    instance-of v2, p1, Lf22;

    if-eqz v2, :cond_5

    check-cast p1, Lf22;

    const/4 v2, 0x0

    iput-object v2, v0, Le22;->f:Lf22;

    iput-object v2, v0, Le22;->g:LXK1;

    iput v4, v0, Le22;->j:I

    invoke-virtual {p1, v0}, Lf22;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object v3

    :goto_3
    invoke-virtual {v2}, LAF;->releaseIntercepted()V

    throw p1
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lf22;->a:LA90;

    invoke-interface {v0, p1, p2}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

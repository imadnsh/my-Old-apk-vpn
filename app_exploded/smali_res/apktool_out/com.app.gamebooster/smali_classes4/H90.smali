.class public final LH90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final synthetic a:Ly90;

.field public final synthetic b:LP32;


# direct methods
.method public constructor <init>(Ly90;LHe0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH90;->a:Ly90;

    check-cast p2, LP32;

    iput-object p2, p0, LH90;->b:LP32;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, LG90;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LG90;

    iget v1, v0, LG90;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LG90;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LG90;

    invoke-direct {v0, p0, p2}, LG90;-><init>(LH90;LyF;)V

    :goto_0
    iget-object p2, v0, LG90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LG90;->g:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LG90;->i:Ljava/lang/Object;

    check-cast p1, LXK1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LG90;->i:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_6

    :cond_3
    iget-object p1, v0, LG90;->j:LA90;

    iget-object v2, v0, LG90;->i:Ljava/lang/Object;

    check-cast v2, LH90;

    :try_start_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_2
    iget-object p2, p0, LH90;->a:Ly90;

    iput-object p0, v0, LG90;->i:Ljava/lang/Object;

    iput-object p1, v0, LG90;->j:LA90;

    iput v5, v0, LG90;->g:I

    invoke-interface {p2, p1, v0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-ne p2, v1, :cond_5

    goto :goto_5

    :cond_5
    move-object v2, p0

    :goto_1
    new-instance p2, LXK1;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v4

    invoke-direct {p2, p1, v4}, LXK1;-><init>(LA90;LHG;)V

    :try_start_3
    iget-object p1, v2, LH90;->b:LP32;

    iput-object p2, v0, LG90;->i:Ljava/lang/Object;

    iput-object v6, v0, LG90;->j:LA90;

    iput v3, v0, LG90;->g:I

    invoke-interface {p1, p2, v6, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-ne p1, v1, :cond_6

    goto :goto_5

    :cond_6
    move-object p1, p2

    :goto_2
    invoke-virtual {p1}, LAF;->releaseIntercepted()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_2
    move-exception p1

    move-object v7, p2

    move-object p2, p1

    move-object p1, v7

    :goto_3
    invoke-virtual {p1}, LAF;->releaseIntercepted()V

    throw p2

    :catchall_3
    move-exception p1

    move-object v2, p0

    :goto_4
    new-instance p2, Lsa2;

    invoke-direct {p2, p1}, Lsa2;-><init>(Ljava/lang/Throwable;)V

    iget-object v2, v2, LH90;->b:LP32;

    iput-object p1, v0, LG90;->i:Ljava/lang/Object;

    iput-object v6, v0, LG90;->j:LA90;

    iput v4, v0, LG90;->g:I

    invoke-static {p2, v2, p1, v0}, LZI;->e(Lsa2;LHe0;Ljava/lang/Throwable;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    :goto_5
    return-object v1

    :cond_7
    :goto_6
    throw p1
.end method

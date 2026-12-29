.class public final LfK;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LfK;->a:I

    iput-object p1, p0, LfK;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LfK;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    check-cast p1, LP32;

    iput-object p1, p0, LfK;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LfK;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LfK;->b:Ljava/lang/Object;

    check-cast v0, [Ly90;

    new-instance v1, LHu2;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LHu2;-><init>(Ljava/lang/Object;I)V

    new-instance v2, LJg0;

    const/4 v3, 0x0

    const/4 v4, 0x3

    invoke-direct {v2, v4, v3}, LJg0;-><init>(ILyF;)V

    invoke-static {p2, p1, v1, v2, v0}, LYI;->e(LyF;LA90;Lte0;LHe0;[Ly90;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    return-object p1

    :pswitch_0
    instance-of v0, p2, LA0;

    if-eqz v0, :cond_1

    move-object v0, p2

    check-cast v0, LA0;

    iget v1, v0, LA0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_1

    sub-int/2addr v1, v2

    iput v1, v0, LA0;->i:I

    goto :goto_1

    :cond_1
    new-instance v0, LA0;

    invoke-direct {v0, p0, p2}, LA0;-><init>(LfK;LyF;)V

    :goto_1
    iget-object p2, v0, LA0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LA0;->i:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-ne v2, v4, :cond_2

    iget-object p1, v0, LA0;->f:LXK1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p2

    goto :goto_6

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LXK1;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v2

    invoke-direct {p2, p1, v2}, LXK1;-><init>(LA90;LHG;)V

    :try_start_1
    iput-object p2, v0, LA0;->f:LXK1;

    iput v4, v0, LA0;->i:I

    iget-object p1, p0, LfK;->b:Ljava/lang/Object;

    check-cast p1, LP32;

    invoke-interface {p1, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, v3

    :goto_2
    if-ne p1, v1, :cond_5

    goto :goto_4

    :cond_5
    move-object p1, p2

    :goto_3
    invoke-virtual {p1}, LAF;->releaseIntercepted()V

    move-object v1, v3

    :goto_4
    return-object v1

    :goto_5
    move-object v5, p2

    move-object p2, p1

    move-object p1, v5

    goto :goto_6

    :catchall_1
    move-exception p1

    goto :goto_5

    :goto_6
    invoke-virtual {p1}, LAF;->releaseIntercepted()V

    throw p2

    :pswitch_1
    iget-object v0, p0, LfK;->b:Ljava/lang/Object;

    invoke-interface {p1, v0, p2}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_6

    goto :goto_7

    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    :goto_7
    return-object p1

    :pswitch_2
    iget-object v0, p0, LfK;->b:Ljava/lang/Object;

    check-cast v0, LJ90;

    new-instance v1, LeK;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LeK;-><init>(LA90;I)V

    invoke-virtual {v0, v1, p2}, LJ90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_7

    goto :goto_8

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    :goto_8
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

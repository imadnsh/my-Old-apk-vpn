.class public final Lfu2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LVD1;

.field public final synthetic h:Landroid/view/View;


# direct methods
.method public constructor <init>(LVD1;Landroid/view/View;LyF;)V
    .locals 0

    iput-object p1, p0, Lfu2;->g:LVD1;

    iput-object p2, p0, Lfu2;->h:Landroid/view/View;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lfu2;

    iget-object v0, p0, Lfu2;->g:LVD1;

    iget-object v1, p0, Lfu2;->h:Landroid/view/View;

    invoke-direct {p1, v0, v1, p2}, Lfu2;-><init>(LVD1;Landroid/view/View;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lfu2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lfu2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lfu2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lfu2;->f:I

    const v2, 0x7f0a0067

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    const/4 v5, 0x0

    iget-object v6, p0, Lfu2;->g:LVD1;

    iget-object v7, p0, Lfu2;->h:Landroid/view/View;

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iput v4, p0, Lfu2;->f:I

    iget-object p1, v6, LVD1;->v:Lg02;

    new-instance v1, LQD1;

    const/4 v4, 0x2

    invoke-direct {v1, v4, v5}, LP32;-><init>(ILyF;)V

    invoke-static {p1, v1, p0}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v3

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    invoke-static {v7}, Lmu2;->b(Landroid/view/View;)LFC;

    move-result-object p1

    if-ne p1, v6, :cond_4

    invoke-virtual {v7, v2, v5}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_4
    return-object v3

    :goto_2
    invoke-static {v7}, Lmu2;->b(Landroid/view/View;)LFC;

    move-result-object v0

    if-ne v0, v6, :cond_5

    invoke-virtual {v7, v2, v5}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_5
    throw p1
.end method

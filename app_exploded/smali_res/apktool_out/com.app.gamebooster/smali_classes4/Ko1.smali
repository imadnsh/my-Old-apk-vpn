.class public final LKo1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:LNo1;

.field public h:I

.field public final synthetic i:LNo1;

.field public final synthetic j:LP32;


# direct methods
.method public constructor <init>(LNo1;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LKo1;->i:LNo1;

    check-cast p2, LP32;

    iput-object p2, p0, LKo1;->j:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LKo1;

    iget-object v0, p0, LKo1;->i:LNo1;

    iget-object v1, p0, LKo1;->j:LP32;

    invoke-direct {p1, v0, v1, p2}, LKo1;-><init>(LNo1;Lkotlin/jvm/functions/Function2;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKo1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKo1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKo1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LKo1;->h:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LKo1;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_2
    iget-object v1, p0, LKo1;->g:LNo1;

    iget-object v4, p0, LKo1;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v4

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, LKo1;->i:LNo1;

    iget-object p1, v1, LNo1;->e:Lj41;

    iput-object p1, p0, LKo1;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v1, p0, LKo1;->g:LNo1;

    iput v4, p0, LKo1;->h:I

    invoke-virtual {p1, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_4

    goto :goto_3

    :cond_4
    :goto_0
    :try_start_1
    iget-object v4, v1, LNo1;->f:Landroid/view/textclassifier/TextClassifier;

    if-eqz v4, :cond_5

    invoke-static {v4}, LFo1;->A(Landroid/view/textclassifier/TextClassifier;)Z

    move-result v6

    if-eqz v6, :cond_7

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v1, p1

    move-object p1, v0

    goto :goto_4

    :cond_5
    :goto_1
    new-instance v4, LJo1;

    invoke-direct {v4, v1, v5}, LJo1;-><init>(LNo1;LyF;)V

    iput-object p1, p0, LKo1;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v5, p0, LKo1;->g:LNo1;

    iput v3, p0, LKo1;->h:I

    const-wide/16 v6, 0x12c

    invoke-static {v6, v7, v4, p0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v0, :cond_6

    goto :goto_3

    :cond_6
    move-object v8, v1

    move-object v1, p1

    move-object p1, v8

    :goto_2
    :try_start_2
    move-object v4, p1

    check-cast v4, Landroid/view/textclassifier/TextClassifier;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object p1, v1

    :cond_7
    check-cast p1, Lj41;

    invoke-virtual {p1, v5}, Lj41;->g(Ljava/lang/Object;)V

    new-instance p1, LIo1;

    iget-object v1, p0, LKo1;->j:LP32;

    invoke-direct {p1, v4, v1, v5}, LIo1;-><init>(Landroid/view/textclassifier/TextClassifier;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object v5, p0, LKo1;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v5, p0, LKo1;->g:LNo1;

    iput v2, p0, LKo1;->h:I

    const-wide/16 v1, 0xc8

    invoke-static {v1, v2, p1, p0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    :goto_3
    return-object v0

    :cond_8
    return-object p1

    :goto_4
    check-cast v1, Lj41;

    invoke-virtual {v1, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

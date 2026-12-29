.class public final LWG;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LcB0;

.field public g:I

.field public final synthetic h:LcB0;

.field public final synthetic i:Landroidx/work/CoroutineWorker;


# direct methods
.method public constructor <init>(LcB0;Landroidx/work/CoroutineWorker;LyF;)V
    .locals 0

    iput-object p1, p0, LWG;->h:LcB0;

    iput-object p2, p0, LWG;->i:Landroidx/work/CoroutineWorker;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LWG;

    iget-object v0, p0, LWG;->h:LcB0;

    iget-object v1, p0, LWG;->i:Landroidx/work/CoroutineWorker;

    invoke-direct {p1, v0, v1, p2}, LWG;-><init>(LcB0;Landroidx/work/CoroutineWorker;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWG;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWG;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWG;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LWG;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LWG;->f:LcB0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LWG;->h:LcB0;

    iput-object p1, p0, LWG;->f:LcB0;

    iput v2, p0, LWG;->g:I

    iget-object v1, p0, LWG;->i:Landroidx/work/CoroutineWorker;

    invoke-virtual {v1, p0}, Landroidx/work/CoroutineWorker;->getForegroundInfo(LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    :goto_0
    iget-object v0, v0, LcB0;->a:LnS1;

    invoke-virtual {v0, p1}, LnS1;->h(Ljava/lang/Object;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

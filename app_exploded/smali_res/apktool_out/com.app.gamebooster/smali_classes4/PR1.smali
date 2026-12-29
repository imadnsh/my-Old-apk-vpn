.class public final LPR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Landroidx/glance/session/SessionWorker;


# direct methods
.method public constructor <init>(Landroidx/glance/session/SessionWorker;LyF;)V
    .locals 0

    iput-object p1, p0, LPR1;->h:Landroidx/glance/session/SessionWorker;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LPR1;

    iget-object v1, p0, LPR1;->h:Landroidx/glance/session/SessionWorker;

    invoke-direct {v0, v1, p2}, LPR1;-><init>(Landroidx/glance/session/SessionWorker;LyF;)V

    iput-object p1, v0, LPR1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LOb2;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LPR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LPR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LPR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LPR1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LPR1;->g:Ljava/lang/Object;

    check-cast p1, LOb2;

    iget-object v1, p0, LPR1;->h:Landroidx/glance/session/SessionWorker;

    invoke-virtual {v1}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    new-instance v4, LKR1;

    const/4 v5, 0x0

    invoke-direct {v4, v5, p1, v1}, LKR1;-><init>(LyF;LOb2;Landroidx/glance/session/SessionWorker;)V

    new-instance v6, LOR1;

    invoke-direct {v6, v5, p1, v1}, LOR1;-><init>(LyF;LOb2;Landroidx/glance/session/SessionWorker;)V

    iput v2, p0, LPR1;->f:I

    new-instance p1, LTq0;

    invoke-direct {p1, v3, v6, v4, v5}, LTq0;-><init>(Landroid/content/Context;LOR1;LKR1;LyF;)V

    invoke-static {p1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method

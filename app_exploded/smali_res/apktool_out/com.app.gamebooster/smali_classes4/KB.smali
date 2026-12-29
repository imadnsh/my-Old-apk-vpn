.class public final LKB;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LOB;

.field public final synthetic h:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(LOB;Ljava/lang/Runnable;LyF;)V
    .locals 0

    iput-object p1, p0, LKB;->g:LOB;

    iput-object p2, p0, LKB;->h:Ljava/lang/Runnable;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LKB;

    iget-object v0, p0, LKB;->g:LOB;

    iget-object v1, p0, LKB;->h:Ljava/lang/Runnable;

    invoke-direct {p1, v0, v1, p2}, LKB;-><init>(LOB;Ljava/lang/Runnable;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKB;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKB;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKB;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LKB;->f:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, LKB;->g:LOB;

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v3, LOB;->f:LYk0;

    iput v4, p0, LKB;->f:I

    iget v1, p1, LYk0;->b:F

    const/4 v4, 0x0

    sub-float/2addr v4, v1

    invoke-virtual {p1, v4, p0}, LYk0;->b(FLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    iget-object p1, v3, LOB;->c:Lty2;

    iget-object p1, p1, Lty2;->a:Ljava/lang/Object;

    check-cast p1, LOl1;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, LKB;->h:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-object v2
.end method

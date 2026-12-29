.class public final LnQ1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LoQ1;

.field public final synthetic h:LX51;


# direct methods
.method public constructor <init>(LoQ1;LX51;LyF;)V
    .locals 0

    iput-object p1, p0, LnQ1;->g:LoQ1;

    iput-object p2, p0, LnQ1;->h:LX51;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LnQ1;

    iget-object v0, p0, LnQ1;->g:LoQ1;

    iget-object v1, p0, LnQ1;->h:LX51;

    invoke-direct {p1, v0, v1, p2}, LnQ1;-><init>(LoQ1;LX51;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LnQ1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LnQ1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LnQ1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LnQ1;->f:I

    iget-object v2, p0, LnQ1;->g:LoQ1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-wide v4, v2, LoQ1;->e:J

    new-instance p1, LmQ1;

    const/4 v1, 0x0

    invoke-direct {p1, v2, v1}, LmQ1;-><init>(LoQ1;LyF;)V

    iput v3, p0, LnQ1;->f:I

    invoke-static {v4, v5, p1, p0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object v0, p0, LnQ1;->h:LX51;

    if-eqz p1, :cond_3

    iget-object p1, v2, LoQ1;->d:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Sentry not enabled; dropped report "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "NativeCoreInit"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

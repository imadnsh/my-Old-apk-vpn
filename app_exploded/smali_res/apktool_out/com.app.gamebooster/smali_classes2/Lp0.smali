.class public final LLp0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;LyF;)V
    .locals 0

    iput-object p1, p0, LLp0;->g:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LLp0;

    iget-object v0, p0, LLp0;->g:Ljava/lang/String;

    invoke-direct {p1, v0, p2}, LLp0;-><init>(Ljava/lang/String;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLp0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLp0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLp0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LLp0;->g:Ljava/lang/String;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LLp0;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    invoke-static {v0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_3

    new-instance p1, LKp0;

    const/4 v2, 0x0

    invoke-direct {p1, v0, v2}, LKp0;-><init>(Ljava/lang/String;LyF;)V

    iput v3, p0, LLp0;->f:I

    const-wide/16 v2, 0x3e8

    invoke-static {v2, v3, p1, p0}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_2

    return-object v1

    :cond_2
    :goto_0
    check-cast p1, LJp0;

    return-object p1

    :cond_3
    new-instance p1, LGp0;

    new-instance v0, Ljava/net/UnknownHostException;

    const-string v1, "Cannot resolve empty host"

    invoke-direct {v0, v1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V
    :try_end_1
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    return-object p1

    :catch_0
    new-instance p1, LFp0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    goto :goto_1

    :catch_1
    new-instance p1, LEp0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    goto :goto_1

    :catch_2
    new-instance p1, LGp0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    :goto_1
    return-object p1
.end method

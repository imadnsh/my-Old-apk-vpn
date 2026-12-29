.class public final LFR0$a;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LFR0;-><init>(LSG;IIJLkotlin/jvm/functions/Function2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LFR0;


# direct methods
.method public constructor <init>(LFR0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFR0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LFR0$a;->h:LFR0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LFR0$a;

    iget-object v1, p0, LFR0$a;->h:LFR0;

    invoke-direct {v0, v1, p2}, LFR0$a;-><init>(LFR0;LyF;)V

    iput-object p1, v0, LFR0$a;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFR0$a;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFR0$a;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFR0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFR0$a;->f:I

    iget-object v2, p0, LFR0$a;->h:LFR0;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-ne v1, v3, :cond_1

    iget-object v1, p0, LFR0$a;->g:Ljava/lang/Object;

    check-cast v1, LSG;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    move-object p1, v1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v1, p0, LFR0$a;->g:Ljava/lang/Object;

    check-cast v1, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LFR0$a;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    :goto_0
    invoke-static {p1}, LZI;->F(LSG;)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-wide v5, v2, LFR0;->c:J

    new-instance v1, LER0;

    const/4 v7, 0x0

    invoke-direct {v1, v2, v7}, LER0;-><init>(LFR0;LyF;)V

    iput-object p1, p0, LFR0$a;->g:Ljava/lang/Object;

    iput v4, p0, LFR0$a;->f:I

    invoke-static {v5, v6, v1, p0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    goto :goto_2

    :cond_4
    move-object v1, p1

    :goto_1
    :try_start_1
    iput-object v1, p0, LFR0$a;->g:Ljava/lang/Object;

    iput v3, p0, LFR0$a;->f:I

    invoke-virtual {v2, p0}, LFR0;->a(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_0

    :goto_2
    return-object v0

    :goto_3
    throw p1

    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

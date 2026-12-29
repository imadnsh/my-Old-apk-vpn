.class public final Lgc1$a;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lgc1;-><init>(LWl0;LLn0;LRn0;LFn0;LPn0;LSn0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public f:I

.field public final synthetic g:Lgc1;


# direct methods
.method public constructor <init>(Lgc1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lgc1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lgc1$a;->g:Lgc1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lgc1$a;

    iget-object v1, p0, Lgc1$a;->g:Lgc1;

    invoke-direct {v0, v1, p1}, Lgc1$a;-><init>(Lgc1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lgc1$a;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lgc1$a;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lgc1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lgc1$a;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lgc1$a;->g:Lgc1;

    iget-object p1, p1, Lgc1;->e:LPn0;

    iput v3, p0, Lgc1$a;->f:I

    check-cast p1, Lrb1;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    new-instance v3, Lwb1;

    const/4 v4, 0x0

    invoke-direct {v3, p1, v4}, Lwb1;-><init>(Lrb1;LyF;)V

    invoke-static {v1, v3, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    return-object v2
.end method

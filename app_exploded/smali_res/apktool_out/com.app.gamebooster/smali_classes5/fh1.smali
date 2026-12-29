.class public final Lfh1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Loh1;

.field public final synthetic g:LQg1;


# direct methods
.method public constructor <init>(Loh1;LQg1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loh1;",
            "LQg1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lfh1;->f:Loh1;

    iput-object p2, p0, Lfh1;->g:LQg1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lfh1;

    iget-object v0, p0, Lfh1;->f:Loh1;

    iget-object v1, p0, Lfh1;->g:LQg1;

    invoke-direct {p1, v0, v1, p2}, Lfh1;-><init>(Loh1;LQg1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lfh1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lfh1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lfh1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lfh1;->f:Loh1;

    iget-object p1, p1, Loh1;->a:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object p1

    iget-object v0, p0, Lfh1;->g:LQg1;

    iget-wide v0, v0, LQg1;->e:J

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    const-string v1, "outcome"

    const-string v2, "timestamp = ?"

    invoke-virtual {p1, v1, v0, v2}, LEc1;->c(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

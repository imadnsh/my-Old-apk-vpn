.class public final Lwb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lrb1;


# direct methods
.method public constructor <init>(Lrb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lwb1;->f:Lrb1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Lwb1;

    iget-object v0, p0, Lwb1;->f:Lrb1;

    invoke-direct {p1, v0, p2}, Lwb1;-><init>(Lrb1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lwb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lwb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lwb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lwb1;->f:Lrb1;

    iget-object v0, p1, Lrb1;->d:Lkp0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    const-wide/32 v2, 0x93a80

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    const-string v1, "valueOf(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, Lrb1;->c:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object p1

    const-string v1, "notification"

    const-string v2, "created_time < ?"

    invoke-virtual {p1, v1, v0, v2}, LEc1;->c(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final Lih1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Loh1;

.field public final synthetic g:Ljava/util/List;


# direct methods
.method public constructor <init>(Loh1;Ljava/util/List;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loh1;",
            "Ljava/util/List<",
            "LQg1;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lih1;->f:Loh1;

    iput-object p2, p0, Lih1;->g:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lih1;

    iget-object v0, p0, Lih1;->f:Loh1;

    iget-object v1, p0, Lih1;->g:Ljava/util/List;

    invoke-direct {p1, v0, v1, p2}, Lih1;-><init>(Loh1;Ljava/util/List;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lih1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lih1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lih1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LMG1;->a:LMG1;

    iget-object v0, p0, Lih1;->f:Loh1;

    iget-object v1, v0, Loh1;->a:Lkm0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v1, LLK;

    invoke-virtual {v1}, LLK;->a()LEc1;

    move-result-object p1

    const-string v1, "name = \"os__session_duration\" AND (session_time = 0 OR session_time IS NULL)"

    const/4 v2, 0x0

    const-string v3, "outcome"

    invoke-virtual {p1, v3, v2, v1}, LEc1;->c(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Loh1;->a:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object v1

    new-instance v8, Lhh1;

    iget-object p1, p0, Lih1;->g:Ljava/util/List;

    invoke-direct {v8, v0, p1}, Lhh1;-><init>(Loh1;Ljava/util/List;)V

    const/16 v9, 0xfe

    const-string v2, "outcome"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final Lag1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LVf1;

.field public final synthetic g:LSf1;

.field public final synthetic h:LUq2;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LVf1;LSf1;LUq2;ZLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVf1;",
            "LSf1;",
            "LUq2;",
            "Z",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lag1;->f:LVf1;

    iput-object p2, p0, Lag1;->g:LSf1;

    iput-object p3, p0, Lag1;->h:LUq2;

    iput-boolean p4, p0, Lag1;->i:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Lag1;

    iget-object v3, p0, Lag1;->h:LUq2;

    iget-boolean v4, p0, Lag1;->i:Z

    iget-object v1, p0, Lag1;->f:LVf1;

    iget-object v2, p0, Lag1;->g:LSf1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lag1;-><init>(LVf1;LSf1;LUq2;ZLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lag1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lag1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lag1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v1, LVf1$b;

    iget-object p1, p0, Lag1;->f:LVf1;

    iget v4, p1, LVf1;->m:I

    const/16 v6, 0x8

    const/4 v7, 0x0

    iget-object v2, p0, Lag1;->g:LSf1;

    iget-object v3, p0, Lag1;->h:LUq2;

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, LVf1$b;-><init>(LSf1;LUq2;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v0, 0x0

    const/4 v2, 0x1

    iget-boolean v3, p0, Lag1;->i:Z

    invoke-virtual {p1, v1, v3, v2, v0}, LVf1;->i(LVf1$b;ZZLjava/lang/Integer;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

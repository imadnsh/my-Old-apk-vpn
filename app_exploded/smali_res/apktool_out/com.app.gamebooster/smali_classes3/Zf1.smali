.class public final LZf1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LVf1;

.field public final synthetic g:LSf1;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(LVf1;LSf1;ZLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVf1;",
            "LSf1;",
            "Z",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LZf1;->f:LVf1;

    iput-object p2, p0, LZf1;->g:LSf1;

    iput-boolean p3, p0, LZf1;->h:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LZf1;

    iget-object v0, p0, LZf1;->g:LSf1;

    iget-boolean v1, p0, LZf1;->h:Z

    iget-object v2, p0, LZf1;->f:LVf1;

    invoke-direct {p1, v2, v0, v1, p2}, LZf1;-><init>(LVf1;LSf1;ZLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LZf1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LZf1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LZf1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v1, LVf1$b;

    iget-object p1, p0, LZf1;->f:LVf1;

    iget v4, p1, LVf1;->m:I

    const/16 v6, 0xa

    const/4 v7, 0x0

    iget-object v2, p0, LZf1;->g:LSf1;

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, LVf1$b;-><init>(LSf1;LUq2;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v0, 0x0

    const/4 v2, 0x1

    iget-boolean v3, p0, LZf1;->h:Z

    invoke-virtual {p1, v1, v3, v2, v0}, LVf1;->i(LVf1$b;ZZLjava/lang/Integer;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final LIy;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LLy;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(LLy;JLyF;)V
    .locals 0

    iput-object p1, p0, LIy;->g:LLy;

    iput-wide p2, p0, LIy;->h:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LIy;

    iget-object v0, p0, LIy;->g:LLy;

    iget-wide v1, p0, LIy;->h:J

    invoke-direct {p1, v0, v1, v2, p2}, LIy;-><init>(LLy;JLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LIy;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LIy;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LIy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LIy;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LIy;->g:LLy;

    iget-object v3, p1, LLy;->c:LF7;

    iget-wide v4, p0, LIy;->h:J

    move-wide v5, v4

    invoke-static {v5, v6}, Lsd1;->d(J)F

    move-result v4

    invoke-static {v5, v6}, Lsd1;->e(J)F

    move-result v5

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    sget v6, Lvb2;->f:F

    invoke-interface {v1, v6}, LcR;->f0(F)F

    move-result v6

    iget-boolean v7, p1, LLy;->d:Z

    iget-wide v8, p1, LLy;->h:J

    iput v2, p0, LIy;->f:I

    move-object v10, p0

    invoke-static/range {v3 .. v10}, Lvb2;->p(LF7;FFFZJLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

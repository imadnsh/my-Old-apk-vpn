.class public final LhO1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LlO1;

.field public g:LXE1;

.field public h:J

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LlO1;

.field public final synthetic l:LXE1;

.field public final synthetic m:J


# direct methods
.method public constructor <init>(LlO1;LXE1;JLyF;)V
    .locals 0

    iput-object p1, p0, LhO1;->k:LlO1;

    iput-object p2, p0, LhO1;->l:LXE1;

    iput-wide p3, p0, LhO1;->m:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LhO1;

    iget-object v2, p0, LhO1;->l:LXE1;

    iget-wide v3, p0, LhO1;->m:J

    iget-object v1, p0, LhO1;->k:LlO1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LhO1;-><init>(LlO1;LXE1;JLyF;)V

    iput-object p1, v0, LhO1;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LiO1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LhO1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LhO1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LhO1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LhO1;->i:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-wide v0, p0, LhO1;->h:J

    iget-object v3, p0, LhO1;->g:LXE1;

    iget-object v4, p0, LhO1;->f:LlO1;

    iget-object v5, p0, LhO1;->j:Ljava/lang/Object;

    check-cast v5, LlO1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LhO1;->j:Ljava/lang/Object;

    check-cast p1, LiO1;

    new-instance v1, LgO1;

    iget-object v4, p0, LhO1;->k:LlO1;

    invoke-direct {v1, v4, p1}, LgO1;-><init>(LlO1;LiO1;)V

    iget-object p1, v4, LlO1;->c:La90;

    iget-object v3, p0, LhO1;->l:LXE1;

    iget-wide v5, v3, LXE1;->a:J

    iget-object v7, v4, LlO1;->d:LFg1;

    sget-object v8, LFg1;->b:LFg1;

    iget-wide v9, p0, LhO1;->m:J

    if-ne v7, v8, :cond_2

    invoke-static {v9, v10}, Ltm2;->b(J)F

    move-result v7

    goto :goto_0

    :cond_2
    invoke-static {v9, v10}, Ltm2;->c(J)F

    move-result v7

    :goto_0
    invoke-virtual {v4, v7}, LlO1;->d(F)F

    move-result v7

    iput-object v4, p0, LhO1;->j:Ljava/lang/Object;

    iput-object v4, p0, LhO1;->f:LlO1;

    iput-object v3, p0, LhO1;->g:LXE1;

    iput-wide v5, p0, LhO1;->h:J

    iput v2, p0, LhO1;->i:I

    invoke-interface {p1, v1, v7, p0}, La90;->performFling(LFN1;FLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    move-wide v0, v5

    move-object v5, v4

    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-virtual {v5, p1}, LlO1;->d(F)F

    move-result p1

    iget-object v4, v4, LlO1;->d:LFg1;

    sget-object v5, LFg1;->b:LFg1;

    const/4 v6, 0x0

    if-ne v4, v5, :cond_4

    const/4 v2, 0x2

    invoke-static {v0, v1, p1, v6, v2}, Ltm2;->a(JFFI)J

    move-result-wide v0

    goto :goto_2

    :cond_4
    invoke-static {v0, v1, v6, p1, v2}, Ltm2;->a(JFFI)J

    move-result-wide v0

    :goto_2
    iput-wide v0, v3, LXE1;->a:J

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

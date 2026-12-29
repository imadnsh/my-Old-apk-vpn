.class public final LpG;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lxq;

.field public final synthetic h:LB82;

.field public final synthetic i:LeN0;

.field public final synthetic j:Lf92;

.field public final synthetic k:Lvd1;


# direct methods
.method public constructor <init>(Lxq;LB82;LeN0;Lf92;Lvd1;LyF;)V
    .locals 0

    iput-object p1, p0, LpG;->g:Lxq;

    iput-object p2, p0, LpG;->h:LB82;

    iput-object p3, p0, LpG;->i:LeN0;

    iput-object p4, p0, LpG;->j:Lf92;

    iput-object p5, p0, LpG;->k:Lvd1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LpG;

    iget-object v4, p0, LpG;->j:Lf92;

    iget-object v5, p0, LpG;->k:Lvd1;

    iget-object v1, p0, LpG;->g:Lxq;

    iget-object v2, p0, LpG;->h:LB82;

    iget-object v3, p0, LpG;->i:LeN0;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LpG;-><init>(Lxq;LB82;LeN0;Lf92;Lvd1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LpG;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LpG;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LpG;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LpG;->f:I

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

    iget-object p1, p0, LpG;->i:LeN0;

    iget-object p1, p1, LeN0;->a:Ly72;

    iget-object v1, p0, LpG;->j:Lf92;

    iget-object v1, v1, Lf92;->a:Le92;

    iput v3, p0, LpG;->f:I

    iget-object v4, p0, LpG;->h:LB82;

    iget-wide v4, v4, LB82;->b:J

    invoke-static {v4, v5}, Lv92;->e(J)I

    move-result v4

    iget-object v5, p0, LpG;->k:Lvd1;

    invoke-interface {v5, v4}, Lvd1;->N(I)I

    move-result v4

    iget-object v5, v1, Le92;->a:LZ82;

    iget-object v5, v5, LZ82;->a:Lwd;

    iget-object v5, v5, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v4, v5, :cond_2

    invoke-virtual {v1, v4}, Le92;->b(I)LiE1;

    move-result-object p1

    goto :goto_0

    :cond_2
    if-eqz v4, :cond_3

    sub-int/2addr v4, v3

    invoke-virtual {v1, v4}, Le92;->b(I)LiE1;

    move-result-object p1

    goto :goto_0

    :cond_3
    iget-object v1, p1, Ly72;->b:LF92;

    iget-object v3, p1, Ly72;->g:LcR;

    iget-object p1, p1, Ly72;->h:LHb0;

    invoke-static {v1, v3, p1}, LK72;->b(LF92;LcR;LHb0;)J

    move-result-wide v3

    new-instance p1, LiE1;

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int v1, v3

    int-to-float v1, v1

    const/4 v3, 0x0

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {p1, v3, v3, v4, v1}, LiE1;-><init>(FFFF)V

    :goto_0
    iget-object v1, p0, LpG;->g:Lxq;

    check-cast v1, LAq;

    invoke-virtual {v1, p1, p0}, LAq;->a(LiE1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    return-object v2
.end method

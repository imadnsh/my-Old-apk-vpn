.class public final LOE;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lnk2;

.field public final synthetic i:LQE;

.field public final synthetic j:LJq;

.field public final synthetic k:J

.field public final synthetic l:LZA0;


# direct methods
.method public constructor <init>(Lnk2;LQE;LJq;JLZA0;LyF;)V
    .locals 0

    iput-object p1, p0, LOE;->h:Lnk2;

    iput-object p2, p0, LOE;->i:LQE;

    iput-object p3, p0, LOE;->j:LJq;

    iput-wide p4, p0, LOE;->k:J

    iput-object p6, p0, LOE;->l:LZA0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8

    new-instance v0, LOE;

    iget-wide v4, p0, LOE;->k:J

    iget-object v6, p0, LOE;->l:LZA0;

    iget-object v1, p0, LOE;->h:Lnk2;

    iget-object v2, p0, LOE;->i:LQE;

    iget-object v3, p0, LOE;->j:LJq;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LOE;-><init>(Lnk2;LQE;LJq;JLZA0;LyF;)V

    iput-object p1, v0, LOE;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LiO1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LOE;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LOE;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LOE;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LOE;->f:I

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

    iget-object p1, p0, LOE;->g:Ljava/lang/Object;

    check-cast p1, LiO1;

    iget-wide v3, p0, LOE;->k:J

    iget-object v1, p0, LOE;->i:LQE;

    iget-object v5, p0, LOE;->j:LJq;

    invoke-static {v1, v5, v3, v4}, LQE;->r0(LQE;LJq;J)F

    move-result v3

    iget-object v4, p0, LOE;->h:Lnk2;

    iput v3, v4, Lnk2;->e:F

    new-instance v3, LIb;

    iget-object v6, p0, LOE;->l:LZA0;

    invoke-direct {v3, v1, v4, v6, p1}, LIb;-><init>(LQE;Lnk2;LZA0;LiO1;)V

    new-instance p1, Lrl;

    const/4 v6, 0x3

    invoke-direct {p1, v1, v4, v5, v6}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LOE;->f:I

    invoke-virtual {v4, v3, p1, p0}, Lnk2;->a(LIb;Lrl;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final LG31;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LWf0;

.field public g:LH31;

.field public h:[J

.field public i:I

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LH31;

.field public final synthetic m:LWf0;


# direct methods
.method public constructor <init>(LH31;LWf0;LyF;)V
    .locals 0

    iput-object p1, p0, LG31;->l:LH31;

    iput-object p2, p0, LG31;->m:LWf0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LG31;

    iget-object v1, p0, LG31;->l:LH31;

    iget-object v2, p0, LG31;->m:LWf0;

    invoke-direct {v0, v1, v2, p2}, LG31;-><init>(LH31;LWf0;LyF;)V

    iput-object p1, v0, LG31;->k:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LrQ1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LG31;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LG31;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LG31;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LG31;->j:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget v1, p0, LG31;->i:I

    iget-object v3, p0, LG31;->h:[J

    iget-object v4, p0, LG31;->g:LH31;

    iget-object v5, p0, LG31;->f:LWf0;

    iget-object v6, p0, LG31;->k:Ljava/lang/Object;

    check-cast v6, LrQ1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LG31;->k:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LrQ1;

    iget-object v4, p0, LG31;->l:LH31;

    iget-object p1, v4, LH31;->b:LF31;

    iget-object v3, p1, LF31;->c:[J

    iget v1, p1, LF31;->e:I

    iget-object v5, p0, LG31;->m:LWf0;

    :goto_0
    const p1, 0x7fffffff

    if-eq v1, p1, :cond_2

    aget-wide v7, v3, v1

    const/16 p1, 0x1f

    shr-long/2addr v7, p1

    const-wide/32 v9, 0x7fffffff

    and-long/2addr v7, v9

    long-to-int p1, v7

    iput v1, v5, LWf0;->b:I

    iget-object v7, v4, LH31;->b:LF31;

    iget-object v7, v7, LF31;->b:[Ljava/lang/Object;

    aget-object v1, v7, v1

    iput-object v6, p0, LG31;->k:Ljava/lang/Object;

    iput-object v5, p0, LG31;->f:LWf0;

    iput-object v4, p0, LG31;->g:LH31;

    iput-object v3, p0, LG31;->h:[J

    iput p1, p0, LG31;->i:I

    iput v2, p0, LG31;->j:I

    invoke-virtual {v6, p0, v1}, LrQ1;->b(LyF;Ljava/lang/Object;)V

    return-object v0

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

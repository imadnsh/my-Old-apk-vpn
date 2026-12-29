.class public final LTR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LVg;

.field public final synthetic i:LVD1;

.field public final synthetic j:LXE1;

.field public final synthetic k:Lg02;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:LKG1;

.field public final synthetic n:LOb2;

.field public final synthetic o:LLb2;

.field public final synthetic p:LSG;


# direct methods
.method public constructor <init>(LVg;LVD1;LXE1;Lg02;Landroid/content/Context;LKG1;LOb2;LLb2;LSG;LyF;)V
    .locals 0

    iput-object p1, p0, LTR1;->h:LVg;

    iput-object p2, p0, LTR1;->i:LVD1;

    iput-object p3, p0, LTR1;->j:LXE1;

    iput-object p4, p0, LTR1;->k:Lg02;

    iput-object p5, p0, LTR1;->l:Landroid/content/Context;

    iput-object p6, p0, LTR1;->m:LKG1;

    iput-object p7, p0, LTR1;->n:LOb2;

    iput-object p8, p0, LTR1;->o:LLb2;

    iput-object p9, p0, LTR1;->p:LSG;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p10}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 11

    new-instance v0, LTR1;

    iget-object v8, p0, LTR1;->o:LLb2;

    iget-object v9, p0, LTR1;->p:LSG;

    iget-object v1, p0, LTR1;->h:LVg;

    iget-object v2, p0, LTR1;->i:LVD1;

    iget-object v3, p0, LTR1;->j:LXE1;

    iget-object v4, p0, LTR1;->k:Lg02;

    iget-object v5, p0, LTR1;->l:Landroid/content/Context;

    iget-object v6, p0, LTR1;->m:LKG1;

    iget-object v7, p0, LTR1;->n:LOb2;

    move-object v10, p2

    invoke-direct/range {v0 .. v10}, LTR1;-><init>(LVg;LVD1;LXE1;Lg02;Landroid/content/Context;LKG1;LOb2;LLb2;LSG;LyF;)V

    iput-object p1, v0, LTR1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LPD1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LTR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LTR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LTR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LTR1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, LTR1;->j:LXE1;

    iget-object v4, p0, LTR1;->i:LVD1;

    const/4 v5, 0x2

    iget-object v6, p0, LTR1;->k:Lg02;

    const/4 v7, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v7, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LTR1;->g:Ljava/lang/Object;

    check-cast p1, LPD1;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_8

    const/4 v1, 0x4

    if-eq p1, v1, :cond_3

    return-object v2

    :cond_3
    iget-wide v8, v4, LVD1;->a:J

    iget-wide v10, v3, LXE1;->a:J

    cmp-long p1, v8, v10

    if-gtz p1, :cond_4

    invoke-virtual {v6}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_7

    :cond_4
    iget-object p1, p0, LTR1;->m:LKG1;

    invoke-virtual {p1}, LKG1;->copy()LzZ;

    move-result-object p1

    check-cast p1, LIZ;

    iput v7, p0, LTR1;->f:I

    iget-object v1, p0, LTR1;->h:LVg;

    iget-object v7, p0, LTR1;->l:Landroid/content/Context;

    invoke-virtual {v1, v7, p1, p0}, LVg;->b(Landroid/content/Context;LIZ;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_1

    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v6}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_7

    if-eqz p1, :cond_7

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput v5, p0, LTR1;->f:I

    invoke-virtual {v6, p1, p0}, Lg02;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    if-ne v2, v0, :cond_6

    :goto_1
    return-object v0

    :cond_6
    :goto_2
    iget-object p1, p0, LTR1;->o:LLb2;

    iget-wide v0, p1, LLb2;->a:J

    iget-object p1, p0, LTR1;->n:LOb2;

    invoke-virtual {p1, v0, v1}, LOb2;->b(J)V

    :cond_7
    iget-wide v0, v4, LVD1;->a:J

    iput-wide v0, v3, LXE1;->a:J

    return-object v2

    :cond_8
    iget-object p1, p0, LTR1;->p:LSG;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-object v2
.end method

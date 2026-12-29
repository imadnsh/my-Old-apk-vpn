.class public final LUR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LVD1;

.field public final synthetic i:LVg;

.field public final synthetic j:Lg02;

.field public final synthetic k:Landroid/content/Context;

.field public final synthetic l:LKG1;

.field public final synthetic m:LOb2;

.field public final synthetic n:LLb2;


# direct methods
.method public constructor <init>(LVD1;LVg;Lg02;Landroid/content/Context;LKG1;LOb2;LLb2;LyF;)V
    .locals 0

    iput-object p1, p0, LUR1;->h:LVD1;

    iput-object p2, p0, LUR1;->i:LVg;

    iput-object p3, p0, LUR1;->j:Lg02;

    iput-object p4, p0, LUR1;->k:Landroid/content/Context;

    iput-object p5, p0, LUR1;->l:LKG1;

    iput-object p6, p0, LUR1;->m:LOb2;

    iput-object p7, p0, LUR1;->n:LLb2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9

    new-instance v0, LUR1;

    iget-object v6, p0, LUR1;->m:LOb2;

    iget-object v7, p0, LUR1;->n:LLb2;

    iget-object v1, p0, LUR1;->h:LVD1;

    iget-object v2, p0, LUR1;->i:LVg;

    iget-object v3, p0, LUR1;->j:Lg02;

    iget-object v4, p0, LUR1;->k:Landroid/content/Context;

    iget-object v5, p0, LUR1;->l:LKG1;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, LUR1;-><init>(LVD1;LVg;Lg02;Landroid/content/Context;LKG1;LOb2;LLb2;LyF;)V

    iput-object p1, v0, LUR1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LUR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LUR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LUR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LUR1;->f:I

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

    iget-object p1, p0, LUR1;->g:Ljava/lang/Object;

    move-object v12, p1

    check-cast v12, LSG;

    new-instance v6, LXE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    iget-object v5, p0, LUR1;->h:LVD1;

    iget-wide v3, v5, LVD1;->a:J

    iput-wide v3, v6, LXE1;->a:J

    iget-object p1, v5, LVD1;->v:Lg02;

    new-instance v3, LTR1;

    iget-object v11, p0, LUR1;->n:LLb2;

    const/4 v13, 0x0

    iget-object v4, p0, LUR1;->i:LVg;

    iget-object v7, p0, LUR1;->j:Lg02;

    iget-object v8, p0, LUR1;->k:Landroid/content/Context;

    iget-object v9, p0, LUR1;->l:LKG1;

    iget-object v10, p0, LUR1;->m:LOb2;

    invoke-direct/range {v3 .. v13}, LTR1;-><init>(LVg;LVD1;LXE1;Lg02;Landroid/content/Context;LKG1;LOb2;LLb2;LSG;LyF;)V

    iput v2, p0, LUR1;->f:I

    invoke-static {p1, v3, p0}, LC90;->s(Ly90;Lkotlin/jvm/functions/Function2;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.class public final LXb;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ler;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ltv;

.field public final synthetic j:LMb;

.field public final synthetic k:LV31;

.field public final synthetic l:LV31;


# direct methods
.method public constructor <init>(Ltv;LMb;LV31;LV31;LyF;)V
    .locals 0

    iput-object p1, p0, LXb;->i:Ltv;

    iput-object p2, p0, LXb;->j:LMb;

    iput-object p3, p0, LXb;->k:LV31;

    iput-object p4, p0, LXb;->l:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LXb;

    iget-object v3, p0, LXb;->k:LV31;

    iget-object v4, p0, LXb;->l:LV31;

    iget-object v1, p0, LXb;->i:Ltv;

    iget-object v2, p0, LXb;->j:LMb;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LXb;-><init>(Ltv;LMb;LV31;LV31;LyF;)V

    iput-object p1, v0, LXb;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LXb;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LXb;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LXb;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LXb;->g:I

    iget-object v2, p0, LXb;->i:Ltv;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, LXb;->f:Ler;

    iget-object v4, p0, LXb;->h:Ljava/lang/Object;

    check-cast v4, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LXb;->h:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-interface {v2}, LAD1;->iterator()Ler;

    move-result-object v1

    move-object v4, p1

    :goto_0
    iput-object v4, p0, LXb;->h:Ljava/lang/Object;

    iput-object v1, p0, LXb;->f:Ler;

    iput v3, p0, LXb;->g:I

    invoke-virtual {v1, p0}, Ler;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {v1}, Ler;->c()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v2}, LAD1;->n()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_3

    move-object v7, p1

    goto :goto_2

    :cond_3
    move-object v7, v5

    :goto_2
    new-instance v6, LWb;

    iget-object v10, p0, LXb;->l:LV31;

    const/4 v11, 0x0

    iget-object v8, p0, LXb;->j:LMb;

    iget-object v9, p0, LXb;->k:LV31;

    invoke-direct/range {v6 .. v11}, LWb;-><init>(Ljava/lang/Object;LMb;LV31;LV31;LyF;)V

    const/4 p1, 0x3

    const/4 v5, 0x0

    invoke-static {v4, v5, v5, v6, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_0

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

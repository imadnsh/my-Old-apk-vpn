.class public final LWg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lch0;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:I

.field public final synthetic k:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lch0;Landroid/content/Context;ILandroid/os/Bundle;LyF;)V
    .locals 0

    iput-object p1, p0, LWg0;->h:Lch0;

    iput-object p2, p0, LWg0;->i:Landroid/content/Context;

    iput p3, p0, LWg0;->j:I

    iput-object p4, p0, LWg0;->k:Landroid/os/Bundle;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LWg0;

    iget v3, p0, LWg0;->j:I

    iget-object v4, p0, LWg0;->k:Landroid/os/Bundle;

    iget-object v1, p0, LWg0;->h:Lch0;

    iget-object v2, p0, LWg0;->i:Landroid/content/Context;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LWg0;-><init>(Lch0;Landroid/content/Context;ILandroid/os/Bundle;LyF;)V

    iput-object p1, v0, LWg0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWg0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWg0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LWg0;->f:I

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

    iget-object p1, p0, LWg0;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, LWg0;->i:Landroid/content/Context;

    iget-object v4, p0, LWg0;->h:Lch0;

    invoke-static {v4, p1, v1}, Lch0;->a(Lch0;LSG;Landroid/content/Context;)V

    invoke-virtual {v4}, Lch0;->b()LLg0;

    move-result-object v8

    iput v3, p0, LWg0;->f:I

    invoke-virtual {v8}, LLg0;->b()LxV1;

    move-result-object p1

    instance-of p1, p1, LwV1;

    if-nez p1, :cond_3

    new-instance v7, LLg;

    iget p1, p0, LWg0;->j:I

    invoke-direct {v7, p1}, LLg;-><init>(I)V

    iget-object p1, v8, LLg0;->a:LwR1;

    new-instance v10, LJg0;

    const/4 v1, 0x0

    const/4 v3, 0x0

    iget-object v9, p0, LWg0;->k:Landroid/os/Bundle;

    invoke-direct {v10, v9, v1, v3}, LJg0;-><init>(Ljava/lang/Object;LyF;I)V

    new-instance v5, LIg0;

    const/4 v11, 0x0

    iget-object v6, p0, LWg0;->i:Landroid/content/Context;

    invoke-direct/range {v5 .. v11}, LIg0;-><init>(Landroid/content/Context;LLg;LLg0;Landroid/os/Bundle;LHe0;LyF;)V

    invoke-virtual {p1, v5, p0}, LwR1;->a(Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    return-object v2
.end method

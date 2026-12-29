.class public final LIg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Landroid/content/Context;

.field public final synthetic i:LLg;

.field public final synthetic j:LLg0;

.field public final synthetic k:Landroid/os/Bundle;

.field public final synthetic l:LP32;


# direct methods
.method public constructor <init>(Landroid/content/Context;LLg;LLg0;Landroid/os/Bundle;LHe0;LyF;)V
    .locals 0

    iput-object p1, p0, LIg0;->h:Landroid/content/Context;

    iput-object p2, p0, LIg0;->i:LLg;

    iput-object p3, p0, LIg0;->j:LLg0;

    iput-object p4, p0, LIg0;->k:Landroid/os/Bundle;

    check-cast p5, LP32;

    iput-object p5, p0, LIg0;->l:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LIg0;

    iget-object v4, p0, LIg0;->k:Landroid/os/Bundle;

    iget-object v5, p0, LIg0;->l:LP32;

    iget-object v1, p0, LIg0;->h:Landroid/content/Context;

    iget-object v2, p0, LIg0;->i:LLg;

    iget-object v3, p0, LIg0;->j:LLg0;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LIg0;-><init>(Landroid/content/Context;LLg;LLg0;Landroid/os/Bundle;LHe0;LyF;)V

    iput-object p1, v0, LIg0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LvR1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LIg0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LIg0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LIg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget-object v0, p0, LIg0;->i:LLg;

    iget v1, v0, LLg;->a:I

    sget-object v2, LTG;->a:LTG;

    iget v3, p0, LIg0;->f:I

    iget-object v4, p0, LIg0;->h:Landroid/content/Context;

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v7, :cond_2

    if-eq v3, v6, :cond_1

    if-ne v3, v5, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v0, p0, LIg0;->g:Ljava/lang/Object;

    check-cast v0, LvR1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v3, p0, LIg0;->g:Ljava/lang/Object;

    check-cast v3, LvR1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LIg0;->g:Ljava/lang/Object;

    check-cast p1, LvR1;

    invoke-static {v1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object v3

    iput-object p1, p0, LIg0;->g:Ljava/lang/Object;

    iput v7, p0, LIg0;->f:I

    invoke-virtual {p1, v4, v3, p0}, LvR1;->a(Landroid/content/Context;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_4

    goto :goto_2

    :cond_4
    move-object v10, v3

    move-object v3, p1

    move-object p1, v10

    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_6

    new-instance p1, LVg;

    iget-object v7, p0, LIg0;->k:Landroid/os/Bundle;

    const/16 v8, 0xf8

    iget-object v9, p0, LIg0;->j:LLg0;

    invoke-direct {p1, v9, v0, v7, v8}, LVg;-><init>(LLg0;LLg;Landroid/os/Bundle;I)V

    iput-object v3, p0, LIg0;->g:Ljava/lang/Object;

    iput v6, p0, LIg0;->f:I

    invoke-virtual {v3, v4, p1, p0}, LvR1;->b(Landroid/content/Context;LVg;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_5

    goto :goto_2

    :cond_5
    move-object v0, v3

    :goto_1
    move-object v3, v0

    :cond_6
    invoke-static {v1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object p1

    iget-object v0, v3, LvR1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVg;

    const-string v0, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-object v0, p0, LIg0;->g:Ljava/lang/Object;

    iput v5, p0, LIg0;->f:I

    iget-object v0, p0, LIg0;->l:LP32;

    invoke-interface {v0, v3, p1, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_7

    :goto_2
    return-object v2

    :cond_7
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

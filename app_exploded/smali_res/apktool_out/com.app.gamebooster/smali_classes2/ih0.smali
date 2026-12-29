.class public final Lih0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljh0;

.field public final synthetic i:LLg;

.field public final synthetic j:LLg0;


# direct methods
.method public constructor <init>(Ljh0;LLg;LLg0;LyF;)V
    .locals 0

    iput-object p1, p0, Lih0;->h:Ljh0;

    iput-object p2, p0, Lih0;->i:LLg;

    iput-object p3, p0, Lih0;->j:LLg0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, Lih0;

    iget-object v1, p0, Lih0;->i:LLg;

    iget-object v2, p0, Lih0;->j:LLg0;

    iget-object v3, p0, Lih0;->h:Ljh0;

    invoke-direct {v0, v3, v1, v2, p2}, Lih0;-><init>(Ljh0;LLg;LLg0;LyF;)V

    iput-object p1, v0, Lih0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LvR1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lih0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lih0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lih0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, Lih0;->h:Ljh0;

    iget-object v0, v0, Ljh0;->a:Landroidx/glance/appwidget/GlanceRemoteViewsService;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, Lih0;->f:I

    const/4 v3, 0x0

    iget-object v4, p0, Lih0;->i:LLg;

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v7, :cond_2

    if-eq v2, v6, :cond_1

    if-ne v2, v5, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v0, p0, Lih0;->g:Ljava/lang/Object;

    check-cast v0, LvR1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v2, p0, Lih0;->g:Ljava/lang/Object;

    check-cast v2, LvR1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lih0;->g:Ljava/lang/Object;

    check-cast p1, LvR1;

    iget v2, v4, LLg;->a:I

    invoke-static {v2}, Luh0;->p(I)Ljava/lang/String;

    move-result-object v2

    iput-object p1, p0, Lih0;->g:Ljava/lang/Object;

    iput v7, p0, Lih0;->f:I

    invoke-virtual {p1, v0, v2, p0}, LvR1;->a(Landroid/content/Context;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v9, v2

    move-object v2, p1

    move-object p1, v9

    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    return-object v3

    :cond_5
    new-instance p1, LVg;

    iget-object v7, p0, Lih0;->j:LLg0;

    const/16 v8, 0xfc

    invoke-direct {p1, v7, v4, v3, v8}, LVg;-><init>(LLg0;LLg;Landroid/os/Bundle;I)V

    iput-object v2, p0, Lih0;->g:Ljava/lang/Object;

    iput v6, p0, Lih0;->f:I

    invoke-virtual {v2, v0, p1, p0}, LvR1;->b(Landroid/content/Context;LVg;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_2

    :cond_6
    move-object v0, v2

    :goto_1
    iget p1, v4, LLg;->a:I

    invoke-static {p1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object p1

    iget-object v0, v0, LvR1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVg;

    const-string v0, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v3, p0, Lih0;->g:Ljava/lang/Object;

    iput v5, p0, Lih0;->f:I

    invoke-virtual {p1, p0}, LVg;->f(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_2
    return-object v1

    :cond_7
    return-object p1
.end method

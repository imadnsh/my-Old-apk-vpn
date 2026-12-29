.class public final Lfv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LVE1;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LV31;

.field public final synthetic j:Lgv0;


# direct methods
.method public constructor <init>(LV31;Lgv0;LyF;)V
    .locals 0

    iput-object p1, p0, Lfv0;->i:LV31;

    iput-object p2, p0, Lfv0;->j:Lgv0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Lfv0;

    iget-object v1, p0, Lfv0;->i:LV31;

    iget-object v2, p0, Lfv0;->j:Lgv0;

    invoke-direct {v0, v1, v2, p2}, Lfv0;-><init>(LV31;Lgv0;LyF;)V

    iput-object p1, v0, Lfv0;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lfv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lfv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lfv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lfv0;->g:I

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, Lfv0;->f:LVE1;

    iget-object v4, p0, Lfv0;->h:Ljava/lang/Object;

    check-cast v4, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v1

    move-object v9, v4

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lfv0;->f:LVE1;

    iget-object v4, p0, Lfv0;->h:Ljava/lang/Object;

    check-cast v4, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, v1

    move-object v9, v4

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lfv0;->h:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, LVE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/high16 v4, 0x3f800000    # 1.0f

    iput v4, v1, LVE1;->a:F

    move-object v9, p1

    move-object v8, v1

    :cond_3
    :goto_0
    new-instance v5, LiG;

    const/4 v10, 0x1

    iget-object v6, p0, Lfv0;->i:LV31;

    iget-object v7, p0, Lfv0;->j:Lgv0;

    invoke-direct/range {v5 .. v10}, LiG;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v9, p0, Lfv0;->h:Ljava/lang/Object;

    iput-object v8, p0, Lfv0;->f:LVE1;

    iput v2, p0, Lfv0;->g:I

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object p1

    sget-object v1, LV81;->g:LV81;

    invoke-interface {p1, v1}, LHG;->get(LGG;)LFG;

    move-result-object p1

    if-nez p1, :cond_5

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, LIK1;->e0(LHG;)LN11;

    move-result-object p1

    invoke-interface {p1, v5, p0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    iget p1, v8, LVE1;->a:F

    const/4 v1, 0x0

    cmpg-float p1, p1, v1

    if-nez p1, :cond_3

    new-instance p1, LfG;

    const/16 v1, 0x8

    invoke-direct {p1, v9, v1}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lje0;->T(Lte0;)LfK;

    move-result-object p1

    new-instance v1, Lev0;

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, LP32;-><init>(ILyF;)V

    iput-object v9, p0, Lfv0;->h:Ljava/lang/Object;

    iput-object v8, p0, Lfv0;->f:LVE1;

    iput v3, p0, Lfv0;->g:I

    invoke-static {p1, v1, p0}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    :goto_2
    return-object v0

    :cond_5
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

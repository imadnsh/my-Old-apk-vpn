.class public final LnG;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LeN0;

.field public final synthetic h:LV31;

.field public final synthetic i:LO82;

.field public final synthetic j:Lq82;

.field public final synthetic k:LZr0;


# direct methods
.method public constructor <init>(LeN0;LV31;LO82;Lq82;LZr0;LyF;)V
    .locals 0

    iput-object p1, p0, LnG;->g:LeN0;

    iput-object p2, p0, LnG;->h:LV31;

    iput-object p3, p0, LnG;->i:LO82;

    iput-object p4, p0, LnG;->j:Lq82;

    iput-object p5, p0, LnG;->k:LZr0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LnG;

    iget-object v4, p0, LnG;->j:Lq82;

    iget-object v5, p0, LnG;->k:LZr0;

    iget-object v1, p0, LnG;->g:LeN0;

    iget-object v2, p0, LnG;->h:LV31;

    iget-object v3, p0, LnG;->i:LO82;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LnG;-><init>(LeN0;LV31;LO82;Lq82;LZr0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LnG;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LnG;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LnG;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LnG;->f:I

    const/4 v2, 0x1

    iget-object v4, p0, LnG;->g:LeN0;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, LnG;->h:LV31;

    new-instance v1, Lab;

    const/4 v3, 0x3

    invoke-direct {v1, p1, v3}, Lab;-><init>(LV31;I)V

    invoke-static {v1}, Lje0;->T(Lte0;)LfK;

    move-result-object p1

    new-instance v3, LAv;

    iget-object v5, p0, LnG;->i:LO82;

    iget-object v6, p0, LnG;->j:Lq82;

    iget-object v7, p0, LnG;->k:LZr0;

    const/4 v8, 0x2

    invoke-direct/range {v3 .. v8}, LAv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LnG;->f:I

    invoke-virtual {p1, v3, p0}, LfK;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    invoke-static {v4}, LCg2;->J(LeN0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_1
    invoke-static {v4}, LCg2;->J(LeN0;)V

    throw p1
.end method

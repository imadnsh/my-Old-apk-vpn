.class public final LmW;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LYE1;

.field public g:LYE1;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LnW;


# direct methods
.method public constructor <init>(LnW;LyF;)V
    .locals 0

    iput-object p1, p0, LmW;->j:LnW;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LmW;

    iget-object v1, p0, LmW;->j:LnW;

    invoke-direct {v0, v1, p2}, LmW;-><init>(LnW;LyF;)V

    iput-object p1, v0, LmW;->i:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LmW;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LmW;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LmW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LmW;->h:I

    const/4 v2, 0x0

    iget-object v3, p0, LmW;->j:LnW;

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    iget-object v1, p0, LmW;->i:Ljava/lang/Object;

    check-cast v1, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_1
    iget-object v1, p0, LmW;->i:Ljava/lang/Object;

    check-cast v1, LSG;

    :goto_0
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2

    goto :goto_1

    :pswitch_2
    iget-object v1, p0, LmW;->i:Ljava/lang/Object;

    check-cast v1, LSG;

    goto :goto_0

    :cond_0
    :goto_1
    move-object v5, v1

    goto :goto_2

    :pswitch_3
    iget-object v1, p0, LmW;->f:LYE1;

    iget-object v4, p0, LmW;->i:Ljava/lang/Object;

    check-cast v4, LSG;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    :cond_1
    move-object v5, v4

    goto/16 :goto_6

    :catch_0
    move-object v1, v4

    goto/16 :goto_7

    :pswitch_4
    iget-object v1, p0, LmW;->f:LYE1;

    iget-object v4, p0, LmW;->i:Ljava/lang/Object;

    check-cast v4, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_5

    :pswitch_5
    iget-object v1, p0, LmW;->g:LYE1;

    iget-object v4, p0, LmW;->f:LYE1;

    iget-object v5, p0, LmW;->i:Ljava/lang/Object;

    check-cast v5, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :pswitch_6
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LmW;->i:Ljava/lang/Object;

    check-cast p1, LSG;

    move-object v5, p1

    :cond_2
    :goto_2
    invoke-static {v5}, LZI;->F(LSG;)Z

    move-result p1

    if-eqz p1, :cond_7

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object p1, v3, LnW;->g:Ljr;

    if-eqz p1, :cond_4

    iput-object v5, p0, LmW;->i:Ljava/lang/Object;

    iput-object v1, p0, LmW;->f:LYE1;

    iput-object v1, p0, LmW;->g:LYE1;

    const/4 v4, 0x1

    iput v4, p0, LmW;->h:I

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto/16 :goto_8

    :cond_3
    move-object v4, v1

    :goto_3
    check-cast p1, LYV;

    goto :goto_4

    :cond_4
    move-object v4, v1

    move-object p1, v2

    :goto_4
    iput-object p1, v1, LYE1;->a:Ljava/lang/Object;

    iget-object p1, v4, LYE1;->a:Ljava/lang/Object;

    instance-of v1, p1, LWV;

    if-eqz v1, :cond_2

    check-cast p1, LWV;

    iput-object v5, p0, LmW;->i:Ljava/lang/Object;

    iput-object v4, p0, LmW;->f:LYE1;

    iput-object v2, p0, LmW;->g:LYE1;

    const/4 v1, 0x2

    iput v1, p0, LmW;->h:I

    invoke-static {v3, p1, p0}, LnW;->v0(LnW;LWV;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_8

    :cond_5
    move-object v1, v4

    move-object v4, v5

    :goto_5
    :try_start_2
    new-instance p1, LlW;

    invoke-direct {p1, v1, v3, v2}, LlW;-><init>(LYE1;LnW;LyF;)V

    iput-object v4, p0, LmW;->i:Ljava/lang/Object;

    iput-object v1, p0, LmW;->f:LYE1;

    const/4 v5, 0x3

    iput v5, p0, LmW;->h:I

    invoke-virtual {v3, p1, p0}, LnW;->y0(LlW;LmW;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    if-ne p1, v0, :cond_1

    goto :goto_8

    :goto_6
    :try_start_3
    iget-object p1, v1, LYE1;->a:Ljava/lang/Object;

    instance-of v1, p1, LXV;

    if-eqz v1, :cond_6

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"

    invoke-static {p1, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LXV;

    iput-object v5, p0, LmW;->i:Ljava/lang/Object;

    iput-object v2, p0, LmW;->f:LYE1;

    const/4 v1, 0x4

    iput v1, p0, LmW;->h:I

    invoke-static {v3, p1, p0}, LnW;->w0(LnW;LXV;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_8

    :catch_1
    move-object v1, v5

    goto :goto_7

    :cond_6
    instance-of p1, p1, LUV;

    if-eqz p1, :cond_2

    iput-object v5, p0, LmW;->i:Ljava/lang/Object;

    iput-object v2, p0, LmW;->f:LYE1;

    const/4 p1, 0x5

    iput p1, p0, LmW;->h:I

    invoke-static {v3, p0}, LnW;->u0(LnW;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    if-ne p1, v0, :cond_2

    goto :goto_8

    :catch_2
    :goto_7
    iput-object v1, p0, LmW;->i:Ljava/lang/Object;

    iput-object v2, p0, LmW;->f:LYE1;

    const/4 p1, 0x6

    iput p1, p0, LmW;->h:I

    invoke-static {v3, p0}, LnW;->u0(LnW;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_0

    :goto_8
    return-object v0

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

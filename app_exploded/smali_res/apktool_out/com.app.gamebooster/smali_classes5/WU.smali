.class public final LWU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LA90;

.field public final synthetic c:LYE1;


# direct methods
.method public constructor <init>(LA90;LYE1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LWU;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWU;->b:LA90;

    iput-object p2, p0, LWU;->c:LYE1;

    return-void
.end method

.method public constructor <init>(LXU;LYE1;LA90;)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, LWU;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LWU;->c:LYE1;

    iput-object p3, p0, LWU;->b:LA90;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LWU;->a:I

    packed-switch v0, :pswitch_data_0

    instance-of v0, p2, LM90;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LM90;

    iget v1, v0, LM90;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LM90;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LM90;

    invoke-direct {v0, p0, p2}, LM90;-><init>(LWU;LyF;)V

    :goto_0
    iget-object p2, v0, LM90;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LM90;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LM90;->f:LWU;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p2, p0, LWU;->b:LA90;

    iput-object p0, v0, LM90;->f:LWU;

    iput v3, v0, LM90;->i:I

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    :goto_2
    return-object v1

    :catchall_1
    move-exception p2

    move-object p1, p0

    :goto_3
    iget-object p1, p1, LWU;->c:LYE1;

    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    throw p2

    :pswitch_0
    instance-of v0, p2, LVU;

    if-eqz v0, :cond_4

    move-object v0, p2

    check-cast v0, LVU;

    iget v1, v0, LVU;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_4

    sub-int/2addr v1, v2

    iput v1, v0, LVU;->h:I

    goto :goto_4

    :cond_4
    new-instance v0, LVU;

    invoke-direct {v0, p0, p2}, LVU;-><init>(LWU;LyF;)V

    :goto_4
    iget-object p2, v0, LVU;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LVU;->h:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_7

    if-ne v2, v4, :cond_6

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :cond_5
    move-object v1, v3

    goto :goto_5

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LWU;->c:LYE1;

    iget-object v2, p2, LYE1;->a:Ljava/lang/Object;

    sget-object v5, LY51;->g:LpV;

    if-eq v2, v5, :cond_8

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    :cond_8
    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    iput v4, v0, LVU;->h:I

    iget-object p2, p0, LWU;->b:LA90;

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_5
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.class public final LTq0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Landroid/content/Context;

.field public final synthetic i:LOR1;

.field public final synthetic j:LKR1;


# direct methods
.method public constructor <init>(Landroid/content/Context;LOR1;LKR1;LyF;)V
    .locals 0

    iput-object p1, p0, LTq0;->h:Landroid/content/Context;

    iput-object p2, p0, LTq0;->i:LOR1;

    iput-object p3, p0, LTq0;->j:LKR1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LTq0;

    iget-object v1, p0, LTq0;->i:LOR1;

    iget-object v2, p0, LTq0;->j:LKR1;

    iget-object v3, p0, LTq0;->h:Landroid/content/Context;

    invoke-direct {v0, v3, v1, v2, p2}, LTq0;-><init>(Landroid/content/Context;LOR1;LKR1;LyF;)V

    iput-object p1, v0, LTq0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LTq0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LTq0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LTq0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LTq0;->f:I

    const/4 v2, 0x1

    iget-object v3, p0, LTq0;->h:Landroid/content/Context;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LTq0;->g:Ljava/lang/Object;

    check-cast v0, LRq0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LTq0;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, LRq0;

    new-instance v4, Lf3;

    iget-object v5, p0, LTq0;->j:LKR1;

    const/16 v6, 0xa

    invoke-direct {v4, v6, p1, v5}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v1, v4}, LRq0;-><init>(Lf3;)V

    sget-object p1, LRq0;->c:Landroid/content/IntentFilter;

    invoke-virtual {v3, v1, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    :try_start_1
    invoke-virtual {v1, v3}, LRq0;->a(Landroid/content/Context;)V

    iget-object p1, p0, LTq0;->i:LOR1;

    iput-object v1, p0, LTq0;->g:Ljava/lang/Object;

    iput v2, p0, LTq0;->f:I

    invoke-virtual {p1, p0}, LOR1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, v1

    :goto_0
    invoke-virtual {v3, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    return-object p1

    :catchall_1
    move-exception p1

    move-object v0, v1

    :goto_1
    invoke-virtual {v3, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    throw p1
.end method

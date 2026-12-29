.class public final LV61;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

.field public final synthetic h:Landroid/content/Context;

.field public final synthetic i:LJs2;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;Landroid/content/Context;LJs2;LyF;)V
    .locals 0

    iput-object p1, p0, LV61;->g:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

    iput-object p2, p0, LV61;->h:Landroid/content/Context;

    iput-object p3, p0, LV61;->i:LJs2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LV61;

    iget-object v0, p0, LV61;->h:Landroid/content/Context;

    iget-object v1, p0, LV61;->i:LJs2;

    iget-object v2, p0, LV61;->g:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

    invoke-direct {p1, v2, v0, v1, p2}, LV61;-><init>(Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;Landroid/content/Context;LJs2;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LV61;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LV61;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LV61;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LV61;->f:I

    iget-object v2, p0, LV61;->g:Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;

    iget-object v3, p0, LV61;->h:Landroid/content/Context;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v5, p0, LV61;->f:I

    invoke-static {v2, v3, p0}, Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;->access$refreshAllWidgets(Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;Landroid/content/Context;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto/16 :goto_4

    :cond_3
    :goto_0
    iget-object p1, p0, LV61;->i:LJs2;

    iget-object p1, p1, LJs2;->c:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x0

    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LNs2;

    iget-object v7, v6, LNs2;->c:Ljava/lang/String;

    invoke-static {v7}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_4

    iget-object v7, v6, LNs2;->a:Ljava/lang/String;

    invoke-static {v3, v7}, LSs2;->b(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v7

    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    move-result v8

    if-nez v8, :cond_4

    :try_start_0
    new-instance v8, Ljava/net/URL;

    iget-object v6, v6, LNs2;->c:Ljava/lang/String;

    invoke-direct {v8, v6}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v6

    const-string v8, "null cannot be cast to non-null type java.net.HttpURLConnection"

    invoke-static {v6, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/net/HttpURLConnection;

    const/16 v8, 0x3a98

    invoke-virtual {v6, v8}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v6, v8}, Ljava/net/URLConnection;->setReadTimeout(I)V

    invoke-virtual {v6}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v9, Ljava/io/FileOutputStream;

    invoke-direct {v9, v7}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v9, v7}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v9, 0x2000

    invoke-static {v8, v7, v9}, LFB1;->T(Ljava/io/InputStream;Ljava/io/OutputStream;I)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-interface {v7}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-interface {v8}, Ljava/io/Closeable;->close()V

    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move v1, v5

    goto :goto_1

    :catchall_0
    move-exception v6

    goto :goto_3

    :catchall_1
    move-exception v6

    goto :goto_2

    :catchall_2
    move-exception v6

    :try_start_5
    throw v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception v9

    :try_start_6
    invoke-static {v7, v6}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_2
    :try_start_7
    throw v6
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_4
    move-exception v7

    :try_start_8
    invoke-static {v8, v6}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v7
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :goto_3
    invoke-static {v6}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    goto :goto_1

    :cond_5
    if-eqz v1, :cond_6

    iput v4, p0, LV61;->f:I

    invoke-static {v2, v3, p0}, Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;->access$refreshAllWidgets(Lcom/app/gamebooster/turbomodule/widget/NativeWidgetModule;Landroid/content/Context;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_4
    return-object v0

    :cond_6
    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

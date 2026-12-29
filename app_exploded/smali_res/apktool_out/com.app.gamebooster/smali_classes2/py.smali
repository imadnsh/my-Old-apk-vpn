.class public final Lpy;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic f:I

.field public g:I

.field public synthetic h:[Ljava/lang/Object;

.field public final synthetic i:Lry;


# direct methods
.method public synthetic constructor <init>(LyF;Lry;I)V
    .locals 0

    iput p3, p0, Lpy;->f:I

    iput-object p2, p0, Lpy;->i:Lry;

    const/4 p2, 0x3

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lpy;->f:I

    check-cast p1, LSG;

    check-cast p2, [Ljava/lang/Object;

    check-cast p3, LyF;

    packed-switch v0, :pswitch_data_0

    new-instance p1, Lpy;

    iget-object v0, p0, Lpy;->i:Lry;

    const/4 v1, 0x1

    invoke-direct {p1, p3, v0, v1}, Lpy;-><init>(LyF;Lry;I)V

    iput-object p2, p1, Lpy;->h:[Ljava/lang/Object;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lpy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    new-instance p1, Lpy;

    iget-object v0, p0, Lpy;->i:Lry;

    const/4 v1, 0x0

    invoke-direct {p1, p3, v0, v1}, Lpy;-><init>(LyF;Lry;I)V

    iput-object p2, p1, Lpy;->h:[Ljava/lang/Object;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lpy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lpy;->f:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lpy;->g:I

    const/4 v2, 0x1

    iget-object v3, p0, Lpy;->i:Lry;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lpy;->h:[Ljava/lang/Object;

    const/4 v1, 0x0

    aget-object p1, p1, v1

    check-cast p1, Ljava/lang/String;

    :try_start_1
    invoke-virtual {v3}, Lry;->f()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    iget-object v4, v3, Lry;->c:Lv42;

    invoke-virtual {v4}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/io/File;

    iput v2, p0, Lpy;->g:I

    invoke-static {v1, p1, v4, p0}, LIK1;->T(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Ljava/io/File;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    check-cast p1, Landroid/content/ClipData;

    invoke-virtual {v3}, Lry;->e()Landroid/content/ClipboardManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v0, LTi2;->a:LTi2;

    :goto_1
    return-object v0

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    instance-of v0, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    new-instance v0, Lexpo/modules/clipboard/CopyFailureException;

    const-string v1, "Failed to save image into clipboard"

    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p1, v0

    :goto_3
    throw p1

    :pswitch_0
    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lpy;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_5

    if-ne v1, v2, :cond_4

    :try_start_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception p1

    goto :goto_8

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lpy;->h:[Ljava/lang/Object;

    const/4 v1, 0x0

    aget-object p1, p1, v1

    check-cast p1, Lexpo/modules/clipboard/GetImageOptions;

    iget-object v3, p0, Lpy;->i:Lry;

    invoke-virtual {v3}, Lry;->e()Landroid/content/ClipboardManager;

    move-result-object v4

    invoke-virtual {v3}, Lry;->e()Landroid/content/ClipboardManager;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    move-result-object v5

    if-eqz v5, :cond_6

    const-string v1, "image/*"

    invoke-virtual {v5, v1}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v1

    :cond_6
    const/4 v5, 0x0

    if-eqz v1, :cond_7

    goto :goto_4

    :cond_7
    move-object v4, v5

    :goto_4
    if-eqz v4, :cond_8

    invoke-static {v3, v4}, Lry;->d(Lry;Landroid/content/ClipboardManager;)Landroid/content/ClipData$Item;

    move-result-object v1

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    move-result-object v1

    goto :goto_5

    :cond_8
    move-object v1, v5

    :goto_5
    if-nez v1, :cond_9

    move-object v0, v5

    goto :goto_7

    :cond_9
    :try_start_3
    invoke-virtual {v3}, Lry;->f()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v3

    iput v2, p0, Lpy;->g:I

    invoke-static {v3, v1, p1, p0}, LIK1;->h0(Lcom/facebook/react/bridge/ReactApplicationContext;Landroid/net/Uri;Lexpo/modules/clipboard/GetImageOptions;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto :goto_7

    :cond_a
    :goto_6
    check-cast p1, LLr0;

    invoke-virtual {p1}, LLr0;->a()Landroid/os/Bundle;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_7
    return-object v0

    :goto_8
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    instance-of v0, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez v0, :cond_c

    instance-of v0, p1, Ljava/lang/SecurityException;

    if-eqz v0, :cond_b

    new-instance v0, Lexpo/modules/clipboard/NoPermissionException;

    check-cast p1, Ljava/lang/SecurityException;

    const-string v1, "App has no permission to read this clipboard item"

    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_9
    move-object p1, v0

    goto :goto_a

    :cond_b
    new-instance v0, Lexpo/modules/clipboard/PasteFailureException;

    const-string v1, "Failed to get image from clipboard"

    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_9

    :cond_c
    :goto_a
    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

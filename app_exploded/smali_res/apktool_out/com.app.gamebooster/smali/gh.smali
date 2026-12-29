.class public final Lgh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ln11;


# direct methods
.method public synthetic constructor <init>(Ln11;I)V
    .locals 0

    iput p2, p0, Lgh;->a:I

    iput-object p1, p0, Lgh;->b:Ln11;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    iget v1, v0, Lgh;->a:I

    const-string v3, "<destruct>"

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    const-string v7, "<unused var>"

    sget-object v8, LTi2;->a:LTi2;

    iget-object v9, v0, Lgh;->b:Ln11;

    const-string v10, "promise"

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, LZ02;

    invoke-virtual {v9}, Ln11;->b()Lhg;

    move-result-object v1

    invoke-virtual {v1}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    if-eqz v3, :cond_0

    move-object v1, v3

    :cond_0
    new-instance v3, LHU1;

    new-instance v4, LfC2;

    invoke-direct {v4, v1}, LfC2;-><init>(Landroid/content/Context;)V

    invoke-direct {v3, v4}, LHU1;-><init>(LfC2;)V

    invoke-virtual {v3}, LHU1;->n()Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    const-string v4, "requestReviewFlow(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LX5;

    const/16 v5, 0xe

    invoke-direct {v4, v2, v3, v9, v5}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, v4}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    return-object v8

    :cond_1
    new-instance v1, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;

    invoke-direct {v1}, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;-><init>()V

    throw v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v13, p2

    check-cast v13, Lkt1;

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v13, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v2, v1, v6

    aget-object v3, v1, v5

    aget-object v1, v1, v4

    check-cast v1, Lcom/facebook/react/bridge/ReadableArray;

    check-cast v3, Ljava/lang/String;

    check-cast v2, Ljava/lang/String;

    instance-of v4, v13, Lexpo/modules/kotlin/jni/PromiseImpl;

    if-eqz v4, :cond_2

    new-instance v14, LV;

    move-object v4, v13

    check-cast v4, Lexpo/modules/kotlin/jni/PromiseImpl;

    invoke-virtual {v4}, Lexpo/modules/kotlin/jni/PromiseImpl;->g()Lexpo/modules/kotlin/jni/JavaCallback;

    move-result-object v16

    const/16 v20, 0x0

    const/16 v21, 0xb

    const/4 v15, 0x1

    const-class v17, Lexpo/modules/kotlin/jni/JavaCallback;

    const-string v18, "invoke"

    const-string v19, "invoke(Ljava/lang/Object;)V"

    invoke-direct/range {v14 .. v21}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_0

    :cond_2
    new-instance v11, LV;

    const/16 v17, 0x0

    const/16 v18, 0xc

    const/4 v12, 0x1

    const-class v14, Lkt1;

    const-string v15, "resolve"

    const-string v16, "resolve(Ljava/lang/Object;)V"

    invoke-direct/range {v11 .. v18}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v14, v11

    :goto_0
    new-instance v4, Llt1;

    invoke-direct {v4, v14, v13}, Llt1;-><init>(Lkotlin/jvm/functions/Function1;Lkt1;)V

    check-cast v9, Li61;

    invoke-virtual {v9}, Ln11;->b()Lhg;

    move-result-object v5

    iget-object v5, v5, Lhg;->h:Ljava/lang/ref/WeakReference;

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lexpo/modules/adapters/react/NativeModulesProxy;

    if-eqz v5, :cond_3

    invoke-virtual {v5, v2, v3, v1, v4}, Lexpo/modules/adapters/react/NativeModulesProxy;->callMethod(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V

    return-object v8

    :cond_3
    new-instance v1, Lexpo/modules/kotlin/exception/UnexpectedException;

    const-string v2, "The legacy modules proxy holder has been lost"

    invoke-direct {v1, v2}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v7, p2

    check-cast v7, Lkt1;

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-object v3, v1, v6

    aget-object v10, v1, v5

    aget-object v4, v1, v4

    const/4 v11, 0x3

    aget-object v1, v1, v11

    move-object v12, v1

    check-cast v12, [B

    check-cast v4, Lexpo/modules/fetch/NativeRequestInit;

    check-cast v10, Ljava/net/URL;

    check-cast v3, Lexpo/modules/fetch/NativeRequest;

    check-cast v9, Lz40;

    iget-object v1, v9, Lz40;->c:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lokhttp3/OkHttpClient;

    iget-object v9, v3, Lexpo/modules/fetch/NativeRequest;->c:Lexpo/modules/fetch/NativeResponse;

    const-string v11, "client"

    invoke-static {v1, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "url"

    invoke-static {v10, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "requestInit"

    invoke-static {v4, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;

    move-result-object v1

    invoke-virtual {v4}, Lexpo/modules/fetch/NativeRequestInit;->getCredentials()Lexpo/modules/fetch/NativeRequestCredentials;

    move-result-object v11

    sget-object v13, Lexpo/modules/fetch/NativeRequestCredentials;->INCLUDE:Lexpo/modules/fetch/NativeRequestCredentials;

    if-eq v11, v13, :cond_4

    sget-object v11, Lokhttp3/CookieJar;->NO_COOKIES:Lokhttp3/CookieJar;

    invoke-virtual {v1, v11}, Lokhttp3/OkHttpClient$Builder;->cookieJar(Lokhttp3/CookieJar;)Lokhttp3/OkHttpClient$Builder;

    :cond_4
    invoke-virtual {v4}, Lexpo/modules/fetch/NativeRequestInit;->getRedirect()Lexpo/modules/fetch/NativeRequestRedirect;

    move-result-object v11

    sget-object v13, Lexpo/modules/fetch/NativeRequestRedirect;->FOLLOW:Lexpo/modules/fetch/NativeRequestRedirect;

    if-eq v11, v13, :cond_5

    invoke-virtual {v1, v6}, Lokhttp3/OkHttpClient$Builder;->followRedirects(Z)Lokhttp3/OkHttpClient$Builder;

    invoke-virtual {v1, v6}, Lokhttp3/OkHttpClient$Builder;->followSslRedirects(Z)Lokhttp3/OkHttpClient$Builder;

    :cond_5
    invoke-virtual {v1}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v1

    invoke-virtual {v4}, Lexpo/modules/fetch/NativeRequestInit;->getRedirect()Lexpo/modules/fetch/NativeRequestRedirect;

    move-result-object v11

    iput-object v11, v9, Lexpo/modules/fetch/NativeResponse;->i:Lexpo/modules/fetch/NativeRequestRedirect;

    invoke-virtual {v4}, Lexpo/modules/fetch/NativeRequestInit;->getHeaders()Ljava/util/List;

    move-result-object v11

    const-string v13, "<this>"

    invoke-static {v11, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v13, Lokhttp3/Headers$Builder;

    invoke-direct {v13}, Lokhttp3/Headers$Builder;-><init>()V

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_6

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lkotlin/Pair;

    iget-object v15, v14, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v14, v14, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v13, v15, v14}, Lokhttp3/Headers$Builder;->add(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Headers$Builder;

    goto :goto_1

    :cond_6
    invoke-virtual {v13}, Lokhttp3/Headers$Builder;->build()Lokhttp3/Headers;

    move-result-object v11

    const-string v13, "Content-Type"

    invoke-virtual {v11, v13}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_7

    sget-object v14, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    invoke-virtual {v14, v13}, Lokhttp3/MediaType$Companion;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    move-result-object v13

    goto :goto_2

    :cond_7
    const/4 v13, 0x0

    :goto_2
    if-eqz v12, :cond_8

    move-object v14, v11

    sget-object v11, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    const/16 v16, 0x6

    const/16 v17, 0x0

    move-object v15, v14

    const/4 v14, 0x0

    move-object/from16 v18, v15

    const/4 v15, 0x0

    move-object/from16 v2, v18

    invoke-static/range {v11 .. v17}, Lokhttp3/RequestBody$Companion;->create$default(Lokhttp3/RequestBody$Companion;[BLokhttp3/MediaType;IIILjava/lang/Object;)Lokhttp3/RequestBody;

    move-result-object v11

    if-nez v11, :cond_a

    goto :goto_3

    :cond_8
    move-object v2, v11

    :goto_3
    sget-object v11, LpY0;->c:[Ljava/lang/String;

    invoke-virtual {v4}, Lexpo/modules/fetch/NativeRequestInit;->getMethod()Ljava/lang/String;

    move-result-object v12

    invoke-static {v11, v12}, Lli;->d0([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    sget-object v14, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    new-array v15, v5, [B

    aput-byte v6, v15, v6

    const/16 v19, 0x6

    const/16 v20, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v16, v13

    invoke-static/range {v14 .. v20}, Lokhttp3/RequestBody$Companion;->create$default(Lokhttp3/RequestBody$Companion;[BLokhttp3/MediaType;IIILjava/lang/Object;)Lokhttp3/RequestBody;

    move-result-object v5

    move-object/from16 v19, v5

    goto :goto_4

    :cond_9
    const/16 v19, 0x0

    :goto_4
    move-object/from16 v11, v19

    :cond_a
    new-instance v5, Lokhttp3/Request$Builder;

    invoke-direct {v5}, Lokhttp3/Request$Builder;-><init>()V

    invoke-virtual {v5, v2}, Lokhttp3/Request$Builder;->headers(Lokhttp3/Headers;)Lokhttp3/Request$Builder;

    move-result-object v2

    invoke-virtual {v4}, Lexpo/modules/fetch/NativeRequestInit;->getMethod()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4, v11}, Lokhttp3/Request$Builder;->method(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    move-result-object v2

    invoke-virtual {v10}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v4

    const-string v5, "file"

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_b

    new-instance v4, Ljava/net/URL;

    invoke-virtual {v10}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v5

    const-string v6, "http://filesystem.local"

    invoke-static {v6, v5}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    move-object v10, v4

    :cond_b
    invoke-virtual {v2, v10}, Lokhttp3/Request$Builder;->url(Ljava/net/URL;)Lokhttp3/Request$Builder;

    move-result-object v2

    invoke-virtual {v2}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v2

    iget-object v4, v3, Lexpo/modules/fetch/NativeRequest;->d:LqH1;

    iput-object v2, v4, LqH1;->a:Lokhttp3/Request;

    invoke-virtual {v1, v2}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v1

    iput-object v1, v3, Lexpo/modules/fetch/NativeRequest;->e:Lokhttp3/Call;

    if-eqz v1, :cond_c

    invoke-interface {v1, v9}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    :cond_c
    sget-object v1, LfI1;->b:LfI1;

    filled-new-array {v1}, [LfI1;

    move-result-object v1

    invoke-virtual {v9, v1}, Lexpo/modules/fetch/NativeResponse;->e([LfI1;)Z

    move-result v1

    if-eqz v1, :cond_d

    goto :goto_5

    :cond_d
    sget-object v1, LfI1;->c:LfI1;

    invoke-virtual {v9, v1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    :goto_5
    iget-object v1, v3, Lexpo/modules/fetch/NativeRequest;->c:Lexpo/modules/fetch/NativeResponse;

    sget-object v2, LfI1;->d:LfI1;

    sget-object v4, LfI1;->h:LfI1;

    filled-new-array {v2, v4}, [LfI1;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    new-instance v4, Ld2;

    const/4 v5, 0x5

    invoke-direct {v4, v5, v7, v3}, Ld2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2, v4}, Lexpo/modules/fetch/NativeResponse;->h(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    return-object v8

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/String;

    check-cast v9, LbT;

    invoke-virtual {v9}, LbT;->d()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    return-object v8

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v1

    check-cast v9, Lexpo/modules/crypto/b;

    invoke-static {v9, v1}, Lexpo/modules/crypto/b;->e(Lexpo/modules/crypto/b;I)Ljava/lang/String;

    return-object v8

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/String;

    check-cast v9, LWF;

    invoke-virtual {v9}, Ln11;->b()Lhg;

    move-result-object v1

    invoke-virtual {v1}, Lhg;->c()Landroid/app/Activity;

    move-result-object v1

    instance-of v2, v1, Lcom/facebook/react/ReactActivity;

    if-eqz v2, :cond_e

    move-object v2, v1

    check-cast v2, Lcom/facebook/react/ReactActivity;

    goto :goto_6

    :cond_e
    const/4 v2, 0x0

    :goto_6
    if-nez v2, :cond_f

    goto :goto_7

    :cond_f
    iget-object v1, v2, Lcom/facebook/react/ReactActivity;->c:Lzy1;

    invoke-virtual {v1}, Lzy1;->getReactDelegate()Lhz1;

    move-result-object v1

    if-nez v1, :cond_10

    goto :goto_7

    :cond_10
    invoke-virtual {v1}, Lhz1;->e()V

    :goto_7
    return-object v8

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lexpo/modules/clipboard/GetStringOptions;

    check-cast v9, Lry;

    invoke-virtual {v9}, Lry;->e()Landroid/content/ClipboardManager;

    move-result-object v1

    invoke-static {v9, v1}, Lry;->d(Lry;Landroid/content/ClipboardManager;)Landroid/content/ClipData$Item;

    move-result-object v1

    invoke-virtual {v2}, Lexpo/modules/clipboard/GetStringOptions;->getPreferredFormat()Lexpo/modules/clipboard/StringFormat;

    move-result-object v2

    sget-object v3, Lny;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    if-eq v2, v5, :cond_12

    if-ne v2, v4, :cond_11

    if-eqz v1, :cond_14

    invoke-virtual {v9}, Lry;->f()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/ClipData$Item;->coerceToHtmlText(Landroid/content/Context;)Ljava/lang/String;

    goto :goto_8

    :cond_11
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_12
    if-eqz v1, :cond_14

    invoke-virtual {v9}, Lry;->f()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    sget-object v3, Lsy;->a:Ljava/lang/String;

    invoke-virtual {v1}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    if-nez v3, :cond_13

    invoke-virtual {v1}, Landroid/content/ClipData$Item;->getHtmlText()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_13

    invoke-virtual {v1}, Landroid/content/ClipData$Item;->getHtmlText()Ljava/lang/String;

    move-result-object v1

    const-string v2, "getHtmlText(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object v1

    const-string v2, "fromHtml(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    new-array v2, v2, [C

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    invoke-static {v1, v6, v3, v2, v6}, Landroid/text/TextUtils;->getChars(Ljava/lang/CharSequence;II[CI)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/String;-><init>([C)V

    goto :goto_8

    :cond_13
    invoke-virtual {v1, v2}, Landroid/content/ClipData$Item;->coerceToText(Landroid/content/Context;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    :cond_14
    :goto_8
    return-object v8

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, [Ljava/lang/Object;

    move-object/from16 v2, p2

    check-cast v2, Lkt1;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    check-cast v9, Ljh;

    invoke-virtual {v9}, Ljh;->d()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v3

    invoke-static {v3}, Lcom/android/installreferrer/api/InstallReferrerClient;->newBuilder(Landroid/content/Context;)Lcom/android/installreferrer/api/InstallReferrerClient$Builder;

    move-result-object v3

    invoke-virtual {v3}, Lcom/android/installreferrer/api/InstallReferrerClient$Builder;->build()Lcom/android/installreferrer/api/InstallReferrerClient;

    move-result-object v3

    new-instance v4, LHS;

    invoke-direct {v4, v3, v1, v2}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Lcom/android/installreferrer/api/InstallReferrerClient;->startConnection(Lcom/android/installreferrer/api/InstallReferrerStateListener;)V

    return-object v8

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

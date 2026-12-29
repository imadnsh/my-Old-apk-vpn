.class public final synthetic Lv40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz40;


# direct methods
.method public synthetic constructor <init>(Lz40;I)V
    .locals 0

    iput p2, p0, Lv40;->a:I

    iput-object p1, p0, Lv40;->b:Lz40;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lv40;->a:I

    iget-object v1, p0, Lv40;->b:Lz40;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v0

    iget-object v0, v0, Lhg;->f:LuF;

    iget-object v0, v0, LuF;->a:LHG;

    new-instance v1, LOG;

    const-string v2, "expo.modules.fetch.CoroutineScope"

    invoke-direct {v1, v2}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, v1, Lz40;->c:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lokhttp3/OkHttpClient;

    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->cookieJar()Lokhttp3/CookieJar;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LKF;

    return-object v0

    :pswitch_1
    new-instance v0, LDc0;

    invoke-virtual {v1}, Lz40;->d()Lcom/facebook/react/bridge/ReactContext;

    invoke-direct {v0}, Ljava/net/CookieHandler;-><init>()V

    return-object v0

    :pswitch_2
    invoke-virtual {v1}, Lz40;->d()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    invoke-static {v0}, LEd1;->a(Landroid/content/Context;)Lokhttp3/OkHttpClient;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    new-instance v2, LFd1;

    invoke-virtual {v1}, Lz40;->d()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    invoke-direct {v2, v1}, LFd1;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    invoke-virtual {v0, v2}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

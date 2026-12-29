.class final Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.utils.AdIdRetriever$getAdIdIfAvailable$1"
    f = "AdIdRetriever.kt"
    l = {
        0x20,
        0x24,
        0x28,
        0x2c,
        0x2f,
        0x34,
        0x3f
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/AdIdRetriever;->getAdIdIfAvailable()Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LA90;",
        "",
        "LTi2;",
        "<anonymous>",
        "(LA90;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/utils/AdIdRetriever;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/utils/AdIdRetriever;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/utils/AdIdRetriever;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;

    iget-object v1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-direct {v0, v1, p2}, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;-><init>(Lcom/adapty/internal/utils/AdIdRetriever;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LA90;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->invoke(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    const-string v2, ""

    sget-object v3, LTi2;->a:LTi2;

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_3
    iget-object v1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    check-cast v1, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_6
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :pswitch_7
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LA90;

    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getDisabled$p(Lcom/adapty/internal/utils/AdIdRetriever;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    iput p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    invoke-interface {v1, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto/16 :goto_5

    :cond_0
    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getCacheRepository$p(Lcom/adapty/internal/utils/AdIdRetriever;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getExternalAnalyticsEnabled()Ljava/lang/Boolean;

    move-result-object p1

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x2

    iput p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    invoke-interface {v1, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto/16 :goto_5

    :cond_1
    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getCachedAdvertisingId$p(Lcom/adapty/internal/utils/AdIdRetriever;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    const/4 v2, 0x3

    iput v2, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto/16 :goto_5

    :cond_2
    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getAdIdSemaphore$p(Lcom/adapty/internal/utils/AdIdRetriever;)LaQ1;

    move-result-object p1

    iput-object v1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v4, 0x4

    iput v4, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, p0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto/16 :goto_5

    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getCacheRepository$p(Lcom/adapty/internal/utils/AdIdRetriever;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getExternalAnalyticsEnabled()Ljava/lang/Boolean;

    move-result-object p1

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    const/4 v4, 0x0

    if-eqz p1, :cond_4

    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getAdIdSemaphore$p(Lcom/adapty/internal/utils/AdIdRetriever;)LaQ1;

    move-result-object p1

    check-cast p1, LdQ1;

    invoke-virtual {p1}, LdQ1;->c()V

    iput-object v4, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 p1, 0x5

    iput p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    invoke-interface {v1, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto/16 :goto_5

    :cond_4
    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getCachedAdvertisingId$p(Lcom/adapty/internal/utils/AdIdRetriever;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object v2, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {v2}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getAdIdSemaphore$p(Lcom/adapty/internal/utils/AdIdRetriever;)LaQ1;

    move-result-object v2

    check-cast v2, LdQ1;

    invoke-virtual {v2}, LdQ1;->c()V

    iput-object v4, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v2, 0x6

    iput v2, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto :goto_5

    :cond_5
    iget-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    :try_start_0
    invoke-static {p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getAppContext$p(Lcom/adapty/internal/utils/AdIdRetriever;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_1

    :cond_6
    move-object p1, v4

    :goto_1
    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_7
    move-object p1, v4

    goto :goto_3

    :goto_2
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_3
    instance-of v5, p1, LiI1;

    if-eqz v5, :cond_8

    move-object p1, v4

    :cond_8
    check-cast p1, Ljava/lang/String;

    iget-object v5, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {v5, p1}, Lcom/adapty/internal/utils/AdIdRetriever;->access$setCachedAdvertisingId$p(Lcom/adapty/internal/utils/AdIdRetriever;Ljava/lang/String;)V

    iget-object v5, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-static {v5}, Lcom/adapty/internal/utils/AdIdRetriever;->access$getAdIdSemaphore$p(Lcom/adapty/internal/utils/AdIdRetriever;)LaQ1;

    move-result-object v5

    check-cast v5, LdQ1;

    invoke-virtual {v5}, LdQ1;->c()V

    if-nez p1, :cond_9

    goto :goto_4

    :cond_9
    move-object v2, p1

    :goto_4
    iput-object v4, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 p1, 0x7

    iput p1, p0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;->label:I

    invoke-interface {v1, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    :goto_5
    return-object v0

    :cond_a
    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

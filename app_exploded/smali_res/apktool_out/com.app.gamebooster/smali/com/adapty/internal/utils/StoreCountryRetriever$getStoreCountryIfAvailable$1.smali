.class final Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1"
    f = "StoreCountryRetriever.kt"
    l = {
        0x1f,
        0x20,
        0x28,
        0x2c,
        0x2f,
        0x33
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/StoreCountryRetriever;->getStoreCountryIfAvailable(Z)Ly90;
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
.field final synthetic $forceUpdate:Z

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;


# direct methods
.method public constructor <init>(ZLcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/adapty/internal/utils/StoreCountryRetriever;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-boolean p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->$forceUpdate:Z

    iput-object p2, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;

    iget-boolean v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->$forceUpdate:Z

    iget-object v2, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-direct {v0, v1, v2, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;-><init>(ZLcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->invoke(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x0

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :pswitch_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :pswitch_2
    iget-object v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    check-cast v1, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :pswitch_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :pswitch_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :pswitch_5
    iget-object v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    check-cast v1, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_6
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LA90;

    iget-boolean p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->$forceUpdate:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)LaQ1;

    move-result-object p1

    iput-object v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v4, 0x1

    iput v4, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, p0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_0

    goto/16 :goto_6

    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getStoreManager$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)Lcom/adapty/internal/data/cloud/StoreManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/StoreManager;->getStoreCountry()Ly90;

    move-result-object p1

    new-instance v4, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$invokeSuspend$$inlined$map$1;

    invoke-direct {v4, p1}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$invokeSuspend$$inlined$map$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$2;

    invoke-direct {p1, v3}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$2;-><init>(LyF;)V

    new-instance v5, LJ90;

    invoke-direct {v5, v4, p1}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance p1, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$3;

    iget-object v4, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-direct {p1, v4, v3}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$3;-><init>(Lcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V

    iput-object v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v3, 0x2

    iput v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    instance-of v3, v1, Lsa2;

    if-nez v3, :cond_3

    new-instance v3, LQ90;

    const/4 v4, 0x5

    invoke-direct {v3, v1, p1, v4}, LQ90;-><init>(LA90;Lkotlin/jvm/functions/Function2;I)V

    invoke-virtual {v5, v3, p0}, LJ90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_2

    goto :goto_2

    :cond_2
    move-object p1, v2

    :goto_2
    if-ne p1, v0, :cond_a

    goto/16 :goto_6

    :cond_3
    check-cast v1, Lsa2;

    iget-object p1, v1, Lsa2;->a:Ljava/lang/Throwable;

    throw p1

    :cond_4
    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getCachedStoreCountry$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_5

    const/4 v3, 0x3

    iput v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto/16 :goto_6

    :cond_5
    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)LaQ1;

    move-result-object p1

    iput-object v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v4, 0x4

    iput v4, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, p0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_6

    :cond_6
    :goto_3
    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getCachedStoreCountry$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_7

    iget-object v4, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {v4}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)LaQ1;

    move-result-object v4

    check-cast v4, LdQ1;

    invoke-virtual {v4}, LdQ1;->c()V

    iput-object v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v3, 0x5

    iput v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto :goto_6

    :cond_7
    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getStoreManager$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)Lcom/adapty/internal/data/cloud/StoreManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/StoreManager;->getStoreCountry()Ly90;

    move-result-object p1

    new-instance v4, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$invokeSuspend$$inlined$map$2;

    invoke-direct {v4, p1}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$invokeSuspend$$inlined$map$2;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$7;

    invoke-direct {p1, v3}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$7;-><init>(LyF;)V

    new-instance v5, LJ90;

    invoke-direct {v5, v4, p1}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance p1, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;

    iget-object v4, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-direct {p1, v4, v3}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;-><init>(Lcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V

    iput-object v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->L$0:Ljava/lang/Object;

    const/4 v3, 0x6

    iput v3, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->label:I

    instance-of v3, v1, Lsa2;

    if-nez v3, :cond_b

    new-instance v3, LQ90;

    const/4 v4, 0x5

    invoke-direct {v3, v1, p1, v4}, LQ90;-><init>(LA90;Lkotlin/jvm/functions/Function2;I)V

    invoke-virtual {v5, v3, p0}, LJ90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    goto :goto_4

    :cond_8
    move-object p1, v2

    :goto_4
    if-ne p1, v0, :cond_9

    goto :goto_5

    :cond_9
    move-object p1, v2

    :goto_5
    if-ne p1, v0, :cond_a

    :goto_6
    return-object v0

    :cond_a
    return-object v2

    :cond_b
    check-cast v1, Lsa2;

    iget-object p1, v1, Lsa2;->a:Ljava/lang/Throwable;

    throw p1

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

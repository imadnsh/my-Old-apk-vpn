.class final Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$8"
    f = "StoreCountryRetriever.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "country",
        "LTi2;",
        "<anonymous>",
        "(Ljava/lang/String;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/utils/StoreCountryRetriever;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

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

    new-instance v0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;

    iget-object v1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-direct {v0, v1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;-><init>(Lcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->invoke(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->L$0:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {v0, p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$setCachedStoreCountry$p(Lcom/adapty/internal/utils/StoreCountryRetriever;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1$8;->this$0:Lcom/adapty/internal/utils/StoreCountryRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)LaQ1;

    move-result-object p1

    check-cast p1, LdQ1;

    invoke-virtual {p1}, LdQ1;->c()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

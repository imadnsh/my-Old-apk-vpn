.class public final Lexpo/modules/fetch/NativeRequest;
.super Lexpo/modules/kotlin/sharedobjects/SharedObject;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "Lexpo/modules/fetch/NativeRequest;",
        "Lexpo/modules/kotlin/sharedobjects/SharedObject;",
        "expo_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final c:Lexpo/modules/fetch/NativeResponse;

.field public final d:LqH1;

.field public e:Lokhttp3/Call;


# direct methods
.method public constructor <init>(Lhg;Lexpo/modules/fetch/NativeResponse;)V
    .locals 1

    const-string v0, "response"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lhg;->b:LqK1;

    invoke-direct {p0, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;-><init>(LqK1;)V

    iput-object p2, p0, Lexpo/modules/fetch/NativeRequest;->c:Lexpo/modules/fetch/NativeResponse;

    new-instance p1, LqH1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    iput-object p2, p1, LqH1;->a:Lokhttp3/Request;

    iput-object p1, p0, Lexpo/modules/fetch/NativeRequest;->d:LqH1;

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 4

    iget-object v0, p0, Lexpo/modules/fetch/NativeRequest;->e:Lokhttp3/Call;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-interface {v0}, Lokhttp3/Call;->cancel()V

    iget-object v0, p0, Lexpo/modules/fetch/NativeRequest;->c:Lexpo/modules/fetch/NativeResponse;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lexpo/modules/fetch/FetchRequestCanceledException;

    invoke-direct {v1}, Lexpo/modules/fetch/FetchRequestCanceledException;-><init>()V

    iput-object v1, v0, Lexpo/modules/fetch/NativeResponse;->h:Ljava/lang/Exception;

    invoke-virtual {v0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v2

    sget-object v3, LfI1;->f:LfI1;

    if-ne v2, v3, :cond_1

    invoke-static {v1}, La61;->p0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "didFailWithError"

    invoke-virtual {v0, v2, v1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    sget-object v1, LfI1;->h:LfI1;

    invoke-virtual {v0, v1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    return-void
.end method

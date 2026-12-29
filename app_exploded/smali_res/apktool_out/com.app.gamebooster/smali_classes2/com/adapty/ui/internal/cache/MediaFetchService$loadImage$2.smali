.class final Lcom/adapty/ui/internal/cache/MediaFetchService$loadImage$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/cache/MediaFetchService;->loadImage(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LjI1;",
        "Ljava/io/File;",
        "result",
        "LTi2;",
        "invoke",
        "(Ljava/lang/Object;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $handleResult:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/cache/MediaFetchService$loadImage$2;->$handleResult:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LjI1;

    .line 2
    iget-object p1, p1, LjI1;->a:Ljava/lang/Object;

    .line 3
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/cache/MediaFetchService$loadImage$2;->invoke(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 4

    .line 4
    iget-object v0, p0, Lcom/adapty/ui/internal/cache/MediaFetchService$loadImage$2;->$handleResult:Lkotlin/jvm/functions/Function1;

    .line 5
    instance-of v1, p1, LiI1;

    if-nez v1, :cond_1

    .line 6
    :try_start_0
    check-cast p1, Ljava/io/File;

    if-eqz v0, :cond_0

    .line 7
    new-instance v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Uri;

    invoke-static {p1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object p1

    const-string v3, "fromFile(file)"

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Uri;-><init>(Landroid/net/Uri;)V

    const/4 p1, 0x2

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, p1, v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    return-void

    .line 8
    :goto_0
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_1
    return-void
.end method

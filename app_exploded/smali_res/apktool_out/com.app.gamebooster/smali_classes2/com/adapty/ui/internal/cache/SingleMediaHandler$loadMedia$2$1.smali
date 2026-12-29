.class final Lcom/adapty/ui/internal/cache/SingleMediaHandler$loadMedia$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/cache/SingleMediaHandler;->loadMedia(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adapty/ui/internal/cache/SingleMediaHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/cache/SingleMediaHandler;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/cache/SingleMediaHandler$loadMedia$2$1;->this$0:Lcom/adapty/ui/internal/cache/SingleMediaHandler;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/cache/SingleMediaHandler$loadMedia$2$1;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/cache/SingleMediaHandler$loadMedia$2$1;->this$0:Lcom/adapty/ui/internal/cache/SingleMediaHandler;

    invoke-static {v0}, Lcom/adapty/ui/internal/cache/SingleMediaHandler;->access$getUrl$p(Lcom/adapty/ui/internal/cache/SingleMediaHandler;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0xa

    invoke-static {v1, v0}, Lx12;->l1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "UI v4.0.2: #AdaptyMediaCache# media \"..."

    const-string v2, "\" retrieved from cache"

    .line 3
    invoke-static {v1, v0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.class public final Lcom/adapty/internal/crossplatform/CrossplatformHelper$special$$inlined$inject$crossplatform_release$default$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/internal/crossplatform/CrossplatformHelper;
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
        "\u0000\u0004\n\u0002\u0008\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0006\u0008\u0000\u0010\u0001\u0018\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "<anonymous>",
        "T",
        "invoke",
        "()Ljava/lang/Object;",
        "com/adapty/internal/crossplatform/ui/Dependencies$inject$1"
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
.field final synthetic $named:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/CrossplatformHelper$special$$inlined$inject$crossplatform_release$default$1;->$named:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/internal/crossplatform/CrossplatformHelper;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/internal/crossplatform/ui/Dependencies;->INSTANCE:Lcom/adapty/internal/crossplatform/ui/Dependencies;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/CrossplatformHelper$special$$inlined$inject$crossplatform_release$default$1;->$named:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/Dependencies;->getMap$crossplatform_release()Ljava/util/HashMap;

    move-result-object v0

    const-class v2, Lcom/adapty/internal/crossplatform/CrossplatformHelper;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/DIObject;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/DIObject;->provide()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

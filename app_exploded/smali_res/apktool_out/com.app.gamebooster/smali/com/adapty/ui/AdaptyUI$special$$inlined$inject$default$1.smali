.class public final Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI;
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
        "\u0000\u000c\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u0010\u0000\u001a\u0002H\u0001\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "<anonymous>",
        "T",
        "",
        "invoke",
        "()Ljava/lang/Object;",
        "com/adapty/internal/di/Dependencies$inject$1"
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

.field final synthetic $putIfAbsent:Lte0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lte0;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;->$named:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;->$putIfAbsent:Lte0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    iget-object v1, p0, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;->$named:Ljava/lang/String;

    iget-object v2, p0, Lcom/adapty/ui/AdaptyUI$special$$inlined$inject$default$1;->$putIfAbsent:Lte0;

    const-class v3, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    sget-object v4, LIF1;->a:LJF1;

    invoke-virtual {v4, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-virtual {v0, v1, v3, v2}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

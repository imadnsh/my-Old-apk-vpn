.class final Lcom/adapty/ui/AdaptyUI$initAllDeps$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyUI;->initAllDeps()V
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
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;",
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
.field final synthetic $adaptyUiVideoAccessor:Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$initAllDeps$1;->$adaptyUiVideoAccessor:Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$initAllDeps$1;->$adaptyUiVideoAccessor:Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;->createVideoMapperFnOrNull()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .line 3
    sget-object v1, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;->Companion:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;

    invoke-virtual {v1, v0}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;->createDefault(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$initAllDeps$1;->invoke()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;

    move-result-object v0

    return-object v0
.end method

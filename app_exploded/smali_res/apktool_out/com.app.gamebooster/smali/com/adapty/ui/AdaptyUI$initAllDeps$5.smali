.class final Lcom/adapty/ui/AdaptyUI$initAllDeps$5;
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/AdaptyUI$initAllDeps$5;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/AdaptyUI$initAllDeps$5;

    invoke-direct {v0}, Lcom/adapty/ui/AdaptyUI$initAllDeps$5;-><init>()V

    sput-object v0, Lcom/adapty/ui/AdaptyUI$initAllDeps$5;->INSTANCE:Lcom/adapty/ui/AdaptyUI$initAllDeps$5;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$initAllDeps$5;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    sget-object v0, Lcom/adapty/ui/AdaptyUI;->INSTANCE:Lcom/adapty/ui/AdaptyUI;

    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 3
    const-class v2, Landroid/content/Context;

    .line 4
    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v3, 0x0

    .line 5
    invoke-virtual {v1, v3, v2, v3}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    .line 6
    invoke-static {v0, v1}, Lcom/adapty/ui/AdaptyUI;->access$contributeDepsOnAdaptyReady(Lcom/adapty/ui/AdaptyUI;Landroid/content/Context;)V

    return-void
.end method

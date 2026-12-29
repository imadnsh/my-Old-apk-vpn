.class final Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/onboardings/AdaptyOnboardingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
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
        "Lcom/adapty/internal/data/cloud/BrowserLauncher;",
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


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;

    invoke-direct {v0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;-><init>()V

    sput-object v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;->INSTANCE:Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/data/cloud/BrowserLauncher;
    .locals 4

    .line 2
    const-class v0, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    const/4 v1, 0x0

    .line 3
    :try_start_0
    sget-object v2, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 4
    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    .line 5
    invoke-virtual {v2, v1, v3, v1}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/data/cloud/BrowserLauncher;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    .line 6
    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    :goto_0
    invoke-static {v2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-nez v3, :cond_0

    goto :goto_1

    .line 7
    :cond_0
    instance-of v2, v3, Ljava/lang/NullPointerException;

    if-eqz v2, :cond_1

    .line 8
    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v3, Lcom/adapty/ui/internal/utils/UtilsKt$withAdaptyUIActivated$2$1;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$withAdaptyUIActivated$2$1;

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    .line 9
    invoke-static {}, Lcom/adapty/ui/internal/utils/UtilsKt;->access$ensureAdaptyUIInitialized()V

    .line 10
    sget-object v2, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 11
    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    .line 12
    invoke-virtual {v2, v1, v0, v1}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    .line 13
    :goto_1
    check-cast v2, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    return-object v2

    .line 14
    :cond_1
    throw v3
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$browserLauncher$2;->invoke()Lcom/adapty/internal/data/cloud/BrowserLauncher;

    move-result-object v0

    return-object v0
.end method

.class public final Lcom/vungle/ads/internal/ilrd/c;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/ilrd/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/ilrd/c;

    invoke-direct {v0}, Lcom/vungle/ads/internal/ilrd/c;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/c;->a:Lcom/vungle/ads/internal/ilrd/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    const-string v0, "com.applovin.communicator.AppLovinCommunicatorMessage"

    const-string v1, "com.applovin.communicator.AppLovinCommunicatorSubscriber"

    const-string v2, "com.applovin.sdk.AppLovinSdk"

    const-string v3, "com.applovin.communicator.AppLovinCommunicator"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/vungle/ads/internal/ilrd/i;->a([Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

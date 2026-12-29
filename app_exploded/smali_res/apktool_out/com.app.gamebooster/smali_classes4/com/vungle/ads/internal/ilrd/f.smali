.class public final Lcom/vungle/ads/internal/ilrd/f;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/ilrd/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/ilrd/f;

    invoke-direct {v0}, Lcom/vungle/ads/internal/ilrd/f;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/f;->a:Lcom/vungle/ads/internal/ilrd/f;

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
    .locals 3

    const-string v0, "com.unity3d.mediation.impression.LevelPlayImpressionData"

    const-string v1, "com.unity3d.mediation.impression.LevelPlayImpressionDataListener"

    const-string v2, "com.unity3d.mediation.LevelPlay"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/vungle/ads/internal/ilrd/i;->a([Ljava/lang/String;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.class public final Lcom/vungle/ads/internal/ilrd/h;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/ilrd/h;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/ilrd/h;

    invoke-direct {v0}, Lcom/vungle/ads/internal/ilrd/h;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/h;->a:Lcom/vungle/ads/internal/ilrd/h;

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
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->a:Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->b()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.class public final Lcom/vungle/ads/internal/embeddedbrowser/l;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/embeddedbrowser/l;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/l;

    invoke-direct {v0}, Lcom/vungle/ads/internal/embeddedbrowser/l;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/l;->a:Lcom/vungle/ads/internal/embeddedbrowser/l;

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
    .locals 2

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-object v0
.end method

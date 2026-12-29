.class public final Lcom/vungle/ads/internal/presenter/p;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/presenter/p;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/presenter/p;

    invoke-direct {v0}, Lcom/vungle/ads/internal/presenter/p;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/presenter/p;->a:Lcom/vungle/ads/internal/presenter/p;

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

    new-instance v0, Lcom/vungle/ads/internal/util/q;

    invoke-direct {v0}, Lcom/vungle/ads/internal/util/q;-><init>()V

    return-object v0
.end method

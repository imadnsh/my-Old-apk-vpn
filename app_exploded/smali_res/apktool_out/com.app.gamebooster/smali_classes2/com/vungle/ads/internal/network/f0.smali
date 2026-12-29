.class public final Lcom/vungle/ads/internal/network/f0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final a:Lcom/vungle/ads/internal/network/f0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/network/f0;

    invoke-direct {v0}, Lcom/vungle/ads/internal/network/f0;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/network/f0;->a:Lcom/vungle/ads/internal/network/f0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    const-string v0, "Skipping invalid server-supplied header (name redacted)"

    return-object v0
.end method

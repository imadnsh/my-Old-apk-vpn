.class public final enum Lcom/vungle/ads/internal/embeddedbrowser/g;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lcom/vungle/ads/internal/embeddedbrowser/g;

.field public static final enum c:Lcom/vungle/ads/internal/embeddedbrowser/g;

.field public static final synthetic d:[Lcom/vungle/ads/internal/embeddedbrowser/g;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/g;

    const/4 v1, 0x0

    const-string v2, "advertiser"

    const-string v3, "ADVERTISER"

    invoke-direct {v0, v3, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/g;->b:Lcom/vungle/ads/internal/embeddedbrowser/g;

    new-instance v1, Lcom/vungle/ads/internal/embeddedbrowser/g;

    const/4 v2, 0x1

    const-string v3, "store"

    const-string v4, "STORE"

    invoke-direct {v1, v4, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/g;->c:Lcom/vungle/ads/internal/embeddedbrowser/g;

    filled-new-array {v0, v1}, [Lcom/vungle/ads/internal/embeddedbrowser/g;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/g;->d:[Lcom/vungle/ads/internal/embeddedbrowser/g;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/g;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/vungle/ads/internal/embeddedbrowser/g;
    .locals 1

    const-class v0, Lcom/vungle/ads/internal/embeddedbrowser/g;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/embeddedbrowser/g;

    return-object p0
.end method

.method public static values()[Lcom/vungle/ads/internal/embeddedbrowser/g;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/g;->d:[Lcom/vungle/ads/internal/embeddedbrowser/g;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/vungle/ads/internal/embeddedbrowser/g;

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/g;->a:Ljava/lang/String;

    return-object v0
.end method

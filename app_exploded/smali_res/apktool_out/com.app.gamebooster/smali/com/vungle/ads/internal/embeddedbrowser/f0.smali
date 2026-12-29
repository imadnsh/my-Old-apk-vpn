.class public final enum Lcom/vungle/ads/internal/embeddedbrowser/f0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

.field public static final enum c:Lcom/vungle/ads/internal/embeddedbrowser/f0;

.field public static final synthetic d:[Lcom/vungle/ads/internal/embeddedbrowser/f0;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/f0;

    const/4 v1, 0x0

    const-string v2, "template"

    const-string v3, "TEMPLATE"

    invoke-direct {v0, v3, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/f0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/f0;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    new-instance v1, Lcom/vungle/ads/internal/embeddedbrowser/f0;

    const/4 v2, 0x1

    const-string v3, "native"

    const-string v4, "NATIVE"

    invoke-direct {v1, v4, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/f0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/f0;->c:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    filled-new-array {v0, v1}, [Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/f0;->d:[Lcom/vungle/ads/internal/embeddedbrowser/f0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/f0;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/vungle/ads/internal/embeddedbrowser/f0;
    .locals 1

    const-class v0, Lcom/vungle/ads/internal/embeddedbrowser/f0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/embeddedbrowser/f0;

    return-object p0
.end method

.method public static values()[Lcom/vungle/ads/internal/embeddedbrowser/f0;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/f0;->d:[Lcom/vungle/ads/internal/embeddedbrowser/f0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/vungle/ads/internal/embeddedbrowser/f0;

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/f0;->a:Ljava/lang/String;

    return-object v0
.end method

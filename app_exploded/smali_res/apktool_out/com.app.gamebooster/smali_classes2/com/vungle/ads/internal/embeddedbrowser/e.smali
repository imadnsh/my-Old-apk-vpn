.class public final enum Lcom/vungle/ads/internal/embeddedbrowser/e;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lcom/vungle/ads/internal/embeddedbrowser/e;

.field public static final enum c:Lcom/vungle/ads/internal/embeddedbrowser/e;

.field public static final enum d:Lcom/vungle/ads/internal/embeddedbrowser/e;

.field public static final enum e:Lcom/vungle/ads/internal/embeddedbrowser/e;

.field public static final enum f:Lcom/vungle/ads/internal/embeddedbrowser/e;

.field public static final synthetic g:[Lcom/vungle/ads/internal/embeddedbrowser/e;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 8

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/e;

    const/4 v1, 0x0

    const-string v2, "click_url"

    const-string v3, "CLICK_URL"

    invoke-direct {v0, v3, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/e;->b:Lcom/vungle/ads/internal/embeddedbrowser/e;

    new-instance v1, Lcom/vungle/ads/internal/embeddedbrowser/e;

    const/4 v2, 0x1

    const-string v3, "redirect"

    const-string v4, "REDIRECT"

    invoke-direct {v1, v4, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lcom/vungle/ads/internal/embeddedbrowser/e;->c:Lcom/vungle/ads/internal/embeddedbrowser/e;

    new-instance v2, Lcom/vungle/ads/internal/embeddedbrowser/e;

    const/4 v3, 0x2

    const-string v4, "user_tap"

    const-string v5, "USER_TAP"

    invoke-direct {v2, v5, v3, v4}, Lcom/vungle/ads/internal/embeddedbrowser/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, Lcom/vungle/ads/internal/embeddedbrowser/e;->d:Lcom/vungle/ads/internal/embeddedbrowser/e;

    new-instance v3, Lcom/vungle/ads/internal/embeddedbrowser/e;

    const/4 v4, 0x3

    const-string v5, "custom_scheme"

    const-string v6, "CUSTOM_SCHEME"

    invoke-direct {v3, v6, v4, v5}, Lcom/vungle/ads/internal/embeddedbrowser/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lcom/vungle/ads/internal/embeddedbrowser/e;->e:Lcom/vungle/ads/internal/embeddedbrowser/e;

    new-instance v4, Lcom/vungle/ads/internal/embeddedbrowser/e;

    const/4 v5, 0x4

    const-string v6, "store_fallback"

    const-string v7, "STORE_FALLBACK"

    invoke-direct {v4, v7, v5, v6}, Lcom/vungle/ads/internal/embeddedbrowser/e;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, Lcom/vungle/ads/internal/embeddedbrowser/e;->f:Lcom/vungle/ads/internal/embeddedbrowser/e;

    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/vungle/ads/internal/embeddedbrowser/e;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/e;->g:[Lcom/vungle/ads/internal/embeddedbrowser/e;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/e;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/vungle/ads/internal/embeddedbrowser/e;
    .locals 1

    const-class v0, Lcom/vungle/ads/internal/embeddedbrowser/e;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/embeddedbrowser/e;

    return-object p0
.end method

.method public static values()[Lcom/vungle/ads/internal/embeddedbrowser/e;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/e;->g:[Lcom/vungle/ads/internal/embeddedbrowser/e;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/vungle/ads/internal/embeddedbrowser/e;

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/e;->a:Ljava/lang/String;

    return-object v0
.end method

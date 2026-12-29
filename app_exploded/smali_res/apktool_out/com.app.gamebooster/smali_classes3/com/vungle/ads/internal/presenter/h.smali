.class public final Lcom/vungle/ads/internal/presenter/h;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/presenter/u;

.field public final synthetic b:Lcom/vungle/ads/MraidTemplateError;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/presenter/u;Lcom/vungle/ads/MraidTemplateError;ZLjava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/presenter/h;->a:Lcom/vungle/ads/internal/presenter/u;

    iput-object p2, p0, Lcom/vungle/ads/internal/presenter/h;->b:Lcom/vungle/ads/MraidTemplateError;

    iput-boolean p3, p0, Lcom/vungle/ads/internal/presenter/h;->c:Z

    iput-object p4, p0, Lcom/vungle/ads/internal/presenter/h;->d:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/presenter/h;->a:Lcom/vungle/ads/internal/presenter/u;

    iget-object v1, p0, Lcom/vungle/ads/internal/presenter/h;->b:Lcom/vungle/ads/MraidTemplateError;

    iget-boolean v2, p0, Lcom/vungle/ads/internal/presenter/h;->c:Z

    iget-object v3, p0, Lcom/vungle/ads/internal/presenter/h;->d:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3}, Lcom/vungle/ads/internal/presenter/u;->a(Lcom/vungle/ads/VungleError;ZLjava/lang/String;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

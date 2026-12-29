.class public final Lcom/vungle/ads/internal/n1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lcom/vungle/ads/internal/r1;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/r1;)V
    .locals 0

    iput-object p1, p0, Lcom/vungle/ads/internal/n1;->a:Lcom/vungle/ads/internal/r1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-lez p1, :cond_0

    if-lez p2, :cond_0

    iget-object v0, p0, Lcom/vungle/ads/internal/n1;->a:Lcom/vungle/ads/internal/r1;

    int-to-float v1, p1

    int-to-float v2, p2

    div-float/2addr v1, v2

    iput v1, v0, Lcom/vungle/ads/internal/r1;->z:F

    iput p1, v0, Lcom/vungle/ads/internal/r1;->A:I

    iput p2, v0, Lcom/vungle/ads/internal/r1;->B:I

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

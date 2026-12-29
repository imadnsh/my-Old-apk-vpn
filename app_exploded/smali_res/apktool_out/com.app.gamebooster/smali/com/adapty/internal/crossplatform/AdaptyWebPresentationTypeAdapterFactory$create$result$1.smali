.class public final Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/models/AdaptyWebPresentation;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/models/AdaptyWebPresentation;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/models/AdaptyWebPresentation;",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/models/AdaptyWebPresentation;
    .locals 1

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    .line 3
    invoke-virtual {p1}, LPB0;->n()Ljava/lang/String;

    move-result-object p1

    .line 4
    const-string v0, "browser_in_app"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    return-object p1

    .line 5
    :cond_0
    const-string v0, "browser_out_app"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lcom/adapty/models/AdaptyWebPresentation;->ExternalBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/models/AdaptyWebPresentation;)V
    .locals 2

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p2, Lcom/adapty/models/AdaptyWebPresentation$InAppBrowser;

    if-eqz v0, :cond_0

    const-string p2, "browser_in_app"

    goto :goto_0

    .line 3
    :cond_0
    instance-of p2, p2, Lcom/adapty/models/AdaptyWebPresentation$ExternalBrowser;

    if-eqz p2, :cond_1

    const-string p2, "browser_out_app"

    .line 4
    :goto_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    new-instance v1, LlC0;

    invoke-direct {v1, p2}, LlC0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1, v1}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void

    .line 5
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/models/AdaptyWebPresentation;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/models/AdaptyWebPresentation;)V

    return-void
.end method

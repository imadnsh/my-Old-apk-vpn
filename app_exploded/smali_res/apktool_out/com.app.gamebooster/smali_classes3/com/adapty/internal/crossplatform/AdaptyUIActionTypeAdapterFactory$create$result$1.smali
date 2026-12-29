.class public final Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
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
        "com/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/ui/AdaptyUI$Action;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/ui/AdaptyUI$Action;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/ui/AdaptyUI$Action;",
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

.field final synthetic $webPresentationAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lpf2;Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;->$webPresentationAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/ui/AdaptyUI$Action;
    .locals 1

    .line 1
    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/ui/AdaptyUI$Action;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/ui/AdaptyUI$Action;)V
    .locals 5

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, LgC0;

    invoke-direct {v1}, LgC0;-><init>()V

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;->$webPresentationAdapter:Lpf2;

    .line 3
    sget-object v3, Lcom/adapty/ui/AdaptyUI$Action$Close;->INSTANCE:Lcom/adapty/ui/AdaptyUI$Action$Close;

    .line 4
    invoke-virtual {p2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    .line 5
    const-string v4, "type"

    if-eqz v3, :cond_0

    const-string p2, "close"

    invoke-virtual {v1, v4, p2}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 6
    :cond_0
    instance-of v3, p2, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;

    if-eqz v3, :cond_1

    .line 7
    const-string v3, "open_url"

    invoke-virtual {v1, v4, v3}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    check-cast p2, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;->getUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v0, v3}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;->getPresentation()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object p2

    invoke-virtual {v2, p2}, Lpf2;->toJsonTree(Ljava/lang/Object;)LPB0;

    move-result-object p2

    const-string v0, "open_in"

    invoke-virtual {v1, v0, p2}, LgC0;->o(Ljava/lang/String;LPB0;)V

    goto :goto_0

    .line 10
    :cond_1
    instance-of v2, p2, Lcom/adapty/ui/AdaptyUI$Action$Custom;

    if-eqz v2, :cond_2

    .line 11
    const-string v2, "custom"

    invoke-virtual {v1, v4, v2}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    check-cast p2, Lcom/adapty/ui/AdaptyUI$Action$Custom;

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$Action$Custom;->getCustomId()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, v0, p2}, LgC0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    :cond_2
    :goto_0
    iget-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {p2, p1, v1}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/ui/AdaptyUI$Action;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/ui/AdaptyUI$Action;)V

    return-void
.end method

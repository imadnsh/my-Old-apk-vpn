.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;
.super Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Image"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B)\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;",
        "imageAssetId",
        "",
        "attrs",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
        "actions",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V",
        "getImageAssetId$adapty_ui_release",
        "()Ljava/lang/String;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final imageAssetId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;)V"
        }
    .end annotation

    const-string v0, "imageAssetId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "actions"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p2, p3, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;->imageAssetId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 2
    sget-object p3, Ls00;->a:Ls00;

    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;-><init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getImageAssetId$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;->imageAssetId:Ljava/lang/String;

    return-object v0
.end method

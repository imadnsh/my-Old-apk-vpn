.class public abstract Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Item"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u00002\u00020\u0001:\u0003\u000c\r\u000eB!\u0008\u0004\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007R\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;",
        "",
        "attrs",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
        "actions",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V",
        "getActions$adapty_ui_release",
        "()Ljava/util/List;",
        "getAttrs$adapty_ui_release",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
        "Image",
        "Tag",
        "Text",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final attrs:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;


# direct methods
.method private constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->attrs:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->actions:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 3
    sget-object p2, Ls00;->a:Ls00;

    :cond_0
    const/4 p3, 0x0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getActions$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final getAttrs$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->attrs:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;

    return-object v0
.end method

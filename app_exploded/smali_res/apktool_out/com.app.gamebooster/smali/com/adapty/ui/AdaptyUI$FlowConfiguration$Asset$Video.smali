.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;
.super Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Video"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B/\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0002\u0010\tR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0016\u0010\u000c\u001a\u0004\u0018\u00010\r8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000b\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;",
        "source",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;",
        "vRes",
        "",
        "hRes",
        "customId",
        "",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;)V",
        "getHRes$adapty_ui_release",
        "()I",
        "ratio",
        "",
        "getRatio$adapty_ui_release",
        "()Ljava/lang/Float;",
        "getSource",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;",
        "getVRes$adapty_ui_release",
        "Source",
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
.field private final hRes:I

.field private final source:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;

.field private final vRes:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p4, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->source:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;

    .line 4
    iput p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->vRes:I

    .line 5
    iput p3, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->hRes:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 1
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getHRes$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->hRes:I

    return v0
.end method

.method public final getRatio$adapty_ui_release()Ljava/lang/Float;
    .locals 2

    iget v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->hRes:I

    if-lez v0, :cond_0

    iget v1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->vRes:I

    if-lez v1, :cond_0

    int-to-float v0, v0

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getSource()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->source:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;

    return-object v0
.end method

.method public final getVRes$adapty_ui_release()I
    .locals 1

    iget v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;->vRes:I

    return v0
.end method

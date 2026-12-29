.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;
.super Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Gradient"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;,
        Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014B1\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u0008X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;",
        "type",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;",
        "values",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;",
        "points",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;",
        "customId",
        "",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;Ljava/util/List;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;Ljava/lang/String;)V",
        "getPoints$adapty_ui_release",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;",
        "getType$adapty_ui_release",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;",
        "getValues$adapty_ui_release",
        "()Ljava/util/List;",
        "Points",
        "Type",
        "Value",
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
.field private final points:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;

.field private final type:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;

.field private final values:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;Ljava/util/List;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;",
            ">;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "values"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "points"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p4, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->type:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;

    .line 4
    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->values:Ljava/util/List;

    .line 5
    iput-object p3, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->points:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;Ljava/util/List;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;Ljava/util/List;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getPoints$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->points:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;

    return-object v0
.end method

.method public final getType$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->type:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;

    return-object v0
.end method

.method public final getValues$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->values:Ljava/util/List;

    return-object v0
.end method

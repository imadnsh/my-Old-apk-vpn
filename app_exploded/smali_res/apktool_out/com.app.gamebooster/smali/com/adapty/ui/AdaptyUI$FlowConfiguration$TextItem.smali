.class public final Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/AdaptyUI$FlowConfiguration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TextItem"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "",
        "value",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;",
        "fallback",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)V",
        "getFallback$adapty_ui_release",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;",
        "getValue$adapty_ui_release",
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
.field private final fallback:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

.field private final value:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->value:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->fallback:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    return-void
.end method


# virtual methods
.method public final getFallback$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->fallback:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    return-object v0
.end method

.method public final getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->value:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    return-object v0
.end method

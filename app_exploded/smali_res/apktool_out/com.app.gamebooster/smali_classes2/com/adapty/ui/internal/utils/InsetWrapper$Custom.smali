.class public final Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;
.super Lcom/adapty/ui/internal/utils/InsetWrapper;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/utils/InsetWrapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Custom"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;",
        "Lcom/adapty/ui/internal/utils/InsetWrapper;",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "insets",
        "<init>",
        "(Lcom/adapty/ui/AdaptyFlowInsets;)V",
        "LcR;",
        "density",
        "",
        "getBottom",
        "(LcR;)I",
        "LbJ0;",
        "layoutDirection",
        "getLeft",
        "(LcR;LbJ0;)I",
        "getRight",
        "getTop",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "Lcom/adapty/ui/AdaptyFlowInsets;",
        "getInsets$adapty_ui_release",
        "()Lcom/adapty/ui/AdaptyFlowInsets;",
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
.field private final insets:Lcom/adapty/ui/AdaptyFlowInsets;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyFlowInsets;)V
    .locals 1

    const-string v0, "insets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/utils/InsetWrapper;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const-class v1, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    const-string v0, "null cannot be cast to non-null type com.adapty.ui.internal.utils.InsetWrapper.Custom"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object p1, p1, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public getBottom(LcR;)I
    .locals 1

    const-string v0, "density"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowInsets;->getBottom()I

    move-result p1

    return p1
.end method

.method public final getInsets$adapty_ui_release()Lcom/adapty/ui/AdaptyFlowInsets;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    return-object v0
.end method

.method public getLeft(LcR;LbJ0;)I
    .locals 1

    const-string v0, "density"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "layoutDirection"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LbJ0;->b:LbJ0;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowInsets;->getEnd()I

    move-result p1

    return p1

    :cond_0
    iget-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowInsets;->getStart()I

    move-result p1

    return p1
.end method

.method public getRight(LcR;LbJ0;)I
    .locals 1

    const-string v0, "density"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "layoutDirection"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LbJ0;->b:LbJ0;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowInsets;->getStart()I

    move-result p1

    return p1

    :cond_0
    iget-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowInsets;->getEnd()I

    move-result p1

    return p1
.end method

.method public getTop(LcR;)I
    .locals 1

    const-string v0, "density"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyFlowInsets;->getTop()I

    move-result p1

    return p1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;->insets:Lcom/adapty/ui/AdaptyFlowInsets;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyFlowInsets;->hashCode()I

    move-result v0

    return v0
.end method

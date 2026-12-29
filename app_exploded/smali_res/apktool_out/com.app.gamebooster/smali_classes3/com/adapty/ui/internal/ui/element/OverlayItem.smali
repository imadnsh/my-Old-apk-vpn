.class public final Lcom/adapty/ui/internal/ui/element/OverlayItem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u0017\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\u0003H\u00c0\u0003\u00a2\u0006\u0002\u0008\u000cJ\u000e\u0010\r\u001a\u00020\u0005H\u00c0\u0003\u00a2\u0006\u0002\u0008\u000eJ\u001d\u0010\u000f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/OverlayItem;",
        "",
        "align",
        "Lcom/adapty/ui/internal/ui/attributes/Align;",
        "content",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;)V",
        "getAlign$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Align;",
        "getContent$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/element/UIElement;",
        "component1",
        "component1$adapty_ui_release",
        "component2",
        "component2$adapty_ui_release",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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
.field private final align:Lcom/adapty/ui/internal/ui/attributes/Align;

.field private final content:Lcom/adapty/ui/internal/ui/element/UIElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;)V
    .locals 1

    const-string v0, "align"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/element/OverlayItem;Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/element/OverlayItem;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/OverlayItem;->copy(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/OverlayItem;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    return-object v0
.end method

.method public final component2$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-object v0
.end method

.method public final copy(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;)Lcom/adapty/ui/internal/ui/element/OverlayItem;
    .locals 1

    const-string v0, "align"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/ui/element/OverlayItem;-><init>(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/UIElement;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/element/OverlayItem;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getAlign$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Align;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    return-object v0
.end method

.method public final getContent$adapty_ui_release()Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->align:Lcom/adapty/ui/internal/ui/attributes/Align;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/OverlayItem;->content:Lcom/adapty/ui/internal/ui/element/UIElement;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OverlayItem(align="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", content="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

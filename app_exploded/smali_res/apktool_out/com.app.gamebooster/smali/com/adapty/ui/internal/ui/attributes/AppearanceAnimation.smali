.class public final Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0080\u0008\u0018\u00002\u00020\u0001B%\u0012\u000c\u0010\u0002\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00030\u0005\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0003H\u00c6\u0003J\u0013\u0010\u000c\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00030\u0005H\u00c6\u0003J-\u0010\r\u001a\u00020\u00002\u000e\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00032\u0012\u0008\u0002\u0010\u0004\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00030\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0002\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u001b\u0010\u0004\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00030\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;",
        "",
        "background",
        "Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "content",
        "",
        "(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)V",
        "getBackground",
        "()Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "getContent",
        "()Ljava/util/List;",
        "component1",
        "component2",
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


# instance fields
.field private final background:Lcom/adapty/ui/internal/ui/attributes/Animation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;"
        }
    .end annotation
.end field

.field private final content:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "content"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->copy(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/adapty/ui/internal/ui/attributes/Animation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    return-object v0
.end method

.method public final component2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;)",
            "Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;"
        }
    .end annotation

    const-string v0, "content"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;-><init>(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getBackground()Lcom/adapty/ui/internal/ui/attributes/Animation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    return-object v0
.end method

.method public final getContent()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->background:Lcom/adapty/ui/internal/ui/attributes/Animation;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;->content:Ljava/util/List;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "AppearanceAnimation(background="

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

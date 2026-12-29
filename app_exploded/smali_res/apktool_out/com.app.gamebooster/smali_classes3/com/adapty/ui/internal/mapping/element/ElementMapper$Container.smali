.class public final Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/mapping/element/ElementMapper;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/mapping/element/ElementMapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Container"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0087\u0008\u0018\u00002\u00020\u0001B{\u0012r\u0010\u000e\u001an\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\u000c0\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J|\u0010\u0011\u001an\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\u000c0\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0086\u0001\u0010\u0013\u001a\u00020\u00002t\u0008\u0002\u0010\u000e\u001an\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\u000c0\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nH\u00d6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0008H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0083\u0001\u0010\u000e\u001an\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007j\u0002`\t\u0012\u0004\u0012\u00020\n\u0012$\u0012\"\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0003\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\u000c0\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u0012\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;",
        "Lcom/adapty/ui/internal/mapping/element/ElementMapper;",
        "Lkotlin/Function5;",
        "",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "",
        "",
        "Lcom/adapty/ui/internal/mapping/element/StateMap;",
        "",
        "Lkotlin/Function2;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;",
        "fn",
        "<init>",
        "(LJe0;)V",
        "component1",
        "()LJe0;",
        "copy",
        "(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "LJe0;",
        "getFn",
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
.field private final fn:LJe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJe0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJe0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe0;",
            ")V"
        }
    .end annotation

    const-string v0, "fn"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;LJe0;ILjava/lang/Object;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->copy(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()LJe0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJe0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    return-object v0
.end method

.method public final copy(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe0;",
            ")",
            "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;"
        }
    .end annotation

    const-string v0, "fn"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;-><init>(LJe0;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    iget-object v1, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    iget-object p1, p1, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getFn()LJe0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJe0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;->fn:LJe0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Container(fn="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

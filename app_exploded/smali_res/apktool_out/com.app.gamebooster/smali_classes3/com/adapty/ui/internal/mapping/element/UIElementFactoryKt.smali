.class public final Lcom/adapty/ui/internal/mapping/element/UIElementFactoryKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001aA\u0010\u0008\u001a\u00020\u000720\u0010\u0006\u001a,\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0083\u0001\u0010\u0011\u001a\u00020\u00102r\u0010\u0006\u001an\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000c0\u000bj\u0002`\r\u0012\u0004\u0012\u00020\u000e\u0012$\u0012\"\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0000j\u0002`\u000f\u0012\u0004\u0012\u00020\u00050\nH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0014*\"\u0010\u0018\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*8\u0008\u0000\u0010\u001a\"\u0018\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00192\u0018\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0019*D\u0008\u0000\u0010\u001b\"\u001e\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00002\u001e\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0000*6\u0008\u0000\u0010\u001d\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002`\u001c0\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u0001j\u0002`\u001c0\u0001*$\u0008\u0000\u0010\u001f\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001e0\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001e0\u0001*$\u0008\u0000\u0010 \"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000c0\u000b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000c0\u000b*$\u0008\u0000\u0010\"\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020!0\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020!0\u0001\u00a8\u0006#"
    }
    d2 = {
        "Lkotlin/Function2;",
        "",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "fn",
        "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;",
        "leaf",
        "(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;",
        "Lkotlin/Function5;",
        "",
        "",
        "Lcom/adapty/ui/internal/mapping/element/StateMap;",
        "",
        "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;",
        "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;",
        "container",
        "(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;",
        "TEMPLATE_REF_PREFIX",
        "Ljava/lang/String;",
        "CHILD_TYPE",
        "TYPE_KEY",
        "NAME_KEY",
        "Assets",
        "Lkotlin/Function1;",
        "ChildMapper",
        "ChildMapperShrinkable",
        "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;",
        "ChildSlots",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "Products",
        "StateMap",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "Texts",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final CHILD_TYPE:Ljava/lang/String; = "child"

.field private static final NAME_KEY:Ljava/lang/String; = "name"

.field private static final TEMPLATE_REF_PREFIX:Ljava/lang/String; = "#"

.field private static final TYPE_KEY:Ljava/lang/String; = "type"


# direct methods
.method public static final container(LJe0;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;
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

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Container;-><init>(LJe0;)V

    return-object v0
.end method

.method public static final leaf(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2;",
            ")",
            "Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;"
        }
    .end annotation

    const-string v0, "fn"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/mapping/element/ElementMapper$Leaf;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object v0
.end method

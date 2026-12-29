.class final synthetic Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LJe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;->createDefault(Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbf0;",
        "LJe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;

    invoke-direct {v0}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    const-string v4, "toLegacyColumnElement(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;"

    const/4 v5, 0x1

    const/4 v1, 0x5

    const-class v2, Lcom/adapty/ui/internal/mapping/element/LegacyColumnElementMappingKt;

    const-string v3, "toLegacyColumnElement"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;I",
            "Lkotlin/jvm/functions/Function2;",
            ")",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p1"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p2"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p4"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1, p2, p3, p4, p5}, Lcom/adapty/ui/internal/mapping/element/LegacyColumnElementMappingKt;->toLegacyColumnElement(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 2
    move-object v1, p1

    check-cast v1, Ljava/util/Map;

    move-object v2, p2

    check-cast v2, Ljava/util/Map;

    move-object v3, p3

    check-cast v3, Ljava/util/Map;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result v4

    move-object v5, p5

    check-cast v5, Lkotlin/jvm/functions/Function2;

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$24;->invoke(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p1

    return-object p1
.end method

.class final synthetic Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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
        "Lkotlin/jvm/functions/Function2;"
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
.field public static final INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;

    invoke-direct {v0}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;->INSTANCE:Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    const-string v4, "toGraphicalDateTimePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;"

    const/4 v5, 0x1

    const/4 v1, 0x2

    const-class v2, Lcom/adapty/ui/internal/mapping/element/DateTimePickerElementMappingKt;

    const-string v3, "toGraphicalDateTimePickerElement"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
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
            ">;)",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p1"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1, p2}, Lcom/adapty/ui/internal/mapping/element/DateTimePickerElementMappingKt;->toGraphicalDateTimePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Ljava/util/Map;

    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion$createDefault$mappers$1$18;->invoke(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p1

    return-object p1
.end method

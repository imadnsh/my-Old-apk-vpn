.class final Lcom/adapty/internal/di/Dependencies$init$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/di/Dependencies$init$2;->invoke()LTi0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u000b\u001a\u0006\u0012\u0002\u0008\u00030\u00082\u0014\u0010\u0003\u001a\u0010\u0012\u000c\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u000c\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0006H\n\u00a2\u0006\u0004\u0008\t\u0010\n"
    }
    d2 = {
        "LRg2;",
        "Lcom/adapty/internal/data/models/Variation;",
        "kotlin.jvm.PlatformType",
        "typeToken",
        "LTi0;",
        "gson",
        "Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;",
        "typeAdapterFactory",
        "Lpf2;",
        "invoke",
        "(LRg2;LTi0;Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;)Lpf2;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $singleVariationExtractor:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$2$1;->$singleVariationExtractor:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LRg2;

    check-cast p2, LTi0;

    check-cast p3, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/di/Dependencies$init$2$1;->invoke(LRg2;LTi0;Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;)Lpf2;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(LRg2;LTi0;Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;)Lpf2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRg2<",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;",
            "LTi0;",
            "Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory<",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;)",
            "Lpf2;"
        }
    .end annotation

    const-string v0, "typeToken"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "gson"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "typeAdapterFactory"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-class p1, Lcom/adapty/internal/data/models/Onboarding;

    invoke-static {p1}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object p1

    invoke-virtual {p2, p3, p1}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object p1

    .line 3
    const-class v0, Lcom/adapty/internal/data/models/FlowDto;

    invoke-static {v0}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v0

    invoke-virtual {p2, p3, v0}, LTi0;->h(Lqf2;LRg2;)Lpf2;

    move-result-object p3

    .line 4
    const-class v0, LPB0;

    invoke-virtual {p2, v0}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object p2

    .line 5
    new-instance v0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;

    iget-object v1, p0, Lcom/adapty/internal/di/Dependencies$init$2$1;->$singleVariationExtractor:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;

    invoke-direct {v0, p1, p3, p2, v1}, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;-><init>(Lpf2;Lpf2;Lpf2;Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;)V

    .line 6
    invoke-virtual {v0}, Lpf2;->nullSafe()Lpf2;

    move-result-object p1

    .line 7
    const-string p2, "result"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

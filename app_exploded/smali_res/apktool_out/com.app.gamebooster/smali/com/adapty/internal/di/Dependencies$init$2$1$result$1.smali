.class public final Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/di/Dependencies$init$2$1;->invoke(LRg2;LTi0;Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/adapty/internal/di/Dependencies$init$2$1$result$1",
        "Lpf2;",
        "Lcom/adapty/internal/data/models/Variation;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/internal/data/models/Variation;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/internal/data/models/Variation;",
        "adapty_release"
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
.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $flowAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $onboardingAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $singleVariationExtractor:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;


# direct methods
.method public constructor <init>(Lpf2;Lpf2;Lpf2;Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            "Lpf2;",
            "Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$onboardingAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$flowAdapter:Lpf2;

    iput-object p3, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$elementAdapter:Lpf2;

    iput-object p4, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$singleVariationExtractor:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/internal/data/models/Variation;
    .locals 2

    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LPB0;

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    iget-object v1, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$singleVariationExtractor:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;

    .line 3
    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->extract(LPB0;)LPB0;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v1

    goto :goto_0

    :cond_1
    move-object p1, v0

    .line 4
    :goto_0
    instance-of v1, p1, LgC0;

    if-eqz v1, :cond_2

    move-object v0, p1

    check-cast v0, LgC0;

    :cond_2
    if-eqz v0, :cond_3

    const-string v1, "onboarding_id"

    .line 5
    iget-object v0, v0, LgC0;->a:LRO0;

    invoke-virtual {v0, v1}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    .line 6
    iget-object v0, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$onboardingAdapter:Lpf2;

    goto :goto_1

    .line 7
    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$flowAdapter:Lpf2;

    .line 8
    :goto_1
    invoke-virtual {v0, p1}, Lpf2;->fromJsonTree(LPB0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/models/Variation;

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->read(LpC0;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/internal/data/models/Variation;)V
    .locals 1

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p2, Lcom/adapty/internal/data/models/Onboarding;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$onboardingAdapter:Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    instance-of v0, p2, Lcom/adapty/internal/data/models/FlowDto;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->$flowAdapter:Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/internal/data/models/Variation;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/di/Dependencies$init$2$1$result$1;->write(LHC0;Lcom/adapty/internal/data/models/Variation;)V

    return-void
.end method

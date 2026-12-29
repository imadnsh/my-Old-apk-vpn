.class final Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ModifierKt;->fillBoundedHeightOrIntrinsic(Lh11;)Lh11;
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
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "invoke-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;->INSTANCE:Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x3

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LpX0;

    check-cast p2, LiX0;

    check-cast p3, LqE;

    iget-wide v0, p3, LqE;->a:J

    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1;->invoke-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final invoke-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 8

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, p4}, LqE;->c(J)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v0

    invoke-interface {p2, v0}, LSy0;->E(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v6

    const/4 v7, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-wide v1, p3

    invoke-static/range {v1 .. v7}, LqE;->a(JIIIII)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    goto :goto_1

    :cond_1
    move-wide v1, p3

    invoke-interface {p2, v1, v2}, LiX0;->P(J)Leo1;

    move-result-object p2

    :goto_1
    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1$1;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/ModifierKt$fillBoundedHeightOrIntrinsic$1$1;-><init>(Leo1;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

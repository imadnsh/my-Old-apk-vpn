.class final Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3;->invoke(Ljq;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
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


# instance fields
.field final synthetic $$dirty:I

.field final synthetic $boxMaxHeightPx:I

.field final synthetic $contentFillsViewport:Z

.field final synthetic $contentTopPadding:F

.field final synthetic $contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

.field final synthetic $density:LcR;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $measuredContentHeightPxState:Lr31;

.field final synthetic $measuredFooterHeightPxState:Lr31;

.field final synthetic $scrollState:LHN1;

.field final synthetic $wrapperProps:Lcom/adapty/ui/internal/ui/element/BaseProps;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/utils/ContentWrapper;LHN1;FLcR;Lcom/adapty/ui/internal/ui/element/BaseProps;ILr31;ZLr31;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/ContentWrapper;",
            "LHN1;",
            "F",
            "LcR;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            "I",
            "Lr31;",
            "Z",
            "Lr31;",
            "Lkotlin/jvm/functions/Function1;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$scrollState:LHN1;

    iput p3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$contentTopPadding:F

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$density:LcR;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$wrapperProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    iput p6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$boxMaxHeightPx:I

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$measuredFooterHeightPxState:Lr31;

    iput-boolean p8, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$contentFillsViewport:Z

    iput-object p9, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$measuredContentHeightPxState:Lr31;

    iput-object p10, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput p11, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$$dirty:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 12

    and-int/lit8 p2, p2, 0xb

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    sget-object p2, LDj1;->a:LYC;

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p2, v0}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object p2

    .line 6
    new-instance v0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$contentWrapper:Lcom/adapty/ui/internal/utils/ContentWrapper;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$scrollState:LHN1;

    iget v3, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$contentTopPadding:F

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$density:LcR;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$wrapperProps:Lcom/adapty/ui/internal/ui/element/BaseProps;

    iget v6, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$boxMaxHeightPx:I

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$measuredFooterHeightPxState:Lr31;

    iget-boolean v8, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$contentFillsViewport:Z

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$measuredContentHeightPxState:Lr31;

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget v11, p0, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1;->$$dirty:I

    invoke-direct/range {v0 .. v11}, Lcom/adapty/ui/internal/ui/ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1;-><init>(Lcom/adapty/ui/internal/utils/ContentWrapper;LHN1;FLcR;Lcom/adapty/ui/internal/ui/element/BaseProps;ILr31;ZLr31;Lkotlin/jvm/functions/Function1;I)V

    const v1, 0x5f6c1b0a

    invoke-static {p1, v1, v0}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    .line 7
    invoke-static {p2, v0, p1, v1}, LGz0;->b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method

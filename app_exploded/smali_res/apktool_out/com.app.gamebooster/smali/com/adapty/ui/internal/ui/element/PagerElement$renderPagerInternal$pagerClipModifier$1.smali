.class final Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->renderPagerInternal(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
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
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lvi0;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/PagerElement$renderPagerInternal$pagerClipModifier$1;->invoke(Lvi0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lvi0;)V
    .locals 1

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 2
    check-cast p1, LBI1;

    invoke-virtual {p1, v0}, LBI1;->k(Z)V

    return-void
.end method

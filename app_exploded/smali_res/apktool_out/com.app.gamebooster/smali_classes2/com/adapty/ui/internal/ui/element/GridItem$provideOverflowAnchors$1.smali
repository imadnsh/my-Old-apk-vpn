.class final Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/GridItem;->provideOverflowAnchors(ZZLkotlin/jvm/functions/Function2;LXB;I)V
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
.field final synthetic $$changed:I

.field final synthetic $content:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field final synthetic $horizontal:Z

.field final synthetic $tmp0_rcvr:Lcom/adapty/ui/internal/ui/element/GridItem;

.field final synthetic $vertical:Z


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/GridItem;ZZLkotlin/jvm/functions/Function2;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/GridItem;",
            "ZZ",
            "Lkotlin/jvm/functions/Function2;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$tmp0_rcvr:Lcom/adapty/ui/internal/ui/element/GridItem;

    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$horizontal:Z

    iput-boolean p3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$vertical:Z

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$content:Lkotlin/jvm/functions/Function2;

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$$changed:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$tmp0_rcvr:Lcom/adapty/ui/internal/ui/element/GridItem;

    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$horizontal:Z

    iget-boolean v2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$vertical:Z

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$content:Lkotlin/jvm/functions/Function2;

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/GridItem$provideOverflowAnchors$1;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result v5

    move-object v4, p1

    invoke-static/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/GridItem;->access$provideOverflowAnchors(Lcom/adapty/ui/internal/ui/element/GridItem;ZZLkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
